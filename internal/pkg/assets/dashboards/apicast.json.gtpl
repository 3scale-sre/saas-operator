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
            "title": "Application",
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
            "id": 39,
            "links": [],
            "targets": [
                {
                    "expr": "sum(rate(nginx_http_connections{namespace='$namespace', pod=~'apicast-$env.*'}[1m])) by (state)",
                    "format": "time_series",
                    "intervalFactor": 1,
                    "legendFormat": "{{`{{state}}`}}",
                    "refId": "A"
                }
            ],
            "title": "HTTP connections (global)",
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
            "datasource": {
                "type": "prometheus",
                "uid": "${datasource}"
            },
            "gridPos": {
                "h": 10,
                "w": 12,
                "x": 12,
                "y": 1
            },
            "id": 40,
            "links": [],
            "targets": [
                {
                    "expr": "sum(rate(nginx_http_connections{namespace='$namespace', pod=~'$pod'}[1m])) by (pod,state)",
                    "format": "time_series",
                    "intervalFactor": 1,
                    "legendFormat": "{{`{{pod}}`}}: {{`{{state}}`}}",
                    "refId": "A"
                }
            ],
            "title": "HTTP connections (${pod})",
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
            "id": 48,
            "links": [],
            "targets": [
                {
                    "expr": "sum(rate(apicast_status{namespace=\"$namespace\", pod=~'apicast-$env.*', status=~'5.*'}[1m]))",
                    "format": "time_series",
                    "intervalFactor": 1,
                    "legendFormat": "5XX",
                    "refId": "A"
                },
                {
                    "expr": "sum(rate(apicast_status{namespace=\"$namespace\", pod=~'apicast-$env.*', status=~'4.*'}[1m]))",
                    "format": "time_series",
                    "intervalFactor": 1,
                    "legendFormat": "4XX",
                    "refId": "B"
                },
                {
                    "expr": "sum(rate(apicast_status{namespace=\"$namespace\", pod=~'apicast-$env.*', status=~'3.*'}[1m]))",
                    "format": "time_series",
                    "intervalFactor": 1,
                    "legendFormat": "3XX",
                    "refId": "C"
                },
                {
                    "expr": "sum(rate(apicast_status{namespace=\"$namespace\", pod=~'apicast-$env.*', status=~'2.*'}[1m]))",
                    "format": "time_series",
                    "intervalFactor": 1,
                    "legendFormat": "2XX",
                    "refId": "D"
                }
            ],
            "title": "HTTP status codes (global)",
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
            "id": 62,
            "links": [],
            "targets": [
                {
                    "expr": "rate(apicast_status{namespace=\"$namespace\", pod=~'$pod', status=~'5.*'}[1m])",
                    "format": "time_series",
                    "intervalFactor": 1,
                    "legendFormat": "{{`{{pod}}`}}: 5XX",
                    "refId": "A"
                },
                {
                    "expr": "rate(apicast_status{namespace=\"$namespace\", pod=~'$pod', status=~'4.*'}[1m])",
                    "format": "time_series",
                    "intervalFactor": 1,
                    "legendFormat": "{{`{{pod}}`}}: 4XX",
                    "refId": "B"
                },
                {
                    "expr": "rate(apicast_status{namespace=\"$namespace\", pod=~'$pod', status=~'3.*'}[1m])",
                    "format": "time_series",
                    "intervalFactor": 1,
                    "legendFormat": "{{`{{pod}}`}}: 3XX",
                    "refId": "C"
                },
                {
                    "expr": "rate(apicast_status{namespace=\"$namespace\", pod=~'$pod', status=~'2.*'}[1m])",
                    "format": "time_series",
                    "intervalFactor": 1,
                    "legendFormat": "{{`{{pod}}`}}: 2XX",
                    "refId": "D"
                }
            ],
            "title": "HTTP status codes (${pod})",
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
            "datasource": {
                "type": "prometheus",
                "uid": "${datasource}"
            },
            "gridPos": {
                "h": 9,
                "w": 24,
                "x": 0,
                "y": 21
            },
            "id": 46,
            "links": [],
            "targets": [
                {
                    "expr": "sum(rate(upstream_status{namespace=\"$namespace\", pod=~'apicast-$env.*', status=~\"5.*\"}[1m]))",
                    "format": "time_series",
                    "intervalFactor": 1,
                    "legendFormat": "5XX",
                    "refId": "A"
                },
                {
                    "expr": "sum(rate(upstream_status{namespace=\"$namespace\", pod=~'apicast-$env.*', status=~\"4.*\"}[1m]))",
                    "format": "time_series",
                    "intervalFactor": 1,
                    "legendFormat": "4XX",
                    "refId": "B"
                },
                {
                    "expr": "sum(rate(upstream_status{namespace=\"$namespace\", pod=~'apicast-$env.*', status=~\"3.*\"}[1m]))",
                    "format": "time_series",
                    "intervalFactor": 1,
                    "legendFormat": "3XX",
                    "refId": "C"
                },
                {
                    "expr": "sum(rate(upstream_status{namespace=\"$namespace\", pod=~'apicast-$env.*', status=~\"2.*\"}[1m]))",
                    "format": "time_series",
                    "intervalFactor": 1,
                    "legendFormat": "2XX",
                    "refId": "D"
                }
            ],
            "title": "Upstream status codes",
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
            "datasource": {
                "type": "prometheus",
                "uid": "${datasource}"
            },
            "gridPos": {
                "h": 8,
                "w": 12,
                "x": 0,
                "y": 30
            },
            "id": 50,
            "links": [],
            "targets": [
                {
                    "expr": "delta(nginx_error_log{namespace='$namespace',pod=~'$pod', level=~'error|crit|alert|emerg'}[1m])",
                    "format": "time_series",
                    "interval": "1m",
                    "intervalFactor": 1,
                    "legendFormat": "{{`{{pod}}`}}: {{`{{level}}`}}",
                    "refId": "A"
                }
            ],
            "title": "errors / min (${pod})",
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
            "datasource": {
                "type": "prometheus",
                "uid": "${datasource}"
            },
            "gridPos": {
                "h": 2,
                "w": 12,
                "x": 12,
                "y": 30
            },
            "hideTimeOverride": true,
            "id": 42,
            "links": [],
            "maxDataPoints": 100,
            "targets": [
                {
                    "expr": "sum(delta(nginx_error_log{namespace='$namespace',pod=~'apicast-$env.*', level=~'error|crit|alert|emerg'}[1h]))",
                    "format": "time_series",
                    "intervalFactor": 1,
                    "refId": "A"
                }
            ],
            "timeFrom": "30s",
            "timeShift": "30s",
            "title": "Total APIcast errors (last hour)",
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
                                "value": 10,
                                "color": "#F2495C"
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
                        "lastNotNull"
                    ]
                },
                "orientation": "horizontal",
                "graphMode": "none",
                "colorMode": "value"
            },
            "pluginVersion": "12.3.0"
        },
        {
            "datasource": {
                "type": "prometheus",
                "uid": "${datasource}"
            },
            "gridPos": {
                "h": 2,
                "w": 12,
                "x": 12,
                "y": 32
            },
            "hideTimeOverride": true,
            "id": 52,
            "links": [],
            "maxDataPoints": 100,
            "targets": [
                {
                    "expr": "sum(delta(nginx_error_log{namespace='$namespace',pod=~'apicast-$env.*', level=~'error|crit|alert|emerg'}[6h]))",
                    "format": "time_series",
                    "intervalFactor": 1,
                    "refId": "A"
                }
            ],
            "timeFrom": "30s",
            "timeShift": "30s",
            "title": "Total APIcast errors (last 6h)",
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
                                "value": 60,
                                "color": "#F2495C"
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
                        "lastNotNull"
                    ]
                },
                "orientation": "horizontal",
                "graphMode": "none",
                "colorMode": "value"
            },
            "pluginVersion": "12.3.0"
        },
        {
            "datasource": {
                "type": "prometheus",
                "uid": "${datasource}"
            },
            "gridPos": {
                "h": 2,
                "w": 12,
                "x": 12,
                "y": 34
            },
            "hideTimeOverride": true,
            "id": 56,
            "links": [],
            "maxDataPoints": 100,
            "targets": [
                {
                    "expr": "sum(delta(nginx_error_log{namespace='$namespace',pod=~'apicast-$env.*', level=~'error|crit|alert|emerg'}[12h]))",
                    "format": "time_series",
                    "intervalFactor": 1,
                    "refId": "A"
                }
            ],
            "timeFrom": "30s",
            "timeShift": "30s",
            "title": "Total APIcast errors (last 12h)",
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
                                "value": 120,
                                "color": "#F2495C"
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
                        "lastNotNull"
                    ]
                },
                "orientation": "horizontal",
                "graphMode": "none",
                "colorMode": "value"
            },
            "pluginVersion": "12.3.0"
        },
        {
            "datasource": {
                "type": "prometheus",
                "uid": "${datasource}"
            },
            "gridPos": {
                "h": 2,
                "w": 12,
                "x": 12,
                "y": 36
            },
            "hideTimeOverride": true,
            "id": 54,
            "links": [],
            "maxDataPoints": 100,
            "targets": [
                {
                    "expr": "sum(delta(nginx_error_log{namespace='$namespace',pod=~'apicast-$env.*', level=~'error|crit|alert|emerg'}[24h]))",
                    "format": "time_series",
                    "intervalFactor": 1,
                    "refId": "A"
                }
            ],
            "timeFrom": "30s",
            "timeShift": "30s",
            "title": "Total APIcast errors (last 24h)",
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
                                "value": 240,
                                "color": "#F2495C"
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
                        "lastNotNull"
                    ]
                },
                "orientation": "horizontal",
                "graphMode": "none",
                "colorMode": "value"
            },
            "pluginVersion": "12.3.0"
        },
        {
            "datasource": {
                "type": "prometheus",
                "uid": "${datasource}"
            },
            "gridPos": {
                "h": 9,
                "w": 24,
                "x": 0,
                "y": 38
            },
            "id": 59,
            "links": [],
            "targets": [
                {
                    "expr": "sum(rate(threescale_backend_calls{namespace='$namespace', pod=~'apicast-$env.*'}[1m])) by (endpoint, status)",
                    "format": "time_series",
                    "intervalFactor": 1,
                    "legendFormat": "{{`{{endpoint}}`}}: {{`{{status}}`}}",
                    "refId": "A"
                }
            ],
            "title": "3scale Backend calls",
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
            "cacheTimeout": null,
            "gridPos": {
                "h": 8,
                "w": 8,
                "x": 0,
                "y": 47
            },
            "id": 44,
            "links": [],
            "maxPerRow": 3,
            "options": {
                "displayMode": "lcd",
                "orientation": "horizontal",
                "reduceOptions": {
                    "values": false,
                    "calcs": [
                        "mean"
                    ]
                }
            },
            "pluginVersion": "12.3.0",
            "repeat": "pod",
            "repeatDirection": "h",
            "targets": [
                {
                    "expr": "100 - (openresty_shdict_free_space{namespace='$namespace',pod='$pod'} / openresty_shdict_capacity{namespace='$namespace',pod='$pod'} * 100)",
                    "format": "time_series",
                    "interval": "",
                    "intervalFactor": 1,
                    "legendFormat": "{{`{{dict}}`}}",
                    "refId": "A"
                }
            ],
            "timeFrom": null,
            "timeShift": null,
            "title": "Used shared dictionaries space ($pod)",
            "type": "bargauge",
            "fieldConfig": {
                "defaults": {
                    "max": 100,
                    "min": 0,
                    "unit": "percent",
                    "mappings": [],
                    "thresholds": {
                        "mode": "absolute",
                        "steps": [
                            {
                                "color": "green",
                                "index": 0,
                                "value": null
                            },
                            {
                                "color": "#EAB839",
                                "index": 1,
                                "value": 80
                            },
                            {
                                "color": "red",
                                "index": 2,
                                "value": 90
                            }
                        ]
                    },
                    "color": {
                        "mode": "thresholds"
                    }
                },
                "overrides": []
            }
        },
        {
            "collapsed": false,
            "gridPos": {
                "h": 1,
                "w": 24,
                "x": 0,
                "y": 55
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
                "y": 56
            },
            "hideTimeOverride": true,
            "id": 30,
            "links": [],
            "maxDataPoints": 100,
            "targets": [
                {
                    "expr": "sum(kube_deployment_status_replicas_available{namespace='$namespace',deployment=~'apicast-$env.*'})",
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
                "y": 56
            },
            "hideTimeOverride": true,
            "id": 32,
            "links": [],
            "maxDataPoints": 100,
            "targets": [
                {
                    "expr": "sum(kube_deployment_status_replicas_unavailable{namespace='$namespace',deployment=~'apicast-$env.*'})",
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
                                "color": "#F2495C"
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
                "y": 56
            },
            "hideTimeOverride": true,
            "id": 37,
            "links": [],
            "maxDataPoints": 100,
            "targets": [
                {
                    "expr": "count(count(container_memory_working_set_bytes{namespace='$namespace',pod=~'apicast-$env.*'}) by (node))",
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
                "y": 56
            },
            "hideTimeOverride": true,
            "id": 36,
            "links": [],
            "maxDataPoints": 100,
            "targets": [
                {
                    "expr": "max(sum(delta(kube_pod_container_status_restarts_total{namespace='$namespace',pod=~'apicast-$env.*'}[5m])) by (pod))",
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
                "y": 59
            },
            "id": 11,
            "links": [],
            "targets": [
                {
                    "expr": "kube_deployment_status_replicas{namespace='$namespace',deployment=~'apicast-$env.*'}",
                    "format": "time_series",
                    "intervalFactor": 2,
                    "legendFormat": "{{`{{deployment}}`}}-total-pods",
                    "legendLink": null,
                    "refId": "A",
                    "step": 10
                },
                {
                    "expr": "kube_deployment_status_replicas_available{namespace='$namespace',deployment=~'apicast-$env.*'}",
                    "format": "time_series",
                    "intervalFactor": 1,
                    "legendFormat": "{{`{{deployment}}`}}-avail-pods",
                    "refId": "B"
                },
                {
                    "expr": "kube_deployment_status_replicas_unavailable{namespace='$namespace',deployment=~'apicast-$env.*'}",
                    "format": "time_series",
                    "interval": "",
                    "intervalFactor": 1,
                    "legendFormat": "{{`{{deployment}}`}}-unavail-pods",
                    "refId": "C"
                },
                {
                    "expr": "count(count(container_memory_working_set_bytes{namespace='$namespace',pod=~'apicast-$env.*'}) by (node))",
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
                "y": 66
            },
            "id": 9,
            "links": [],
            "targets": [
                {
                    "expr": "sum(delta(kube_pod_container_status_restarts_total{namespace='$namespace',pod=~'apicast-$env.*'}[5m])) by (pod)",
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
                "y": 72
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
                "y": 73
            },
            "id": 0,
            "links": [],
            "targets": [
                {
                    "expr": "sum(node_namespace_pod_container:container_cpu_usage_seconds_total:sum_irate{namespace=~'$namespace', pod=~'apicast-$env.*'}) by (pod)",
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
                "y": 80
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
                "y": 81
            },
            "id": 1,
            "links": [],
            "targets": [
                {
                    "expr": "sum(node_namespace_pod_container:container_cpu_usage_seconds_total:sum_irate{namespace=~'$namespace', pod=~'apicast-$env.*'}) by (pod)",
                    "format": "table",
                    "instant": true,
                    "intervalFactor": 2,
                    "legendFormat": "",
                    "refId": "A",
                    "step": 10
                },
                {
                    "expr": "sum(kube_pod_container_resource_requests{unit='core',namespace=~'$namespace', pod=~'apicast-$env.*'}) by (pod)",
                    "format": "table",
                    "instant": true,
                    "intervalFactor": 2,
                    "legendFormat": "",
                    "refId": "B",
                    "step": 10
                },
                {
                    "expr": "sum(node_namespace_pod_container:container_cpu_usage_seconds_total:sum_irate{namespace=~'$namespace', pod=~'apicast-$env.*'}) by (pod) / sum(kube_pod_container_resource_requests{unit='core',namespace=~'$namespace', pod=~'apicast-.*'}) by (pod)",
                    "format": "table",
                    "instant": true,
                    "intervalFactor": 2,
                    "legendFormat": "",
                    "refId": "C",
                    "step": 10
                },
                {
                    "expr": "sum(kube_pod_container_resource_limits{unit='core',namespace=~'$namespace', pod=~'apicast-$env.*'}) by (pod)",
                    "format": "table",
                    "instant": true,
                    "intervalFactor": 2,
                    "legendFormat": "",
                    "refId": "D",
                    "step": 10
                },
                {
                    "expr": "sum(node_namespace_pod_container:container_cpu_usage_seconds_total:sum_irate{namespace=~'$namespace', pod=~'apicast-$env.*'}) by (pod) / sum(kube_pod_container_resource_limits{unit='core',namespace=~'$namespace', pod=~'apicast-.*'}) by (pod)",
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
                                        "url": "/d/6581e46e4e5c7ba40a07646395ef7b55/3scale-kubernetes-compute-resources-pod?var-namespace=$namespace&var-pod=$__cell",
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
                "y": 88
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
                "y": 89
            },
            "id": 2,
            "links": [],
            "targets": [
                {
                    "expr": "sum(container_memory_working_set_bytes{namespace=~'$namespace', pod=~'apicast-$env.*', container!=''}) by (pod)",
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
                "y": 96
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
                "y": 97
            },
            "id": 3,
            "links": [],
            "targets": [
                {
                    "expr": "sum(container_memory_working_set_bytes{namespace=~'$namespace', pod=~'apicast-$env.*', container!=''}) by (pod)",
                    "format": "table",
                    "instant": true,
                    "intervalFactor": 2,
                    "legendFormat": "",
                    "refId": "A",
                    "step": 10
                },
                {
                    "expr": "sum(kube_pod_container_resource_requests{unit='byte',namespace=~'$namespace', pod=~'apicast-$env.*'}) by (pod)",
                    "format": "table",
                    "instant": true,
                    "intervalFactor": 2,
                    "legendFormat": "",
                    "refId": "B",
                    "step": 10
                },
                {
                    "expr": "sum(container_memory_working_set_bytes{namespace=~'$namespace', pod=~'apicast-$env.*', container!=''}) by (pod) / sum(kube_pod_container_resource_requests{unit='byte',namespace=~'$namespace', pod=~'apicast-.*'}) by (pod)",
                    "format": "table",
                    "instant": true,
                    "intervalFactor": 2,
                    "legendFormat": "",
                    "refId": "C",
                    "step": 10
                },
                {
                    "expr": "sum(kube_pod_container_resource_limits{unit='byte',namespace=~'$namespace', pod=~'apicast-$env.*'}) by (pod)",
                    "format": "table",
                    "instant": true,
                    "intervalFactor": 2,
                    "legendFormat": "",
                    "refId": "D",
                    "step": 10
                },
                {
                    "expr": "sum(container_memory_working_set_bytes{namespace=~'$namespace', pod=~'apicast-$env.*', container!=''}) by (pod) / sum(kube_pod_container_resource_limits{unit='byte',namespace=~'$namespace', pod=~'apicast-.*'}) by (pod)",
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
                                        "url": "/d/6581e46e4e5c7ba40a07646395ef7b55/3scale-kubernetes-compute-resources-pod?var-namespace=$namespace&var-pod=$__cell",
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
                "y": 104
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
                "y": 105
            },
            "id": 17,
            "links": [],
            "targets": [
                {
                    "expr": "sum(irate(container_network_receive_bytes_total{namespace=~'$namespace', pod=~'apicast-$env.*'}[5m])) by (pod)",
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
                "y": 111
            },
            "id": 18,
            "links": [],
            "targets": [
                {
                    "expr": "sum(irate(container_network_transmit_bytes_total{namespace=~'$namespace', pod=~'apicast-$env.*'}[5m])) by (pod)",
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
        "apicast"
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
            },
            {
                "allValue": null,
                "current": {
                    "selected": true,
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
                "current": {
                    "text": "All",
                    "value": [
                        "$__all"
                    ]
                },
                "datasource": {
                    "type": "prometheus",
                    "uid": "${datasource}"
                },
                "definition": "label_values(nginx_http_connections{pod=~'apicast-$env.*'}, pod)",
                "hide": 0,
                "includeAll": true,
                "label": null,
                "multi": true,
                "name": "pod",
                "options": [],
                "query": "label_values(nginx_http_connections{pod=~'apicast-$env.*'}, pod)",
                "refresh": 2,
                "regex": "",
                "skipUrlSync": false,
                "sort": 0,
                "type": "query"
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
    "title": "3scale APIcast"
}