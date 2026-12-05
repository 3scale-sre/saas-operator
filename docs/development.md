# Development

## Generated source

After changing dependencies, API types, controller markers or dashboard templates, run:

```bash
make update-generated
```

Commit the resulting source changes with the inputs. This is the canonical ordered
generation command: it refreshes vendored dependencies, DeepCopy code, CRD/RBAC/webhook
manifests, embedded dashboard assets, API reference documentation and Go formatting.
It always uses `VERSION=0.0.0-dev` and the corresponding development `IMG`, even
when invoked by release preparation; it does not generate release bundles or
catalogs or substitute a reserved release identity.

Generator versions are pinned in the Makefile. Embedded dashboards use
`go-bindata v3.1.2+incompatible` with fixed mode `0644` and Unix timestamp `1`, so
checkout timestamps and modes do not change `bindata.go`. The positive timestamp
is required by the generator's override semantics. Asset names, bytes and real sizes
remain available through the existing lookup/stat APIs; restored assets remain readable.
Local development and release generation both use `make assets` and its single
`go:generate` directive.

The required generated-source PR check runs `make verify-generated`, which regenerates
these outputs and fails if any tracked file differs from `HEAD` (including staged
changes), or any nonignored untracked file remains. Run it from a clean checkout after
committing inputs and generated outputs. It does not reset or stage your files.

If that check fails, either run `make update-generated` locally or download the
check's repair artifact from the Actions run. From the same PR revision, apply its
`repair.patch`, review the changes, and commit and push them:

```bash
git apply --binary /path/to/repair.patch
git add <changed-generated-files>
git commit -m "Update generated source"
git push
```

The binary patch includes generated additions and deletions. A generator failure is
still a failing check: inspect its log and fix the input/tool error before relying
on a possibly partial repair patch.

## Images

## Controller image

The operator controller image can be built locally with `container-buildx`; `IMG`
and `VERSION` override the development defaults.

The default image is `quay.io/3scale-sre/saas-operator:v0.0.0-dev`.
The Makefile and checked-in Go version use the development-only identity `0.0.0-dev`,
not the release version ledger. Keep that default on `main`; the shared publisher
supplies explicit reserved release versions in separate generated source snapshots.

## Bundle image

Run `make bundle` before `make bundle-build`: the generated `bundle/` and root
`bundle.Dockerfile` are ignored, not checked into `main`. Generation uses source
manifest/CRD/RBAC/scorecard templates under `config/`, with alpha channel metadata
by default. `VERSION` selects the OLM version, `IMG` selects the operator image, and
`BUNDLE_IMG` defaults to `quay.io/3scale-sre/saas-operator-bundle:v$(VERSION)`.
`CATALOG_IMG` defaults to `quay.io/3scale-sre/saas-operator-catalog:v$(VERSION)`.
The generated `catalog/` is also ignored; restore the existing graph from the protected
`catalog` branch before catalog operations rather than initializing an empty catalog.

Publication is owned by the shared publisher, not a local aggregate target.
See [Release](release.md) for the catalog branch, immutable image references,
required checks and recovery procedure.

## Running the operator

### Running the operator locally against a kubeconfig cluster

```bash
# run the operator watching specific namespace, otherwise will watch all namespaces
make run WATCH_NAMESPACE=example
```

### Running the operator locally against a kind cluster

```bash
# create a kind cluster
make kind-create
# export the kubeconfig
export KUBECONFIG=$PWD/kubeconfig
# install operator CRDs
make install
# install required APIs CRDs
kubectl apply -f config/test/external-apis/
# run the operator
make run
```

### Running the operator inside a kind cluster

You can then run the operator with the following command:

```bash
# build the operator image
make docker-build
# create a kind cluster
make kind-create
# export the kubeconfig
export KUBECONFIG=$PWD/kubeconfig
# install operator CRDs
make kind-deploy
```

## Debugging the operator

In [3scale-sre/saas-operator#180](https://github.com/3scale-sre/saas-operator/pull/180),
the support for `pprof` was added and now can be set by the `PROFILER_*` environment variables.

| Variable              | Format | Default | Information                                    |
| --------------------- | ------ | ------- | ---------------------------------------------- |
| PROFILER_ENABLE       | bool   | false   | Enables or disables the pprof profiler service |
| PROFILER_BIND_ADDRESS | string | 0.0.0.0 | Listen address for the pprof http server       |
| PROFILER_BIND_ORT     | string | 6060    | Listen port for the pprof http server          |

Once the operator is started with the profiler enabled, it can be acccessed on the `:6060` port.
If the operator is running in a remote cluster, use the port forwared kubectl tool:

`oc port-forward $(oc get pods -o name -l  control-plane=controller-manager) 6060:6060`

```
❯ oc port-forward $(oc get pods -o name -l  control-plane=controller-manager) 6060:6060
Forwarding from 127.0.0.1:6060 -> 6060
Forwarding from [::1]:6060 -> 6060
Handling connection for 6060
Handling connection for 6060
Handling connection for 6060

```

Once is up, you can connect to the profile via HTTP: http://localhost:6060/debug/pprof/

[![pprof](pprof.png)](http://localhost:6060/debug/pprof/)

More information about how to use `pprof` at https://github.com/google/pprof