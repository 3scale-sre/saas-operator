package externalsecret

import (
	externalsecretsv1 "github.com/3scale-sre/saas-operator/internal/pkg/externalapis/externalsecrets/v1"
	metav1 "k8s.io/apimachinery/pkg/apis/meta/v1"
	"k8s.io/apimachinery/pkg/types"
)

func New(key types.NamespacedName, labels map[string]string,
	secretStoreName, secretStoreKind string, refreshInterval metav1.Duration,
	data []externalsecretsv1.ExternalSecretData) *externalsecretsv1.ExternalSecret {
	return &externalsecretsv1.ExternalSecret{
		ObjectMeta: metav1.ObjectMeta{
			Name:      key.Name,
			Namespace: key.Namespace,
			Labels:    labels,
		},
		Spec: externalsecretsv1.ExternalSecretSpec{
			SecretStoreRef: externalsecretsv1.SecretStoreRef{
				Name: secretStoreName,
				Kind: secretStoreKind,
			},
			Target: externalsecretsv1.ExternalSecretTarget{
				Name:           key.Name,
				CreationPolicy: "Owner",
				DeletionPolicy: "Retain",
			},
			RefreshInterval: &refreshInterval,
			Data:            data,
		},
	}
}
