package controllers

import (
	"testing"

	"github.com/3scale-sre/basereconciler/config"
	"github.com/ohler55/ojg/jp"
	"k8s.io/apimachinery/pkg/runtime/schema"
)

// basereconciler reconciles 'spec.template.metadata.annotations' as a whole map: when the
// desired and live maps differ it replaces the live map with the desired one. Anything added
// to the pod template by someone other than the operator is therefore reverted, which is what
// happened to 'kubectl.kubernetes.io/restartedAt' after 'oc rollout restart' (saas-operator
// logged it as a 'prop-removed' diff and the rollout never happened). The annotation must be
// in the ignore list, and normalize() ignores a property by parsing it as a JSONPath and
// deleting it from both sides, so the registered string has to actually address that key.
func TestWorkloadsIgnoreRestartedAtAnnotation(t *testing.T) {
	const restartedAt = "spec.template.metadata.annotations['kubectl.kubernetes.io/restartedAt']"

	for _, gvk := range []schema.GroupVersionKind{
		{Group: "apps", Version: "v1", Kind: "Deployment"},
		{Group: "apps", Version: "v1", Kind: "StatefulSet"},
	} {
		t.Run(gvk.Kind, func(t *testing.T) {
			cfg, err := config.GetDefaultReconcileConfigForGVK(gvk)
			if err != nil {
				t.Fatalf("no reconcile config registered for %s: %v", gvk.Kind, err)
			}

			var registered bool

			for _, p := range cfg.IgnoreProperties {
				if p == restartedAt {
					registered = true
					break
				}
			}

			if !registered {
				t.Fatalf("%s ignore list does not carry %q: %v", gvk.Kind, restartedAt, cfg.IgnoreProperties)
			}

			// The property is deleted from both the desired and the live object on every
			// reconciliation, so it has to be a no-op (no error) when the key is absent.
			expr, err := jp.ParseString(restartedAt)
			if err != nil {
				t.Fatalf("registered property is not a valid JSONPath: %v", err)
			}

			template := func(annotations map[string]any) map[string]any {
				return map[string]any{
					"spec": map[string]any{
						"template": map[string]any{
							"metadata": map[string]any{"annotations": annotations},
						},
					},
				}
			}

			obj := template(map[string]any{
				"kubectl.kubernetes.io/restartedAt": "2026-12-07T15:06:20Z",
				"marin3r.3scale.net/node-id":        "apicast-production",
			})
			if err := expr.Del(obj); err != nil {
				t.Fatalf("deleting the annotation failed: %v", err)
			}

			annotations := obj["spec"].(map[string]any)["template"].(map[string]any)["metadata"].(map[string]any)["annotations"].(map[string]any)
			if _, ok := annotations["kubectl.kubernetes.io/restartedAt"]; ok {
				t.Errorf("%q survived the delete: %v", restartedAt, annotations)
			}

			if _, ok := annotations["marin3r.3scale.net/node-id"]; !ok {
				t.Errorf("deleting the annotation dropped the operator's own annotations: %v", annotations)
			}

			if err := expr.Del(template(map[string]any{"marin3r.3scale.net/node-id": "apicast-production"})); err != nil {
				t.Errorf("deleting an absent annotation must be a no-op, got: %v", err)
			}
		})
	}
}
