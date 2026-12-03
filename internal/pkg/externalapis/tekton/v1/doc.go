// Package v1 contains the subset of the tekton.dev/v1 API used by
// saas-operator (Task and Pipeline, trimmed to the fields the operator can
// set). The types are copied from github.com/tektoncd/pipeline (Apache-2.0,
// v1.0.x) so that the operator doesn't need to depend on the whole module,
// which drags in knative.dev/pkg, cel-go and most of the Kubernetes tooling.
//
// +kubebuilder:object:generate=true
// +kubebuilder:skip
// +groupName=tekton.dev
package v1

import (
	"k8s.io/apimachinery/pkg/runtime/schema"
	"sigs.k8s.io/controller-runtime/pkg/scheme"
)

var (
	// SchemeGroupVersion is group version used to register these objects.
	SchemeGroupVersion = schema.GroupVersion{Group: "tekton.dev", Version: "v1"}

	// SchemeBuilder is used to add go types to the GroupVersionKind scheme.
	SchemeBuilder = &scheme.Builder{GroupVersion: SchemeGroupVersion}

	// AddToScheme adds the types in this group-version to the given scheme.
	AddToScheme = SchemeBuilder.AddToScheme
)

func init() {
	SchemeBuilder.Register(&Task{}, &TaskList{}, &Pipeline{}, &PipelineList{})
}
