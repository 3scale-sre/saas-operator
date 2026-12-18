{
    "annotations": {
        "list": [
            {
                "builtIn": 1,
                "datasource": {
                    "type": "grafana",
                    "uid": "-- Grafana --"
                },
                "enable": true,
                "hide": true,
                "iconColor": "rgba(0, 211, 255, 1)",
                "name": "Annotations & Alerts",
                "type": "dashboard"
            }
        ]
    },
    "editable": true,
    "graphTooltip": 0,
    "links": [],
    "panels": [
        {
            "collapsed": false,
            "gridPos": {
                "h": 1,
                "w": 24,
                "x": 0,
                "y": 0
            },
            "id": 20,
            "panels": [],
            "repeat": "service_id",
            "title": "$service_id - $service_name",
            "type": "row"
        },
        {
            "datasource": {
                "type": "prometheus",
                "uid": "${datasource}"
            },
            "gridPos": {
                "h": 10,
                "w": 12,
                "x": 0,
                "y": 1
            },
            "id": 60,
            "links": [],
            "targets": [
                {
                    "expr": "sum(rate(upstream_status{namespace=\"$namespace\", pod=~'apicast-$env.*', service_id=\"$service_id\"}[1m])) by (status)",
                    "format": "time_series",
                    "intervalFactor": 1,
                    "legendFormat": "{{`{{status}}`}}",
                    "refId": "A"
                }
            ],
            "title": "Upstream HTTP status codes (per second rate)",
            "type": "timeseries",
            "fieldConfig": {
                "defaults": {
                    "custom": {
                        "axisPlacement": "auto",
                        "drawStyle": "line",
                        "showPoints": "never",
                        "lineWidth": 1,
                        "fillOpacity": 10,
                        "spanNulls": false
                    },
                    "unit": "short",
                    "decimals": 0
                },
                "overrides": []
            },
            "options": {
                "legend": {
                    "displayMode": "list",
                    "showLegend": true,
                    "placement": "bottom",
                    "calcs": []
                },
                "tooltip": {
                    "mode": "multi",
                    "sort": "desc"
                }
            },
            "pluginVersion": "12.3.0"
        },
        {
            "gridPos": {
                "h": 10,
                "w": 12,
                "x": 12,
                "y": 1
            },
            "id": 63,
            "links": [],
            "targets": [
                {
                    "expr": "histogram_quantile($percentile/100, sum(rate(total_response_time_seconds_bucket{namespace=\"$namespace\", pod=~'apicast-$env.*', service_id=\"$service_id\"}[1m])) by (le))",
                    "format": "time_series",
                    "intervalFactor": 1,
                    "legendFormat": "Total request time",
                    "refId": "A"
                },
                {
                    "expr": "histogram_quantile($percentile/100, sum(rate(upstream_response_time_seconds_bucket{namespace=\"$namespace\", pod=~'apicast-$env.*', service_id=\"$service_id\"}[1m])) by (le))",
                    "format": "time_series",
                    "intervalFactor": 1,
                    "legendFormat": "Upstream request time",
                    "refId": "B"
                }
            ],
            "title": "Total request time vs upstream request time (${percentile}th percentile)",
            "type": "timeseries",
            "fieldConfig": {
                "defaults": {
                    "custom": {
                        "axisPlacement": "auto",
                        "drawStyle": "line",
                        "showPoints": "never",
                        "lineWidth": 1,
                        "fillOpacity": 50,
                        "spanNulls": false
                    },
                    "unit": "s"
                },
                "overrides": []
            },
            "options": {
                "legend": {
                    "displayMode": "list",
                    "showLegend": true,
                    "placement": "bottom",
                    "calcs": []
                },
                "tooltip": {
                    "mode": "multi",
                    "sort": "desc"
                }
            },
            "pluginVersion": "12.3.0"
        },
        {
            "datasource": {
                "type": "prometheus",
                "uid": "${datasource}"
            },
            "gridPos": {
                "h": 10,
                "w": 12,
                "x": 0,
                "y": 11
            },
            "id": 58,
            "links": [],
            "targets": [
                {
                    "expr": "sum(rate(total_response_time_seconds_bucket{namespace=\"$namespace\", pod=~\"apicast-$env-.*\", service_id=\"$service_id\"}[1m])) by (le)",
                    "format": "heatmap",
                    "instant": false,
                    "intervalFactor": 10,
                    "legendFormat": "{{`{{le}}`}}",
                    "refId": "A"
                }
            ],
            "title": "Response time heatmap (by time bucket)",
            "type": "heatmap",
            "fieldConfig": {
                "defaults": {},
                "overrides": []
            },
            "options": {
                "calculate": false,
                "calculation": {},
                "color": {
                    "scheme": "Oranges",
                    "fill": "#73BF69",
                    "reverse": false,
                    "exponent": 0.5,
                    "steps": 128,
                    "mode": "opacity",
                    "scale": "exponential"
                },
                "cellGap": 2,
                "yAxis": {
                    "axisPlacement": "left",
                    "reverse": false,
                    "unit": "s",
                    "decimals": 0
                },
                "cellValues": {},
                "rowsFrame": {
                    "layout": "auto"
                },
                "legend": {
                    "show": true
                },
                "showValue": "never",
                "tooltip": {
                    "mode": "single",
                    "yHistogram": true
                },
                "exemplars": {
                    "color": "rgba(255,0,255,0.7)"
                }
            },
            "pluginVersion": "12.3.0"
        },
        {
            "datasource": {
                "type": "prometheus",
                "uid": "${datasource}"
            },
            "gridPos": {
                "h": 10,
                "w": 12,
                "x": 12,
                "y": 11
            },
            "id": 61,
            "links": [],
            "targets": [
                {
                    "expr": "sum(rate(upstream_response_time_seconds_bucket{namespace=\"$namespace\", pod=~'apicast-$env.*', service_id=\"$service_id\"}[1m])) by (le)",
                    "format": "heatmap",
                    "intervalFactor": 10,
                    "legendFormat": "{{`{{le}}`}}",
                    "refId": "A"
                }
            ],
            "title": "Upstream response time heatmap (by time bucket)",
            "type": "heatmap",
            "fieldConfig": {
                "defaults": {},
                "overrides": []
            },
            "options": {
                "calculate": false,
                "calculation": {},
                "color": {
                    "scheme": "Oranges",
                    "fill": "#FADE2A",
                    "reverse": false,
                    "exponent": 0.5,
                    "steps": 128,
                    "mode": "opacity",
                    "scale": "exponential"
                },
                "cellGap": 2,
                "yAxis": {
                    "axisPlacement": "left",
                    "reverse": false,
                    "unit": "s",
                    "decimals": 0
                },
                "cellValues": {},
                "rowsFrame": {
                    "layout": "auto"
                },
                "legend": {
                    "show": true
                },
                "showValue": "never",
                "tooltip": {
                    "mode": "single",
                    "yHistogram": true
                },
                "exemplars": {
                    "color": "rgba(255,0,255,0.7)"
                }
            },
            "pluginVersion": "12.3.0"
        }
    ],
    "refresh": "30s",
    "schemaVersion": 42,
    "tags": [
        "3scale",
        "apicast"
    ],
    "templating": {
        "list": [
            {
                "current": {
                    "text": "Prometheus",
                    "value": "Prometheus"
                },
                "hide": 0,
                "includeAll": false,
                "label": null,
                "multi": false,
                "name": "datasource",
                "options": [],
                "query": "prometheus",
                "refresh": 1,
                "regex": "",
                "skipUrlSync": false,
                "type": "datasource"
            },
            {
                "allValue": null,
                "current": {
                    "tags": [],
                    "text": "{{ .Namespace }}",
                    "value": "{{ .Namespace }}"
                },
                "hide": 0,
                "includeAll": false,
                "label": "namespace",
                "multi": false,
                "name": "namespace",
                "options": [
                    {
                        "selected": true,
                        "text": "{{ .Namespace }}",
                        "value": "{{ .Namespace }}"
                    }
                ],
                "query": "{{ .Namespace }}",
                "skipUrlSync": false,
                "type": "custom"
            },
            {
                "allValue": null,
                "current": {
                    "selected": false,
                    "tags": [],
                    "text": "production",
                    "value": "production"
                },
                "hide": 0,
                "includeAll": false,
                "label": "environment",
                "multi": false,
                "name": "env",
                "options": [
                    {
                        "selected": true,
                        "text": "production",
                        "value": "production"
                    },
                    {
                        "selected": false,
                        "text": "staging",
                        "value": "staging"
                    }
                ],
                "query": "production,staging",
                "skipUrlSync": false,
                "type": "custom"
            },
            {
                "allValue": null,
                "datasource": {
                    "type": "prometheus",
                    "uid": "${datasource}"
                },
                "definition": "label_values(total_response_time_seconds_bucket{pod=~'apicast-$env.*'}, service_id)",
                "hide": 0,
                "includeAll": false,
                "label": "",
                "multi": true,
                "name": "service_id",
                "options": [],
                "query": "label_values(total_response_time_seconds_bucket{pod=~'apicast-$env.*'}, service_id)",
                "refresh": 2,
                "regex": "",
                "skipUrlSync": false,
                "sort": 0,
                "type": "query"
            },
            {
                "allValue": null,
                "current": {
                    "text": "api",
                    "value": "api"
                },
                "datasource": {
                    "type": "prometheus",
                    "uid": "${datasource}"
                },
                "definition": "label_values(total_response_time_seconds_bucket{pod=~\"apicast-$env-.*\", service_id=\"$service_id\"}, service_system_name)",
                "hide": 2,
                "includeAll": false,
                "label": "",
                "multi": true,
                "name": "service_name",
                "options": [],
                "query": "label_values(total_response_time_seconds_bucket{pod=~\"apicast-$env-.*\", service_id=\"$service_id\"}, service_system_name)",
                "refresh": 1,
                "regex": "",
                "skipUrlSync": false,
                "sort": 0,
                "type": "query"
            },
            {
                "allValue": null,
                "current": {
                    "tags": [],
                    "text": "95",
                    "value": "95"
                },
                "hide": 0,
                "includeAll": false,
                "label": null,
                "multi": false,
                "name": "percentile",
                "options": [
                    {
                        "selected": false,
                        "text": "99",
                        "value": "99"
                    },
                    {
                        "selected": true,
                        "text": "95",
                        "value": "95"
                    },
                    {
                        "selected": false,
                        "text": "90",
                        "value": "90"
                    },
                    {
                        "selected": false,
                        "text": "80",
                        "value": "80"
                    },
                    {
                        "selected": false,
                        "text": "70",
                        "value": "70"
                    },
                    {
                        "selected": false,
                        "text": "50",
                        "value": "50"
                    }
                ],
                "query": "99, 95, 90, 80, 70, 50",
                "skipUrlSync": false,
                "type": "custom"
            }
        ]
    },
    "time": {
        "from": "now-15m",
        "to": "now"
    },
    "timepicker": {
        "refresh_intervals": [
            "5s",
            "10s",
            "30s",
            "1m",
            "5m",
            "15m",
            "30m",
            "1h",
            "2h",
            "1d"
        ]
    },
    "timezone": "",
    "title": "3scale APIcast Services"
}