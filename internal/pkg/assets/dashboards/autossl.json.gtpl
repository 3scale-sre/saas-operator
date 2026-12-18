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
    "id": 1,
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
            "title": "Application",
            "type": "row"
        },
        {
            "datasource": {
                "type": "prometheus",
                "uid": "${datasource}"
            },
            "gridPos": {
                "h": 8,
                "w": 12,
                "x": 0,
                "y": 1
            },
            "id": 22,
            "links": [],
            "targets": [
                {
                    "expr": "sum(increase(autossl_domains_allowed{namespace='$namespace', pod=~'autossl.*'}[24h])) by (status)",
                    "format": "time_series",
                    "intervalFactor": 1,
                    "legendFormat": "{{`{{state}}`}}",
                    "refId": "A"
                }
            ],
            "title": "Domain validations (last 24h)",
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
                    "unit": "short"
                },
                "overrides": [
                    {
                        "matcher": {
                            "id": "byName",
                            "options": "error"
                        },
                        "properties": [
                            {
                                "id": "color",
                                "value": {
                                    "fixedColor": "#C4162A",
                                    "mode": "fixed"
                                }
                            }
                        ]
                    }
                ]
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
                    "sort": "none"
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
                "h": 8,
                "w": 12,
                "x": 12,
                "y": 1
            },
            "id": 24,
            "links": [],
            "targets": [
                {
                    "expr": "sum(increase(autossl_letsencrypt_requests{namespace='$namespace', pod=~'autossl.*'}[24h])) by (status)",
                    "format": "time_series",
                    "intervalFactor": 1,
                    "legendFormat": "{{`{{state}}`}}",
                    "refId": "A"
                }
            ],
            "title": "Let's encrypt issued certificates (last 24h)",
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
                    "unit": "short"
                },
                "overrides": [
                    {
                        "matcher": {
                            "id": "byName",
                            "options": "error"
                        },
                        "properties": [
                            {
                                "id": "color",
                                "value": {
                                    "fixedColor": "#C4162A",
                                    "mode": "fixed"
                                }
                            }
                        ]
                    },
                    {
                        "matcher": {
                            "id": "byName",
                            "options": "ok"
                        },
                        "properties": [
                            {
                                "id": "color",
                                "value": {
                                    "fixedColor": "#37872D",
                                    "mode": "fixed"
                                }
                            }
                        ]
                    }
                ]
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
                    "sort": "none"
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
                "h": 8,
                "w": 12,
                "x": 0,
                "y": 9
            },
            "id": 26,
            "links": [],
            "targets": [
                {
                    "expr": "sum(nginx_http_connections{namespace='$namespace', pod=~'autossl.*'}) by (state)",
                    "format": "time_series",
                    "intervalFactor": 1,
                    "legendFormat": "{{`{{state}}`}}",
                    "refId": "A"
                }
            ],
            "title": "Autossl Connections",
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
                    "unit": "short"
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
                    "sort": "none"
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
                "h": 8,
                "w": 12,
                "x": 12,
                "y": 9
            },
            "id": 28,
            "links": [],
            "targets": [
                {
                    "expr": "sum(nginx_metric_errors_total{namespace='$namespace', pod=~'autossl.*'})",
                    "format": "time_series",
                    "intervalFactor": 1,
                    "legendFormat": "errors",
                    "refId": "A"
                }
            ],
            "title": "Prometheus Metrics Errors",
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
                    "unit": "short"
                },
                "overrides": [
                    {
                        "matcher": {
                            "id": "byName",
                            "options": "errors"
                        },
                        "properties": [
                            {
                                "id": "color",
                                "value": {
                                    "fixedColor": "#C4162A",
                                    "mode": "fixed"
                                }
                            }
                        ]
                    }
                ]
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
                    "sort": "none"
                }
            },
            "pluginVersion": "12.3.0"
        },
        {
            "collapsed": false,
            "gridPos": {
                "h": 1,
                "w": 24,
                "x": 0,
                "y": 17
            },
            "id": 13,
            "panels": [],
            "title": "Pods",
            "type": "row"
        },
        {
            "datasource": {
                "type": "prometheus",
                "uid": "${datasource}"
            },
            "gridPos": {
                "h": 3,
                "w": 6,
                "x": 0,
                "y": 18
            },
            "hideTimeOverride": true,
            "id": 30,
            "links": [],
            "maxDataPoints": 100,
            "targets": [
                {
                    "expr": "kube_deployment_status_replicas_available{namespace='$namespace',deployment=~'autossl.*'}",
                    "format": "time_series",
                    "intervalFactor": 1,
                    "refId": "A"
                }
            ],
            "timeFrom": "30s",
            "timeShift": "30s",
            "title": "Running pods",
            "type": "stat",
            "fieldConfig": {
                "defaults": {
                    "unit": "none",
                    "decimals": 0,
                    "thresholds": {
                        "mode": "absolute",
                        "steps": [
                            {
                                "value": null,
                                "color": "#F2495C"
                            },
                            {
                                "value": 1,
                                "color": "rgba(237, 129, 40, 0.89)"
                            },
                            {
                                "value": 2,
                                "color": "#299c46"
                            }
                        ]
                    },
                    "mappings": [
                        {
                            "type": "special",
                            "options": {
                                "match": "null",
                                "result": {
                                    "text": "0",
                                    "color": "#F2495C"
                                }
                            }
                        }
                    ]
                },
                "overrides": []
            },
            "options": {
                "reduceOptions": {
                    "calcs": [
                        "mean"
                    ]
                },
                "orientation": "horizontal",
                "graphMode": "none",
                "colorMode": "background"
            },
            "pluginVersion": "12.3.0"
        },
        {
            "datasource": {
                "type": "prometheus",
                "uid": "${datasource}"
            },
            "gridPos": {
                "h": 3,
                "w": 6,
                "x": 6,
                "y": 18
            },
            "hideTimeOverride": true,
            "id": 32,
            "links": [],
            "maxDataPoints": 100,
            "targets": [
                {
                    "expr": "kube_deployment_status_replicas_unavailable{namespace='$namespace',deployment=~'autossl.*'}",
                    "format": "time_series",
                    "intervalFactor": 1,
                    "refId": "A"
                }
            ],
            "timeFrom": "30s",
            "timeShift": "30s",
            "title": "Unavailable pods",
            "type": "stat",
            "fieldConfig": {
                "defaults": {
                    "unit": "none",
                    "decimals": 0,
                    "thresholds": {
                        "mode": "absolute",
                        "steps": [
                            {
                                "value": null,
                                "color": "#299c46"
                            },
                            {
                                "value": 1,
                                "color": "rgba(237, 129, 40, 0.89)"
                            },
                            {
                                "value": 2,
                                "color": "#d44a3a"
                            }
                        ]
                    },
                    "mappings": [
                        {
                            "type": "special",
                            "options": {
                                "match": "null",
                                "result": {
                                    "text": "0",
                                    "color": "#299c46"
                                }
                            }
                        }
                    ]
                },
                "overrides": []
            },
            "options": {
                "reduceOptions": {
                    "calcs": [
                        "mean"
                    ]
                },
                "orientation": "horizontal",
                "graphMode": "none",
                "colorMode": "background"
            },
            "pluginVersion": "12.3.0"
        },
        {
            "datasource": {
                "type": "prometheus",
                "uid": "${datasource}"
            },
            "gridPos": {
                "h": 3,
                "w": 6,
                "x": 12,
                "y": 18
            },
            "hideTimeOverride": true,
            "id": 37,
            "links": [],
            "maxDataPoints": 100,
            "targets": [
                {
                    "expr": "count(count(container_memory_working_set_bytes{namespace='$namespace',pod=~'autossl.*'}) by (node))",
                    "format": "time_series",
                    "intervalFactor": 1,
                    "refId": "A"
                }
            ],
            "timeFrom": "30s",
            "timeShift": "30s",
            "title": "Pods distributed on hosts",
            "type": "stat",
            "fieldConfig": {
                "defaults": {
                    "unit": "none",
                    "decimals": 0,
                    "thresholds": {
                        "mode": "absolute",
                        "steps": [
                            {
                                "value": null,
                                "color": "#F2495C"
                            },
                            {
                                "value": 1,
                                "color": "rgba(237, 129, 40, 0.89)"
                            },
                            {
                                "value": 2,
                                "color": "#299c46"
                            }
                        ]
                    },
                    "mappings": [
                        {
                            "type": "special",
                            "options": {
                                "match": "null",
                                "result": {
                                    "text": "0",
                                    "color": "#F2495C"
                                }
                            }
                        }
                    ]
                },
                "overrides": []
            },
            "options": {
                "reduceOptions": {
                    "calcs": [
                        "mean"
                    ]
                },
                "orientation": "horizontal",
                "graphMode": "none",
                "colorMode": "background"
            },
            "pluginVersion": "12.3.0"
        },
        {
            "datasource": {
                "type": "prometheus",
                "uid": "${datasource}"
            },
            "gridPos": {
                "h": 3,
                "w": 6,
                "x": 18,
                "y": 18
            },
            "hideTimeOverride": true,
            "id": 36,
            "links": [],
            "maxDataPoints": 100,
            "targets": [
                {
                    "expr": "max(sum(delta(kube_pod_container_status_restarts_total{namespace='$namespace',pod=~'autossl.*'}[5m])) by (pod))",
                    "format": "time_series",
                    "intervalFactor": 1,
                    "legendFormat": "",
                    "refId": "A"
                }
            ],
            "timeFrom": "30s",
            "timeShift": "30s",
            "title": "Max pods restarts (last 5 minutes)",
            "type": "stat",
            "fieldConfig": {
                "defaults": {
                    "unit": "none",
                    "decimals": 0,
                    "thresholds": {
                        "mode": "absolute",
                        "steps": [
                            {
                                "value": null,
                                "color": "#299c46"
                            },
                            {
                                "value": 1,
                                "color": "rgba(237, 129, 40, 0.89)"
                            },
                            {
                                "value": 2,
                                "color": "#d44a3a"
                            }
                        ]
                    },
                    "mappings": [
                        {
                            "type": "special",
                            "options": {
                                "match": "null",
                                "result": {
                                    "text": "0",
                                    "color": "#299c46"
                                }
                            }
                        }
                    ]
                },
                "overrides": []
            },
            "options": {
                "reduceOptions": {
                    "calcs": [
                        "mean"
                    ]
                },
                "orientation": "horizontal",
                "graphMode": "none",
                "colorMode": "background"
            },
            "pluginVersion": "12.3.0"
        },
        {
            "datasource": {
                "type": "prometheus",
                "uid": "${datasource}"
            },
            "gridPos": {
                "h": 7,
                "w": 24,
                "x": 0,
                "y": 21
            },
            "id": 11,
            "links": [],
            "targets": [
                {
                    "expr": "kube_deployment_status_replicas{namespace='$namespace',deployment=~'autossl.*'}",
                    "format": "time_series",
                    "intervalFactor": 2,
                    "legendFormat": "total-pods",
                    "legendLink": null,
                    "refId": "A",
                    "step": 10
                },
                {
                    "expr": "kube_deployment_status_replicas_available{namespace='$namespace',deployment=~'autossl.*'}",
                    "format": "time_series",
                    "intervalFactor": 1,
                    "legendFormat": "avail-pods",
                    "refId": "B"
                },
                {
                    "expr": "kube_deployment_status_replicas_unavailable{namespace='$namespace',deployment=~'autossl.*'}",
                    "format": "time_series",
                    "intervalFactor": 1,
                    "legendFormat": "unavail-pods",
                    "refId": "C"
                },
                {
                    "expr": "count(count(container_memory_working_set_bytes{namespace='$namespace',pod=~'autossl.*'}) by (node))",
                    "format": "time_series",
                    "intervalFactor": 1,
                    "legendFormat": "used-hosts",
                    "refId": "D"
                }
            ],
            "title": "Pod count (total, avail, unvail) and pods hosts distribution",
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
                    "decimals": 0,
                    "min": 0
                },
                "overrides": [
                    {
                        "matcher": {
                            "id": "byValue",
                            "options": {
                                "reducer": "allIsZero",
                                "op": "gte",
                                "value": 0
                            }
                        },
                        "properties": [
                            {
                                "id": "custom.hideFrom",
                                "value": {
                                    "tooltip": true,
                                    "viz": false,
                                    "legend": true
                                }
                            }
                        ]
                    },
                    {
                        "matcher": {
                            "id": "byValue",
                            "options": {
                                "reducer": "allIsNull",
                                "op": "gte",
                                "value": 0
                            }
                        },
                        "properties": [
                            {
                                "id": "custom.hideFrom",
                                "value": {
                                    "tooltip": true,
                                    "viz": false,
                                    "legend": true
                                }
                            }
                        ]
                    }
                ]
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
                "h": 6,
                "w": 24,
                "x": 0,
                "y": 28
            },
            "id": 9,
            "links": [],
            "targets": [
                {
                    "expr": "sum(delta(kube_pod_container_status_restarts_total{namespace='$namespace',pod=~'autossl.*'}[5m])) by (pod)",
                    "format": "time_series",
                    "intervalFactor": 1,
                    "legendFormat": "{{`{{pod}}`}}",
                    "refId": "A"
                }
            ],
            "title": "Pods restarts (last 5 minutes)",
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
                    "unit": "short"
                },
                "overrides": [
                    {
                        "matcher": {
                            "id": "byValue",
                            "options": {
                                "reducer": "allIsZero",
                                "op": "gte",
                                "value": 0
                            }
                        },
                        "properties": [
                            {
                                "id": "custom.hideFrom",
                                "value": {
                                    "tooltip": true,
                                    "viz": false,
                                    "legend": true
                                }
                            }
                        ]
                    },
                    {
                        "matcher": {
                            "id": "byValue",
                            "options": {
                                "reducer": "allIsNull",
                                "op": "gte",
                                "value": 0
                            }
                        },
                        "properties": [
                            {
                                "id": "custom.hideFrom",
                                "value": {
                                    "tooltip": true,
                                    "viz": false,
                                    "legend": true
                                }
                            }
                        ]
                    }
                ]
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
                    "sort": "none"
                }
            },
            "pluginVersion": "12.3.0"
        },
        {
            "collapsed": false,
            "gridPos": {
                "h": 1,
                "w": 24,
                "x": 0,
                "y": 34
            },
            "id": 4,
            "panels": [],
            "repeat": null,
            "title": "CPU Usage",
            "type": "row"
        },
        {
            "datasource": {
                "type": "prometheus",
                "uid": "${datasource}"
            },
            "gridPos": {
                "h": 7,
                "w": 24,
                "x": 0,
                "y": 35
            },
            "id": 0,
            "links": [],
            "targets": [
                {
                    "expr": "sum(node_namespace_pod_container:container_cpu_usage_seconds_total:sum_irate{namespace=~'$namespace', pod=~'autossl.*'}) by (pod)",
                    "format": "time_series",
                    "intervalFactor": 2,
                    "legendFormat": "{{`{{pod}}`}}",
                    "legendLink": null,
                    "refId": "A",
                    "step": 10
                }
            ],
            "title": "CPU Usage",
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
                    "min": 0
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
            "collapsed": false,
            "gridPos": {
                "h": 1,
                "w": 24,
                "x": 0,
                "y": 42
            },
            "id": 5,
            "panels": [],
            "repeat": null,
            "title": "CPU Quota",
            "type": "row"
        },
        {
            "datasource": {
                "type": "prometheus",
                "uid": "${datasource}"
            },
            "gridPos": {
                "h": 7,
                "w": 24,
                "x": 0,
                "y": 43
            },
            "id": 1,
            "links": [],
            "targets": [
                {
                    "expr": "sum(node_namespace_pod_container:container_cpu_usage_seconds_total:sum_irate{namespace=~'$namespace', pod=~'autossl.*'}) by (pod)",
                    "format": "table",
                    "instant": true,
                    "intervalFactor": 2,
                    "legendFormat": "",
                    "refId": "A",
                    "step": 10
                },
                {
                    "expr": "sum(kube_pod_container_resource_requests{unit='core',namespace=~'$namespace', pod=~'autossl.*'}) by (pod)",
                    "format": "table",
                    "instant": true,
                    "intervalFactor": 2,
                    "legendFormat": "",
                    "refId": "B",
                    "step": 10
                },
                {
                    "expr": "sum(node_namespace_pod_container:container_cpu_usage_seconds_total:sum_irate{namespace=~'$namespace', pod=~'autossl.*'}) by (pod) / sum(kube_pod_container_resource_requests{unit='core',namespace=~'$namespace', pod=~'autossl.*'}) by (pod)",
                    "format": "table",
                    "instant": true,
                    "intervalFactor": 2,
                    "legendFormat": "",
                    "refId": "C",
                    "step": 10
                },
                {
                    "expr": "sum(kube_pod_container_resource_limits{unit='core',namespace=~'$namespace', pod=~'autossl.*'}) by (pod)",
                    "format": "table",
                    "instant": true,
                    "intervalFactor": 2,
                    "legendFormat": "",
                    "refId": "D",
                    "step": 10
                },
                {
                    "expr": "sum(node_namespace_pod_container:container_cpu_usage_seconds_total:sum_irate{namespace=~'$namespace', pod=~'autossl.*'}) by (pod) / sum(kube_pod_container_resource_limits{unit='core',namespace=~'$namespace', pod=~'autossl.*'}) by (pod)",
                    "format": "table",
                    "instant": true,
                    "intervalFactor": 2,
                    "legendFormat": "",
                    "refId": "E",
                    "step": 10
                }
            ],
            "title": "CPU Quota",
            "type": "table",
            "transformations": [
                {
                    "id": "merge",
                    "options": {
                        "reducers": []
                    }
                }
            ],
            "fieldConfig": {
                "defaults": {
                    "unit": "short",
                    "decimals": 2,
                    "displayName": "",
                    "custom": {
                        "align": null
                    }
                },
                "overrides": [
                    {
                        "matcher": {
                            "id": "byName",
                            "options": "Time"
                        },
                        "properties": [
                            {
                                "id": "displayName",
                                "value": "Time"
                            },
                            {
                                "id": "custom.hideFrom.viz",
                                "value": true
                            },
                            {
                                "id": "custom.align",
                                "value": null
                            }
                        ]
                    },
                    {
                        "matcher": {
                            "id": "byName",
                            "options": "Value #A"
                        },
                        "properties": [
                            {
                                "id": "displayName",
                                "value": "CPU Usage"
                            },
                            {
                                "id": "unit",
                                "value": "short"
                            },
                            {
                                "id": "decimals",
                                "value": 2
                            },
                            {
                                "id": "custom.align",
                                "value": null
                            }
                        ]
                    },
                    {
                        "matcher": {
                            "id": "byName",
                            "options": "Value #B"
                        },
                        "properties": [
                            {
                                "id": "displayName",
                                "value": "CPU Requests"
                            },
                            {
                                "id": "unit",
                                "value": "short"
                            },
                            {
                                "id": "decimals",
                                "value": 2
                            },
                            {
                                "id": "custom.align",
                                "value": null
                            }
                        ]
                    },
                    {
                        "matcher": {
                            "id": "byName",
                            "options": "Value #C"
                        },
                        "properties": [
                            {
                                "id": "displayName",
                                "value": "CPU Requests %"
                            },
                            {
                                "id": "unit",
                                "value": "percentunit"
                            },
                            {
                                "id": "decimals",
                                "value": 2
                            },
                            {
                                "id": "custom.align",
                                "value": null
                            }
                        ]
                    },
                    {
                        "matcher": {
                            "id": "byName",
                            "options": "Value #D"
                        },
                        "properties": [
                            {
                                "id": "displayName",
                                "value": "CPU Limits"
                            },
                            {
                                "id": "unit",
                                "value": "short"
                            },
                            {
                                "id": "decimals",
                                "value": 2
                            },
                            {
                                "id": "custom.align",
                                "value": null
                            }
                        ]
                    },
                    {
                        "matcher": {
                            "id": "byName",
                            "options": "Value #E"
                        },
                        "properties": [
                            {
                                "id": "displayName",
                                "value": "CPU Limits %"
                            },
                            {
                                "id": "unit",
                                "value": "percentunit"
                            },
                            {
                                "id": "decimals",
                                "value": 2
                            },
                            {
                                "id": "custom.align",
                                "value": null
                            }
                        ]
                    },
                    {
                        "matcher": {
                            "id": "byName",
                            "options": "pod"
                        },
                        "properties": [
                            {
                                "id": "displayName",
                                "value": "Pod"
                            },
                            {
                                "id": "unit",
                                "value": "short"
                            },
                            {
                                "id": "decimals",
                                "value": 2
                            },
                            {
                                "id": "links",
                                "value": [
                                    {
                                        "title": "Drill down",
                                        "url": "/d/6581e46e4e5c7ba40a07646395ef7b55/3scale-compute-resources-pod?var-namespace=$namespace&var-pod=$__cell",
                                        "targetBlank": false
                                    }
                                ]
                            },
                            {
                                "id": "custom.align",
                                "value": null
                            }
                        ]
                    }
                ]
            },
            "options": {},
            "pluginVersion": "12.3.0"
        },
        {
            "collapsed": false,
            "gridPos": {
                "h": 1,
                "w": 24,
                "x": 0,
                "y": 50
            },
            "id": 6,
            "panels": [],
            "repeat": null,
            "title": "Memory Usage",
            "type": "row"
        },
        {
            "datasource": {
                "type": "prometheus",
                "uid": "${datasource}"
            },
            "gridPos": {
                "h": 7,
                "w": 24,
                "x": 0,
                "y": 51
            },
            "id": 2,
            "links": [],
            "targets": [
                {
                    "expr": "sum(container_memory_working_set_bytes{namespace=~'$namespace', pod=~'autossl.*', container!=''}) by (pod)",
                    "format": "time_series",
                    "intervalFactor": 2,
                    "legendFormat": "{{`{{pod}}`}}",
                    "legendLink": null,
                    "refId": "A",
                    "step": 10
                }
            ],
            "title": "Memory Usage",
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
                    "unit": "bytes",
                    "min": 0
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
            "collapsed": false,
            "gridPos": {
                "h": 1,
                "w": 24,
                "x": 0,
                "y": 58
            },
            "id": 7,
            "panels": [],
            "repeat": null,
            "title": "Memory Quota",
            "type": "row"
        },
        {
            "datasource": {
                "type": "prometheus",
                "uid": "${datasource}"
            },
            "gridPos": {
                "h": 7,
                "w": 24,
                "x": 0,
                "y": 59
            },
            "id": 3,
            "links": [],
            "targets": [
                {
                    "expr": "sum(container_memory_working_set_bytes{namespace=~'$namespace', pod=~'autossl.*', container!=''}) by (pod)",
                    "format": "table",
                    "instant": true,
                    "intervalFactor": 2,
                    "legendFormat": "",
                    "refId": "A",
                    "step": 10
                },
                {
                    "expr": "sum(kube_pod_container_resource_requests{unit='byte',namespace=~'$namespace', pod=~'autossl.*'}) by (pod)",
                    "format": "table",
                    "instant": true,
                    "intervalFactor": 2,
                    "legendFormat": "",
                    "refId": "B",
                    "step": 10
                },
                {
                    "expr": "sum(container_memory_working_set_bytes{namespace=~'$namespace', pod=~'autossl.*', container!=''}) by (pod) / sum(kube_pod_container_resource_requests{unit='byte',namespace=~'$namespace', pod=~'autossl.*'}) by (pod)",
                    "format": "table",
                    "instant": true,
                    "intervalFactor": 2,
                    "legendFormat": "",
                    "refId": "C",
                    "step": 10
                },
                {
                    "expr": "sum(kube_pod_container_resource_limits{unit='byte',namespace=~'$namespace', pod=~'autossl.*'}) by (pod)",
                    "format": "table",
                    "instant": true,
                    "intervalFactor": 2,
                    "legendFormat": "",
                    "refId": "D",
                    "step": 10
                },
                {
                    "expr": "sum(container_memory_working_set_bytes{namespace=~'$namespace', pod=~'autossl.*', container!=''}) by (pod) / sum(kube_pod_container_resource_limits{unit='byte',namespace=~'$namespace', pod=~'autossl.*'}) by (pod)",
                    "format": "table",
                    "instant": true,
                    "intervalFactor": 2,
                    "legendFormat": "",
                    "refId": "E",
                    "step": 10
                }
            ],
            "title": "Memory Quota",
            "type": "table",
            "transformations": [
                {
                    "id": "merge",
                    "options": {
                        "reducers": []
                    }
                }
            ],
            "fieldConfig": {
                "defaults": {
                    "unit": "short",
                    "decimals": 2,
                    "displayName": "",
                    "custom": {
                        "align": null
                    }
                },
                "overrides": [
                    {
                        "matcher": {
                            "id": "byName",
                            "options": "Time"
                        },
                        "properties": [
                            {
                                "id": "displayName",
                                "value": "Time"
                            },
                            {
                                "id": "custom.hideFrom.viz",
                                "value": true
                            },
                            {
                                "id": "custom.align",
                                "value": null
                            }
                        ]
                    },
                    {
                        "matcher": {
                            "id": "byName",
                            "options": "Value #A"
                        },
                        "properties": [
                            {
                                "id": "displayName",
                                "value": "Memory Usage"
                            },
                            {
                                "id": "unit",
                                "value": "decbytes"
                            },
                            {
                                "id": "decimals",
                                "value": 2
                            },
                            {
                                "id": "custom.align",
                                "value": null
                            }
                        ]
                    },
                    {
                        "matcher": {
                            "id": "byName",
                            "options": "Value #B"
                        },
                        "properties": [
                            {
                                "id": "displayName",
                                "value": "Memory Requests"
                            },
                            {
                                "id": "unit",
                                "value": "decbytes"
                            },
                            {
                                "id": "decimals",
                                "value": 2
                            },
                            {
                                "id": "custom.align",
                                "value": null
                            }
                        ]
                    },
                    {
                        "matcher": {
                            "id": "byName",
                            "options": "Value #C"
                        },
                        "properties": [
                            {
                                "id": "displayName",
                                "value": "Memory Requests %"
                            },
                            {
                                "id": "unit",
                                "value": "percentunit"
                            },
                            {
                                "id": "decimals",
                                "value": 2
                            },
                            {
                                "id": "custom.align",
                                "value": null
                            }
                        ]
                    },
                    {
                        "matcher": {
                            "id": "byName",
                            "options": "Value #D"
                        },
                        "properties": [
                            {
                                "id": "displayName",
                                "value": "Memory Limits"
                            },
                            {
                                "id": "unit",
                                "value": "decbytes"
                            },
                            {
                                "id": "decimals",
                                "value": 2
                            },
                            {
                                "id": "custom.align",
                                "value": null
                            }
                        ]
                    },
                    {
                        "matcher": {
                            "id": "byName",
                            "options": "Value #E"
                        },
                        "properties": [
                            {
                                "id": "displayName",
                                "value": "Memory Limits %"
                            },
                            {
                                "id": "unit",
                                "value": "percentunit"
                            },
                            {
                                "id": "decimals",
                                "value": 2
                            },
                            {
                                "id": "custom.align",
                                "value": null
                            }
                        ]
                    },
                    {
                        "matcher": {
                            "id": "byName",
                            "options": "pod"
                        },
                        "properties": [
                            {
                                "id": "displayName",
                                "value": "Pod"
                            },
                            {
                                "id": "unit",
                                "value": "short"
                            },
                            {
                                "id": "decimals",
                                "value": 2
                            },
                            {
                                "id": "links",
                                "value": [
                                    {
                                        "title": "Drill down",
                                        "url": "/d/6581e46e4e5c7ba40a07646395ef7b55/3scale-compute-resources-pod?var-namespace=$namespace&var-pod=$__cell",
                                        "targetBlank": false
                                    }
                                ]
                            },
                            {
                                "id": "custom.align",
                                "value": null
                            }
                        ]
                    }
                ]
            },
            "options": {},
            "pluginVersion": "12.3.0"
        },
        {
            "collapsed": false,
            "gridPos": {
                "h": 1,
                "w": 24,
                "x": 0,
                "y": 66
            },
            "id": 15,
            "panels": [],
            "title": "Network Usage",
            "type": "row"
        },
        {
            "datasource": {
                "type": "prometheus",
                "uid": "${datasource}"
            },
            "gridPos": {
                "h": 6,
                "w": 24,
                "x": 0,
                "y": 67
            },
            "id": 17,
            "links": [],
            "targets": [
                {
                    "expr": "sum(irate(container_network_receive_bytes_total{namespace=~'$namespace', pod=~'autossl.*'}[5m])) by (pod)",
                    "format": "time_series",
                    "intervalFactor": 2,
                    "legendFormat": "{{`{{pod}}`}}",
                    "refId": "A"
                }
            ],
            "title": "Receive Bandwidth",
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
                    "unit": "Bps",
                    "min": 0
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
                "h": 6,
                "w": 24,
                "x": 0,
                "y": 73
            },
            "id": 18,
            "links": [],
            "targets": [
                {
                    "expr": "sum(irate(container_network_transmit_bytes_total{namespace=~'$namespace', pod=~'autossl.*'}[5m])) by (pod)",
                    "format": "time_series",
                    "intervalFactor": 2,
                    "legendFormat": "{{`{{pod}}`}}",
                    "refId": "A"
                }
            ],
            "title": "Transmit Bandwidth",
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
                    "unit": "Bps",
                    "min": 0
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
        }
    ],
    "refresh": "30s",
    "schemaVersion": 42,
    "tags": [
        "3scale",
        "autossl",
        "system"
    ],
    "templating": {
        "list": [
            {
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
            }
        ]
    },
    "time": {
        "from": "now-1h",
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
    "title": "3scale System AutoSSL"
}