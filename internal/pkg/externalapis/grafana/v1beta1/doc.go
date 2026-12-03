// Package v1beta1 contains the subset of the grafana.integreatly.org/v1beta1
// API used by saas-operator. The types are copied from
// github.com/grafana/grafana-operator/v5 (Apache-2.0, v5.15.0) so that the
// operator doesn't need to depend on the whole module. Only GrafanaDashboard
// is included.
//
// +kubebuilder:object:generate=true
// +kubebuilder:skip
// +groupName=grafana.integreatly.org
package v1beta1

import (
	"k8s.io/apimachinery/pkg/runtime/schema"
	"sigs.k8s.io/controller-runtime/pkg/scheme"
)

var (
	// GroupVersion is group version used to register these objects
	GroupVersion = schema.GroupVersion{Group: "grafana.integreatly.org", Version: "v1beta1"}

	// SchemeBuilder is used to add go types to the GroupVersionKind scheme.
	SchemeBuilder = &scheme.Builder{GroupVersion: GroupVersion}

	// AddToScheme adds the types in this group-version to the given scheme.
	AddToScheme = SchemeBuilder.AddToScheme
)

type GrafanaPlugin struct {
	Name    string `json:"name"`
	Version string `json:"version"`
}

type PluginList []GrafanaPlugin
