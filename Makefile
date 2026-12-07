# VERSION is the development-only identity used by local builds and generation.
# The shared publisher supplies an explicit reserved VERSION for every release;
# this default is never a release counter and must not be bumped on main.
VERSION ?= 0.26.4-alpha.1

# CHANNELS define the bundle channels used in the bundle.
# Add a new line here if you would like to change its default config. (E.g CHANNELS = "candidate,fast,stable")
# To re-generate a bundle for other specific channels without changing the standard setup, you can:
# - use the CHANNELS as arg of the bundle target (e.g make bundle CHANNELS=candidate,fast,stable)
# - use environment variables to overwrite this value (e.g export CHANNELS="candidate,fast,stable")
CHANNELS ?= alpha
ifneq ($(origin CHANNELS), undefined)
BUNDLE_CHANNELS := --channels=$(CHANNELS)
endif

# DEFAULT_CHANNEL defines the default channel used in the bundle.
# Add a new line here if you would like to change its default config. (E.g DEFAULT_CHANNEL = "stable")
# To re-generate a bundle for any other default channel without changing the default setup, you can:
# - use the DEFAULT_CHANNEL as arg of the bundle target (e.g make bundle DEFAULT_CHANNEL=stable)
# - use environment variables to overwrite this value (e.g export DEFAULT_CHANNEL="stable")
DEFAULT_CHANNEL ?= alpha
ifneq ($(origin DEFAULT_CHANNEL), undefined)
BUNDLE_DEFAULT_CHANNEL := --default-channel=$(DEFAULT_CHANNEL)
endif
BUNDLE_METADATA_OPTS ?= $(BUNDLE_CHANNELS) $(BUNDLE_DEFAULT_CHANNEL)

# IMAGE_TAG_BASE defines the docker.io namespace and part of the image name for remote images.
# This variable is used to construct full image tags for bundle and catalog images.
#
# For example, running 'make bundle-build bundle-push catalog-build catalog-push' will build and push both
# 3scale.net/operator-sdk-barebones-bundle:$VERSION and 3scale.net/operator-sdk-barebones-catalog:$VERSION.
IMAGE_TAG_BASE ?= quay.io/3scale-sre/saas-operator

# BUNDLE_IMG defines the image:tag used for the bundle.
# You can use it as an arg. (E.g make bundle-build BUNDLE_IMG=<some-registry>/<project-name-bundle>:<tag>)
BUNDLE_IMG ?= $(IMAGE_TAG_BASE)-bundle:v$(VERSION)

# BUNDLE_GEN_FLAGS are the flags passed to the operator-sdk generate bundle command
BUNDLE_GEN_FLAGS ?= -q --overwrite --version $(VERSION) $(BUNDLE_METADATA_OPTS)

# USE_IMAGE_DIGESTS defines if images are resolved via tags or digests
# You can enable this value if you would like to use SHA Based Digests
# To enable set flag to true
USE_IMAGE_DIGESTS ?= false
ifeq ($(USE_IMAGE_DIGESTS), true)
    BUNDLE_GEN_FLAGS += --use-image-digests
endif

# Image URL to use all building/pushing image targets
IMG ?= $(IMAGE_TAG_BASE):v$(VERSION)

# Get the currently used golang install path (in GOPATH/bin, unless GOBIN is set)
ifeq (,$(shell go env GOBIN))
GOBIN=$(shell go env GOPATH)/bin
else
GOBIN=$(shell go env GOBIN)
endif

# CONTAINER_TOOL defines the container tool to be used for building images.
# Be aware that the target commands are only tested with Docker which is
# scaffolded by default. However, you might want to replace it to use other
# tools. (i.e. podman)
CONTAINER_TOOL ?= podman

# Setting SHELL to bash allows bash commands to be executed by recipes.
# This is a requirement for 'setup-envtest.sh' in the test target.
# Options are set to exit when a recipe line exits non-zero or a piped command fails.
SHELL = /usr/bin/env bash -o pipefail
.SHELLFLAGS = -ec

all: build

##@ General

# The help target prints out all targets with their descriptions organized
# beneath their categories. The categories are represented by '##@' and the
# target descriptions by '##'. The awk commands is responsible for reading the
# entire set of makefiles included in this invocation, looking for lines of the
# file as xyz: ## something, and then pretty-format the target and help. Then,
# if there's a line with ##@ something, that gets pretty-printed as a category.
# More info on the usage of ANSI control characters for terminal formatting:
# https://en.wikipedia.org/wiki/ANSI_escape_code#SGR_parameters
# More info on the awk command:
# http://linuxcommand.org/lc3_adv_awk.php

.PHONY: help
help: ## Display this help.
	@awk 'BEGIN {FS = ":.*##"; printf "\nUsage:\n  make \033[36m<target>\033[0m\n"} /^[a-zA-Z_0-9-]+:.*?##/ { printf "  \033[36m%-15s\033[0m %s\n", $$1, $$2 } /^##@/ { printf "\n\033[1m%s\033[0m\n", substr($$0, 5) } ' $(MAKEFILE_LIST)

# Target to print make variables
print-%  : ; @echo $($*)

##@ Development
.PHONY: update-generated
update-generated: ## Regenerate all tracked source-derived outputs at the development identity.
	$(MAKE) vendor VERSION=0.0.0-dev IMG=$(IMAGE_TAG_BASE):v0.0.0-dev
	$(MAKE) generate VERSION=0.0.0-dev IMG=$(IMAGE_TAG_BASE):v0.0.0-dev
	$(MAKE) manifests VERSION=0.0.0-dev IMG=$(IMAGE_TAG_BASE):v0.0.0-dev
	$(MAKE) assets VERSION=0.0.0-dev IMG=$(IMAGE_TAG_BASE):v0.0.0-dev
	$(MAKE) refdocs VERSION=0.0.0-dev IMG=$(IMAGE_TAG_BASE):v0.0.0-dev
	$(MAKE) fmt VERSION=0.0.0-dev IMG=$(IMAGE_TAG_BASE):v0.0.0-dev

.PHONY: verify-generated
verify-generated: update-generated ## Fail if tracked files differ from HEAD or nonignored new files remain.
	@if ! git diff --exit-code HEAD -- || ! git diff --cached --exit-code HEAD -- || [ -n "$$(git ls-files --others --exclude-standard)" ]; then \
		echo "Generated source is out of date. Run make update-generated and commit the results."; \
		git status --short; \
		exit 1; \
	fi


.PHONY: manifests
manifests: controller-gen ## Generate WebhookConfiguration, ClusterRole and CustomResourceDefinition objects.
	$(CONTROLLER_GEN) rbac:roleName=manager-role crd webhook paths="./..." output:crd:artifacts:config=config/crd/bases

.PHONY: generate
generate: controller-gen ## Generate code containing DeepCopy, DeepCopyInto, and DeepCopyObject method implementations.
	$(CONTROLLER_GEN) object:headerFile="hack/boilerplate.go.txt" paths="./..."

.PHONY: fmt
fmt: ## Run go fmt against code.
	go fmt ./...

.PHONY: vet
vet: ## Run go vet against code.
	go vet ./...

.PHONY: lint
lint: golangci-lint ## Run golangci-lint linter
	$(GOLANGCI_LINT) run

.PHONY: lint-fix
lint-fix: golangci-lint ## Run golangci-lint linter and perform fixes
	$(GOLANGCI_LINT) run --fix

.PHONY: lint-config
lint-config: golangci-lint ## Verify golangci-lint linter configuration
	$(GOLANGCI_LINT) config verify

.PHONY: vendor
vendor:
	go mod tidy && go mod vendor

.PHONY: assets
assets: go-bindata ## Generate embedded assets.
	@echo Generate Go embedded assets files by processing source
	PATH="$(dir $(GOBINDATA)):$$PATH" go generate github.com/3scale-sre/saas-operator/internal/pkg/assets

##@ Test

TEST_PKG = ./api/... ./internal/...
COVERPKG = $(shell go list ./... | grep -v test | xargs printf '%s,')
COVERPROFILE = coverprofile.out

test/assets/external-apis/crds.yaml: kustomize
	mkdir -p $(@D)
	$(KUSTOMIZE) build config/dependencies/external-secrets-crds > $@
	echo "---" >> $@ && $(KUSTOMIZE) build config/dependencies/grafana-crds >> $@
	echo "---" >> $@ && $(KUSTOMIZE) build config/dependencies/marin3r-crds >> $@
	echo "---" >> $@ && $(KUSTOMIZE) build config/dependencies/prometheus-crds >> $@
	echo "---" >> $@ && $(KUSTOMIZE) build config/dependencies/tekton-crds >> $@

.PHONY: test-assets ## Generate test assets
test-assets: test/assets/external-apis/crds.yaml

GINKGO_FLAGS =

TEST_DEBUG ?= false
ifeq ($(TEST_DEBUG), true)
GINKGO_FLAGS += -v
else
GINKGO_FLAGS += -p
endif

TEST_GH_ACTIONS_OUTPUT ?= false
ifeq ($(TEST_GH_ACTIONS_OUTPUT), true)
GINKGO_FLAGS += --github-output
endif

.PHONY: test
test: manifests generate fmt vet envtest ginkgo assets test-assets ## Run tests.
	KUBEBUILDER_ASSETS="$(shell $(ENVTEST) use $(ENVTEST_K8S_VERSION) --bin-dir $(LOCALBIN) -p path)" \
		$(GINKGO) $(GINKGO_FLAGS) -procs=$(shell nproc) -coverprofile=$(COVERPROFILE) -coverpkg=$(COVERPKG) $(TEST_PKG) | \
		grep -v "warning: no packages being tested depend on matches for pattern"
	$(MAKE) fix-cover && go tool cover -func=$(COVERPROFILE) | awk '/total/{print $$3}'

.PHONY: fix-cover
fix-cover:
	tmpfile=$$(mktemp) && grep -v "_generated.deepcopy.go" $(COVERPROFILE) > $${tmpfile} && cat $${tmpfile} > $(COVERPROFILE) && rm -f $${tmpfile}

.PHONY: e2e-test
e2e-test: export KUBECONFIG = $(PWD)/kubeconfig
e2e-test: kind-create ## Runs e2e test suite
	$(MAKE) e2e-envtest-suite
	-$(MAKE) kind-delete # best effort: rootless podman can fail to tear down its netns on ephemeral CI runners

.PHONY: e2e-envtest-suite
e2e-envtest-suite: export KUBECONFIG = $(PWD)/kubeconfig
e2e-envtest-suite: override CONTROLLER_DEPS = marin3r-crds prometheus-crds tekton-crds grafana-crds external-secrets-crds minio
e2e-envtest-suite: ginkgo container-build kind-load-image kind-load-redis-with-ssh kind-deploy-controller
	$(GINKGO) $(GINKGO_FLAGS) ./test/e2e

##@ Build

.PHONY: build
build: generate fmt vet assets vendor ## Build manager binary.
	go build -o bin/manager cmd/main.go

.PHONY: run
run: manifests generate fmt vet assets ## Run a controller from your host.
	LOG_MODE="development" go run ./cmd/main.go

# MULTI-PLATFORM BUILD/PUSH FUNCTIONS
# NOTE IF USING DOCKER (https://docs.docker.com/build/building/multi-platform/#prerequisites):
#   The "classic" image store of the Docker Engine does not support multi-platform images. 
#   Switching to the containerd image store ensures that your Docker Engine can push, pull,
#   and build multi-platform images.

# container-build-multiplatform will build a multiarch image using the defined container tool
# $1 - image tag
# $2 - container tool: docker/podman
# $3 - dockerfile path
# $4 - build context path
# $5 - platforms
define container-build-multiplatform
@{\
set -e; \
echo "Building $1 for $5 using $2"; \
if [ "$2" = "docker" ]; then \
	docker buildx build --platform $5 -f $3 --tag $1 $4; \
elif [ "$2" = "podman" ]; then \
	podman build --platform $5 -f $3 --manifest $1 $4; \
else \
	echo "unknown container tool $2"; exit -1; \
fi \
}
endef

# container-push-multiplatform will push a multiarch image using the defined container tool
# $1 - image tag
# $2 - container tool: docker/podman
define container-push-multiplatform
@{\
set -e; \
echo "Pushing $1 using $2"; \
if [ "$2" = "docker" ]; then \
	docker push $1; \
elif [ "$2" = "podman" ]; then \
	podman manifest push --all $1; \
else \
	echo "unknown container tool $2"; exit -1; \
fi \
}
endef

# LOCAL PLATFORM BUILD

.PHONY: container-build
container-build: manifests generate fmt vet vendor ## local platfrom build
	$(CONTAINER_TOOL) build -t $(IMG) .
	$(CONTAINER_TOOL) tag $(IMG) $(IMAGE_TAG_BASE):test

.PHONY: container-push
container-push:
	$(call container-push-multiplatform,$(IMG),$(CONTAINER_TOOL))

# MULTIPLATFORM BUILD

# PLATFORMS defines the target platforms for mult-platform build.
PLATFORMS ?= linux/arm64,linux/amd64

.PHONY: container-buildx
container-buildx: manifests generate fmt vet vendor ## cross-platfrom build
	$(call container-build-multiplatform,$(IMG),$(CONTAINER_TOOL),Dockerfile,.,$(PLATFORMS))
	
.PHONY: container-pushx
container-pushx:
	$(call container-push-multiplatform,$(IMG),$(CONTAINER_TOOL))

##@ Deployment

ifndef ignore-not-found
  ignore-not-found = false
endif

.PHONY: install
install: manifests kustomize ## Install CRDs into the K8s cluster specified in ~/.kube/config.
	$(KUSTOMIZE) build config/crd | $(KUBECTL) apply -f -

.PHONY: uninstall
uninstall: manifests kustomize ## Uninstall CRDs from the K8s cluster specified in ~/.kube/config. Call with ignore-not-found=true to ignore resource not found errors during deletion.
	$(KUSTOMIZE) build config/crd | $(KUBECTL) delete --ignore-not-found=$(ignore-not-found) -f -

.PHONY: deploy
deploy: manifests kustomize ## Deploy controller to the K8s cluster specified in ~/.kube/config.
	cd config/manager && $(KUSTOMIZE) edit set image controller=${IMG}
	$(KUSTOMIZE) build config/default | $(KUBECTL) apply -f -

.PHONY: undeploy
undeploy: kustomize ## Undeploy controller from the K8s cluster specified in ~/.kube/config. Call with ignore-not-found=true to ignore resource not found errors during deletion.
	$(KUSTOMIZE) build config/default | $(KUBECTL) delete --ignore-not-found=$(ignore-not-found) -f -


##@ Dependencies

## Location to install dependencies to
LOCALBIN ?= $(shell pwd)/bin
$(LOCALBIN):
	mkdir -p $(LOCALBIN)

## Tool Binaries
KUBECTL ?= kubectl
KUSTOMIZE ?= $(LOCALBIN)/kustomize
CONTROLLER_GEN ?= $(LOCALBIN)/controller-gen
ENVTEST ?= $(LOCALBIN)/setup-envtest
GINKGO ?= $(LOCALBIN)/ginkgo
CRD_REFDOCS ?= $(LOCALBIN)/crd-ref-docs
KIND ?= $(LOCALBIN)/kind
GOBINDATA ?= $(LOCALBIN)/go-bindata
GOLANGCI_LINT = $(LOCALBIN)/golangci-lint
YQ ?= $(LOCALBIN)/yq
HELM ?= $(LOCALBIN)/helm

## Tool Versions
KUSTOMIZE_VERSION ?= v5.6.0
CONTROLLER_TOOLS_VERSION ?= v0.18.0
#ENVTEST_VERSION is the version of controller-runtime release branch to fetch the envtest setup script (i.e. release-0.20)
ENVTEST_VERSION ?= $(shell go list -m -f "{{ .Version }}" sigs.k8s.io/controller-runtime | awk -F'[v.]' '{printf "release-%d.%d", $$2, $$3}')
#ENVTEST_K8S_VERSION is the version of Kubernetes to use for setting up ENVTEST binaries (i.e. 1.31)
ENVTEST_K8S_VERSION ?= $(shell go list -m -f "{{ .Version }}" k8s.io/api | awk -F'[v.]' '{printf "1.%d", $$3}')
GOLANGCI_LINT_VERSION ?= v1.63.4
GINKGO_VERSION ?= $(shell go list -m -f "{{ .Version }}" github.com/onsi/ginkgo/v2)
CRD_REFDOCS_VERSION ?= v0.3.0
KIND_VERSION ?= v0.27.0
GOBINDATA_VERSION ?= v3.1.2+incompatible
YQ_VERSION ?= v4.45.2
HELM_VERSION ?= v3.17.3

.PHONY: kustomize
kustomize: $(KUSTOMIZE) ## Download kustomize locally if necessary.
$(KUSTOMIZE): $(LOCALBIN)
	$(call go-install-tool,$(KUSTOMIZE),sigs.k8s.io/kustomize/kustomize/v5,$(KUSTOMIZE_VERSION))

.PHONY: controller-gen
controller-gen: $(CONTROLLER_GEN) ## Download controller-gen locally if necessary.
$(CONTROLLER_GEN): $(LOCALBIN)
	$(call go-install-tool,$(CONTROLLER_GEN),sigs.k8s.io/controller-tools/cmd/controller-gen,$(CONTROLLER_TOOLS_VERSION))
.PHONY: setup-envtest
setup-envtest: envtest ## Download the binaries required for ENVTEST in the local bin directory.
	@echo "Setting up envtest binaries for Kubernetes version $(ENVTEST_K8S_VERSION)..."
	@$(ENVTEST) use $(ENVTEST_K8S_VERSION) --bin-dir $(LOCALBIN) -p path || { \
		echo "Error: Failed to set up envtest binaries for version $(ENVTEST_K8S_VERSION)."; \
		exit 1; \
	}

.PHONY: envtest
envtest: $(ENVTEST) ## Download setup-envtest locally if necessary.
$(ENVTEST): $(LOCALBIN)
	$(call go-install-tool,$(ENVTEST),sigs.k8s.io/controller-runtime/tools/setup-envtest,$(ENVTEST_VERSION))

.PHONY: ginkgo
ginkgo: $(GINKGO) ## Download ginkgo locally if necessary
$(GINKGO):
	$(call go-install-tool,$(GINKGO),github.com/onsi/ginkgo/v2/ginkgo,$(GINKGO_VERSION))

.PHONY: crd-ref-docs
crd-ref-docs: ## Download crd-ref-docs locally if necessary
	$(call go-install-tool,$(CRD_REFDOCS),github.com/elastic/crd-ref-docs,$(CRD_REFDOCS_VERSION))

.PHONY: golangci-lint
golangci-lint: $(GOLANGCI_LINT) ## Download golangci-lint locally if necessary.
$(GOLANGCI_LINT): $(LOCALBIN)
	$(call go-install-tool,$(GOLANGCI_LINT),github.com/golangci/golangci-lint/cmd/golangci-lint,$(GOLANGCI_LINT_VERSION))

.PHONY: kind
kind: $(KIND) ## Download kind locally if necessary
$(KIND):
	$(call go-install-tool,$(KIND),sigs.k8s.io/kind,$(KIND_VERSION))

.PHONY: go-bindata
go-bindata: $(LOCALBIN) ## Download the pinned go-bindata locally if necessary.
	$(call go-install-tool,$(GOBINDATA),github.com/go-bindata/go-bindata/go-bindata,$(GOBINDATA_VERSION))

.PHONY: yq
yq: $(YQ)
$(YQ):
	$(call go-install-tool,$(YQ),github.com/mikefarah/yq/v4,$(YQ_VERSION))

HELM_INSTALL_SCRIPT ?= "https://raw.githubusercontent.com/helm/helm/main/scripts/get-helm-3"
.PHONY: helm
helm: $(HELM)
$(HELM):
	curl -s $(HELM_INSTALL_SCRIPT) | HELM_INSTALL_DIR=$(LOCALBIN) bash -s -- --no-sudo --version $(HELM_VERSION)

# go-install-tool will 'go install' any package with custom target and name of binary, if it doesn't exist
# $1 - target path with name of binary
# $2 - package url which can be installed
# $3 - specific version of package
define go-install-tool
@[ -f "$(1)-$(3)" ] || { \
set -e; \
package=$(2)@$(3) ;\
echo "Downloading $${package}" ;\
rm -f $(1) || true ;\
GOBIN=$(LOCALBIN) go install $${package} ;\
mv $(1) $(1)-$(3) ;\
} ;\
ln -sf $(1)-$(3) $(1)
endef


##@ Operator SDK related targets

.PHONY: operator-sdk
OPERATOR_SDK = bin/operator-sdk-$(OPERATOR_SDK_RELEASE)
OPERATOR_SDK_RELEASE = v1.39.0
operator-sdk: ## Download operator-sdk locally if necessary.
ifeq (,$(wildcard $(OPERATOR_SDK)))
ifeq (,$(shell which $(OPERATOR_SDK) 2>/dev/null))
	@{ \
	set -e ;\
	mkdir -p $(dir $(OPERATOR_SDK)) ;\
	OS=$(shell go env GOOS) && ARCH=$(shell go env GOARCH) && \
	curl -sSLo $(OPERATOR_SDK) https://github.com/operator-framework/operator-sdk/releases/download/${OPERATOR_SDK_RELEASE}/operator-sdk_$${OS}_$${ARCH};\
	chmod +x $(OPERATOR_SDK) ;\
	}
else
OPERATOR_SDK = $(shell which $(OPERATOR_SDK))
endif
endif

.PHONY: bundle
bundle: manifests kustomize operator-sdk ## Generate bundle manifests and metadata, then validate generated files.
	$(OPERATOR_SDK) generate kustomize manifests -q
	cd config/manager && $(KUSTOMIZE) edit set image controller=$(IMG)
	$(KUSTOMIZE) build config/manifests | $(OPERATOR_SDK) generate bundle $(BUNDLE_GEN_FLAGS)

.PHONY: bundle-build
bundle-build: ## Build the bundle image.
	$(CONTAINER_TOOL) build -f bundle.Dockerfile -t $(BUNDLE_IMG) .

.PHONY: bundle-push
bundle-push: ## Push the bundle image.
	$(CONTAINER_TOOL) push $(BUNDLE_IMG)

.PHONY: bundle-validate ## Validate the bundle. Bundle needs to be pushed to the registry beforehand.
bundle-validate: operator-sdk
	$(OPERATOR_SDK) bundle validate ./bundle --select-optional name=multiarch

.PHONY: opm
OPM = $(LOCALBIN)/opm-$(OPM_RELEASE)
OPM_RELEASE = v1.23.0
opm: ## Download opm locally if necessary.
ifeq (,$(wildcard $(OPM)))
ifeq (,$(shell which opm 2>/dev/null))
	@{ \
	set -e ;\
	mkdir -p $(dir $(OPM)) ;\
	OS=$(shell go env GOOS) && ARCH=$(shell go env GOARCH) && \
	curl -sSLo $(OPM) https://github.com/operator-framework/operator-registry/releases/download/$(OPM_RELEASE)/$${OS}-$${ARCH}-opm ;\
	chmod +x $(OPM) ;\
	}
else
OPM = $(shell which $(OPM))
endif
endif

# A comma-separated list of bundle images (e.g. make catalog-build BUNDLE_IMGS=example.com/operator-bundle:v0.1.0,example.com/operator-bundle:v0.2.0).
# These images MUST exist in a registry and be pull-able.
BUNDLE_IMGS ?= $(BUNDLE_IMG)

##@ Catalog

# The image tag given to the resulting catalog image (e.g. make catalog-build CATALOG_IMG=example.com/operator-catalog:v0.2.0).
CATALOG_IMG ?= $(IMAGE_TAG_BASE)-catalog:v$(VERSION)

# The image contailer file for the catalog
CATALOG_CONTAINER_FILE := "catalog.Dockerfile"

# The image docker context for the catalog
CATALOG_CONTAINER_CTX := "catalog/"

# Default catalog base image to append bundles to
CATALOG_BASE_IMG ?= $(IMAGE_TAG_BASE)-catalog:latest

# Default catalog channel file
CATALOG_CHANNEL_FILE ?= catalog/saas-operator/stable-channel.yaml

# Catalog CSVs path
CATALOG_OBJECTS_PATH := catalog/saas-operator/objects/saas-operator.v$(VERSION).clusterserviceversion.yaml

# Set CATALOG_BASE_IMG to an existing catalog image tag to add $BUNDLE_IMGS to that image.
ifneq ($(origin CATALOG_BASE_IMG), undefined)
FROM_INDEX_OPT := --from-index $(CATALOG_BASE_IMG)
endif

.PHONY: catalog
catalog: catalog-add-bundle catalog-validate  ## Update and validate the catalog with the current bundle.

$(CATALOG_OBJECTS_PATH): opm # Render the current clusterserviceversion yaml from the bundle container into the catalog.
	$(OPM) render $(BUNDLE_IMGS) -oyaml > $(CATALOG_OBJECTS_PATH)

.PHONY: catalog-add-entry
catalog-add-entry: yq # Adds a catalog entry if missing
	@if ! grep -Eq 'name: saas-operator\.v$(VERSION)$$' $(CATALOG_CHANNEL_FILE); then \
		prev=$$($(YQ) '.entries[-1].name' $(CATALOG_CHANNEL_FILE)); \
		prev_version=$${prev#saas-operator.v}; \
		NAME="saas-operator.v$(VERSION)" PREV="$$prev" \
			$(YQ) -i '.entries += [{"name": strenv(NAME), "replaces": strenv(PREV)}]' $(CATALOG_CHANNEL_FILE); \
		if ! echo '$(VERSION)' | grep -q alpha; then \
			RANGE=">=$$prev_version <$(VERSION)" \
				$(YQ) -i '.entries[-1].skipRange = strenv(RANGE)' $(CATALOG_CHANNEL_FILE); \
		fi; \
	fi

.PHONY: catalog-add-bundle-to-alpha
catalog-add-bundle-to-alpha: override CATALOG_CHANNEL_FILE=catalog/saas-operator/alpha-channel.yaml
catalog-add-bundle-to-alpha: $(CATALOG_OBJECTS_PATH) catalog-add-entry # Adds the alpha bundle to a file based catalog

.PHONY: catalog-add-bundle-to-stable
catalog-add-bundle-to-stable: $(CATALOG_OBJECTS_PATH) catalog-add-bundle-to-alpha # Adds a bundle to a file based catalog
	$(MAKE) catalog-add-entry

.PHONY: catalog-add-bundle
catalog-add-bundle: $(CATALOG_OBJECTS_PATH) # Adds a bundle to a file based catalog
	if echo $(VERSION) | grep -q 'alpha'; \
		then $(MAKE) catalog-add-bundle-to-alpha; \
		else $(MAKE) catalog-add-bundle-to-stable; \
	fi

.PHONY: catalog-validate
catalog-validate: opm ## Validate the file based catalog.
	$(OPM) validate catalog/saas-operator

.PHONY: catalog-build
catalog-build: catalog-validate ## Build the file based catalog image.
	$(call container-build-multiplatform,$(CATALOG_IMG),$(CONTAINER_TOOL),$(CATALOG_CONTAINER_FILE),$(CATALOG_CONTAINER_CTX),$(PLATFORMS))

.PHONY: catalog-run
catalog-run: catalog-build ## Run the catalog image locally.
	$(CONTAINER_TOOL) run --rm -p 50051:50051 $(CATALOG_IMG)

# Push the catalog image.
.PHONY: catalog-push
catalog-push: ## Push a catalog image.
	$(call container-push-multiplatform,$(CATALOG_IMG),$(CONTAINER_TOOL))

##@ Kind Deployment

export KIND_K8S_VERSION=v1.32.0
export KIND_EXPERIMENTAL_PROVIDER=$(CONTAINER_TOOL)

.PHONY: kind-create
kind-create: export KUBECONFIG = $(PWD)/kubeconfig
kind-create: kind ## Runs a k8s kind cluster
	${CONTAINER_TOOL} inspect kind-saas-operator > /dev/null || ${CONTAINER_TOOL} network create -d bridge --subnet 172.27.27.0/24 kind-saas-operator
	KIND_EXPERIMENTAL_DOCKER_NETWORK=kind-saas-operator $(KIND) create cluster --wait 5m --image kindest/node:$(KIND_K8S_VERSION)

install-%: export KUBECONFIG = $(PWD)/kubeconfig
install-%: kustomize yq helm
	echo
	KUSTOMIZE_BIN=$(KUSTOMIZE) YQ_BIN=$(YQ) HELM_BIN=$(HELM) BASE_PATH=config/dependencies hack/apply-kustomize.sh $*

.PHONY: kind-delete
kind-delete: ## Deletes the kind cluster and the registry
kind-delete: kind
	$(KIND) delete cluster

.PHONY: kind-load-image
kind-load-image: export KUBECONFIG = $(PWD)/kubeconfig
kind-load-image: kind ## Load the saas-operator image into the cluster
	tmpfile=$$(mktemp) && \
		$(CONTAINER_TOOL) save -o $${tmpfile}  $(IMG) && \
		$(KIND) load image-archive $${tmpfile} --name kind && \
		rm $${tmpfile}

CONTROLLER_DEPS = prometheus-crds grafana-crds marin3r-crds external-secrets-crds tekton-crds

.PHONY: kind-deploy-controller
kind-deploy-controller: export KUBECONFIG = $(PWD)/kubeconfig
kind-deploy-controller: ## Deploy operator to the Kind K8s cluster with its declared dependencies (declared using the CONTROLLER_DEPS variable)
kind-deploy-controller: manifests kustomize container-build
	$(MAKE) $(foreach elem,$(CONTROLLER_DEPS),install-$(elem))
	$(MAKE) kind-load-image
	cd config/manager && $(KUSTOMIZE) edit set image controller=$(IMG)
	$(KUSTOMIZE) build config/test --load-restrictor LoadRestrictionsNone | $(KUBECTL) apply -f -

.PHONY: kind-refresh-controller
kind-refresh-controller: export KUBECONFIG = ${PWD}/kubeconfig
kind-refresh-controller: manifests kind container-build ## Reloads the controller image into the K8s cluster and deletes the old Pod
	$(MAKE) kind-load-image
	$(KUBECTL) delete pod -l control-plane=controller-manager

.PHONY: kind-undeploy
kind-undeploy-controller: export KUBECONFIG = $(PWD)/kubeconfig
kind-undeploy-controller: ## Undeploy controller from the Kind K8s cluster
	$(KUSTOMIZE) build config/test | $(KUBECTL) delete -f -

LOCAL_SETUP_INPUTS_PATH=config/local-setup/env-inputs
$(LOCAL_SETUP_INPUTS_PATH)/seed-secret.yaml: $(LOCAL_SETUP_INPUTS_PATH)/seed.env
	@env $(shell cat $(@D)/seed.env | xargs) envsubst < $@.envsubst > $@

.PHONY: kind-deploy-saas-inputs
kind-deploy-saas-inputs: export KUBECONFIG = $(PWD)/kubeconfig
kind-deploy-saas-inputs: $(LOCAL_SETUP_INPUTS_PATH)/seed-secret.yaml $(LOCAL_SETUP_INPUTS_PATH)/pull-secrets.json ## Deploys the 3scale SaaS dev environment secrets
	$(KUSTOMIZE) build $(LOCAL_SETUP_INPUTS_PATH) | $(KUBECTL) apply -f -

.PHONY: kind-load-redis-with-ssh
kind-load-redis-with-ssh: REDIS_WITH_SSH_IMG = localhost/redis-with-ssh:6.2.13-alpine
kind-load-redis-with-ssh: ## Builds and loads into the cluster the redis with ssh image
	$(CONTAINER_TOOL) build -t $(REDIS_WITH_SSH_IMG) test/assets/redis-with-ssh
	$(MAKE) kind-load-image IMG=$(REDIS_WITH_SSH_IMG)

.PHONY: kind-deploy-saas
kind-deploy-saas: export KUBECONFIG = ${PWD}/kubeconfig
kind-deploy-saas: override CONTROLLER_DEPS = metallb cert-manager marin3r prometheus-crds tekton grafana-crds external-secrets-crds minio
kind-deploy-saas: kind-deploy-controller kind-deploy-saas-inputs kind-load-redis-with-ssh ## Deploys the 3scale SaaS dev environment databases & workloads
	# Deploy databases first
	$(KUSTOMIZE) build config/local-setup/databases | $(KUBECTL) apply -f -
	sleep 10
	$(KUBECTL) wait --for condition=ready --timeout=300s pod --all
	# Deploy all but System
	$(KUSTOMIZE) build config/local-setup | $(YQ) 'select(.kind!="System")' | $(KUBECTL) apply -f -
	sleep 10
	$(KUBECTL) get pods --no-headers -o name | xargs $(KUBECTL) wait --for condition=ready --timeout=300s
	# Deploy System
	$(KUSTOMIZE) build config/local-setup | $(YQ) 'select(.kind=="System")' | $(KUBECTL) apply -f -

.PHONY: kind-deploy-saas-run-db-setup
kind-deploy-saas-run-db-setup: export KUBECONFIG = ${PWD}/kubeconfig
kind-deploy-saas-run-db-setup:
	 $(KUBECTL) create -f config/local-setup/workloads/db-setup-pipelinerun.yaml

.PHONY: kind-cleanup-saas
kind-cleanup-saas: export KUBECONFIG = ${PWD}/kubeconfig
kind-cleanup-saas: ## Runs the 3scale SaaS dev environment database setup using the values configured in seed.env
	-$(KUSTOMIZE) build config/local-setup | $(KUBECTL) delete -f -
	-$(KUBECTL) get pod --no-headers -o name | grep -v saas-operator | xargs $(KUBECTL) delete --grace-period=0 --force
	-$(KUBECTL) get pvc --no-headers -o name | xargs $(KUBECTL) delete

.PHONY: kind-local-setup
kind-local-setup: export KUBECONFIG = ${PWD}/kubeconfig
kind-local-setup:
	@[ $(CONTAINER_TOOL) == "podman" ] && echo "podman not supported with 'kind-local-setup', please use docker instead" && exit -1
	$(MAKE) kind-deploy-saas
	$(MAKE) kind-deploy-saas-run-db-setup

##@ Release

.PHONY: prepare-alpha-release
prepare-alpha-release: bump-release generate fmt vet manifests assets vendor bundle ## Generates bundle manifests for alpha channel release
	$(MAKE) bundle CHANNELS=alpha DEFAULT_CHANNEL=alpha

.PHONY: prepare-stable-release
prepare-stable-release: bump-release generate fmt vet manifests assets vendor bundle refdocs ## Generates bundle manifests for stable channel release
	$(MAKE) bundle CHANNELS=alpha,stable DEFAULT_CHANNEL=stable

bump-release: ## Write the release name to the version package and to the Makefile
	sed -i 's/^VERSION ?= .*/VERSION ?= $(VERSION)/' Makefile
	sed -i 's/version string = "v\(.*\)"/version string = "v$(VERSION)"/g' internal/pkg/version/version.go

# The shared publisher owns ordering, immutable publication and recovery.
CHANNEL ?= alpha

.PHONY: release-prepare
release-prepare: ## Prepare and verify the explicitly reserved release version.
	$(MAKE) verify-generated
	$(MAKE) prepare-$(CHANNEL)-release
	@grep -Fxq 'VERSION ?= $(VERSION)' Makefile
	@grep -Fq 'version string = "v$(VERSION)"' internal/pkg/version/version.go

.PHONY: release-check
release-check: ## Run checks before exposing release artifacts.
	$(MAKE) test TEST_GH_ACTIONS_OUTPUT=true
	$(MAKE) e2e-test TEST_GH_ACTIONS_OUTPUT=true IMG=$(IMAGE_TAG_BASE):test

.PHONY: release-operator-build release-operator-push
release-operator-build: container-buildx
release-operator-push: container-pushx

.PHONY: release-bundle
release-bundle: ## Regenerate the bundle with the supplied immutable operator IMG.
	@if [ "$(CHANNEL)" = stable ]; then \
		$(MAKE) bundle CHANNELS=alpha,stable DEFAULT_CHANNEL=stable; \
	else \
		$(MAKE) bundle CHANNELS=alpha DEFAULT_CHANNEL=alpha; \
	fi

.PHONY: release-bundle-build release-bundle-push release-bundle-validate
release-bundle-build: bundle-build
release-bundle-push: bundle-push
release-bundle-validate: bundle-validate

.PHONY: release-catalog
release-catalog: ## Append the supplied immutable BUNDLE_IMGS to the restored catalog.
	$(MAKE) catalog-add-bundle-to-$(CHANNEL)
	$(MAKE) catalog-validate

.PHONY: release-catalog-build release-catalog-push
release-catalog-build: catalog-build
release-catalog-push: catalog-push

##@ Other

.PHONY: refdocs
refdocs: ## Generates api reference documentation from code
refdocs: crd-ref-docs
	$(CRD_REFDOCS) \
		--source-path=api \
		--max-depth=10 \
		--config=docs/api-reference/config.yaml \
		--renderer=asciidoctor \
		--output-path=docs/api-reference/reference.asciidoc

.PHONY: clean
clean: ## Clean project directory
	rm -rf $(LOCALBIN) $(COVERPROFILE) kubeconfig