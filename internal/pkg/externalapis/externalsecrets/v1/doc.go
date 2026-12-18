// Package v1 contains the subset of the external-secrets.io/v1 API
// used by saas-operator. The types are copied from
// github.com/external-secrets/external-secrets (Apache-2.0, originally v0.11.0)
// so that the operator doesn't need to depend on the whole module. Only
// ExternalSecret is included, and only the fields the operator uses are
// guaranteed to be present (e.g. spec.refreshPolicy of v0.20.4 is not).
//
// +kubebuilder:object:generate=true
// +kubebuilder:skip
// +groupName=external-secrets.io
// +versionName=v1
package v1

import (
	"k8s.io/apimachinery/pkg/runtime/schema"
	"sigs.k8s.io/controller-runtime/pkg/scheme"
)

var (
	// SchemeGroupVersion is group version used to register these objects.
	SchemeGroupVersion = schema.GroupVersion{Group: "external-secrets.io", Version: "v1"}

	// SchemeBuilder is used to add go types to the GroupVersionKind scheme.
	SchemeBuilder = &scheme.Builder{GroupVersion: SchemeGroupVersion}

	// AddToScheme adds the types in this group-version to the given scheme.
	AddToScheme = SchemeBuilder.AddToScheme
)

func init() {
	SchemeBuilder.Register(&ExternalSecret{}, &ExternalSecretList{})
}
