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
      "datasource": null,
      "gridPos": {
        "h": 1,
        "w": 24,
        "x": 0,
        "y": 0
      },
      "id": 20,
      "panels": [],
      "repeat": "deployment",
      "scopedVars": {
        "deployment": {}
      },
      "title": "Twemproxy $deployment",
      "type": "row"
    },
    {
      "datasource": {
        "type": "prometheus",
        "uid": "${datasource}"
      },
      "fieldConfig": {
        "defaults": {
          "color": {
            "mode": "thresholds"
          },
          "mappings": [],
          "thresholds": {
            "mode": "absolute",
            "steps": [
              {
                "color": "green",
                "value": null
              },
              {
                "color": "red",
                "value": 80
              }
            ]
          }
        },
        "overrides": []
      },
      "gridPos": {
        "h": 8,
        "w": 12,
        "x": 0,
        "y": 1
      },
      "id": 47,
      "links": [],
      "options": {
        "colorMode": "value",
        "graphMode": "area",
        "justifyMode": "center",
        "orientation": "auto",
        "reduceOptions": {
          "calcs": [
            "lastNotNull"
          ],
          "fields": "",
          "values": false
        },
        "text": {},
        "textMode": "value"
      },
      "pluginVersion": "12.3.0",
      "scopedVars": {
        "deployment": {}
      },
      "targets": [
        {
          "exemplar": true,
          "expr": "count(twemproxy_exporter_up{namespace=\"3scale-saas\",pod=~\"${deployment}-[a-z0-9]+-[a-z0-9]+\"} == 1) or on() vector(0)",
          "format": "time_series",
          "interval": "1m",
          "intervalFactor": 2,
          "legendFormat": "",
          "refId": "A"
        }
      ],
      "timeFrom": null,
      "timeShift": null,
      "title": "UP",
      "type": "stat"
    },
    {
      "datasource": {
        "type": "prometheus",
        "uid": "${datasource}"
      },
      "fieldConfig": {
        "defaults": {
          "color": {
            "mode": "thresholds"
          },
          "mappings": [],
          "thresholds": {
            "mode": "absolute",
            "steps": [
              {
                "color": "green",
                "value": null
              },
              {
                "color": "red",
                "value": 80
              }
            ]
          }
        },
        "overrides": []
      },
      "gridPos": {
        "h": 8,
        "w": 12,
        "x": 12,
        "y": 1
      },
      "id": 66,
      "links": [],
      "options": {
        "colorMode": "value",
        "graphMode": "area",
        "justifyMode": "center",
        "orientation": "auto",
        "reduceOptions": {
          "calcs": [
            "lastNotNull"
          ],
          "fields": "",
          "values": false
        },
        "text": {},
        "textMode": "value"
      },
      "pluginVersion": "12.3.0",
      "scopedVars": {
        "deployment": {}
      },
      "targets": [
        {
          "exemplar": true,
          "expr": "count(twemproxy_exporter_up{namespace=\"3scale-saas\",pod=~\"${deployment}-[a-z0-9]+-[a-z0-9]+\"} == 0) or on() vector(0)",
          "format": "time_series",
          "interval": "1m",
          "intervalFactor": 2,
          "legendFormat": "",
          "refId": "A"
        },
        {
          "exemplar": true,
          "expr": "",
          "hide": false,
          "interval": "",
          "legendFormat": "",
          "refId": "B"
        }
      ],
      "timeFrom": null,
      "timeShift": null,
      "title": "DOWN",
      "type": "stat"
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
      "id": 39,
      "links": [],
      "scopedVars": {
        "deployment": {}
      },
      "targets": [
        {
          "exemplar": true,
          "expr": "sum(rate(twemproxy_exporter_server_requests_total{namespace=\"$namespace\",pod=~\"${deployment}-[a-z0-9]+-[a-z0-9]+\",pool=\"${pool}\"}[1m])) by (server)",
          "format": "time_series",
          "interval": "",
          "intervalFactor": 2,
          "legendFormat": "{{`{{server}}`}}",
          "refId": "A"
        },
        {
          "exemplar": true,
          "expr": "sum(rate(twemproxy_exporter_server_requests_total{namespace=\"$namespace\",pod=~\"${deployment}-[a-z0-9]+-[a-z0-9]+\",pool=\"${pool}\"}[1m]))",
          "hide": false,
          "interval": "",
          "intervalFactor": 2,
          "legendFormat": "total",
          "refId": "B"
        },
        {
          "hide": false,
          "refId": "C"
        }
      ],
      "title": "Server Requests Total  requests/second (by shard)",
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
          "unit": "reqps",
          "decimals": 0,
          "min": 0
        },
        "overrides": [
          {
            "matcher": {
              "id": "byName",
              "options": "total"
            },
            "properties": [
              {
                "id": "custom.fillOpacity",
                "value": 40
              },
              {
                "id": "custom.lineWidth",
                "value": 0
              },
              {
                "id": "custom.axisPlacement",
                "value": "right"
              }
            ]
          }
        ]
      },
      "options": {
        "alertThreshold": true,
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
        "x": 12,
        "y": 9
      },
      "id": 65,
      "links": [],
      "scopedVars": {
        "deployment": {}
      },
      "targets": [
        {
          "exemplar": true,
          "expr": "sum(rate(twemproxy_exporter_server_requests_total{namespace=\"$namespace\",pod=~\"${deployment}-[a-z0-9]+-[a-z0-9]+\",pool=\"${pool}\"}[1m])) by (pod)",
          "format": "time_series",
          "interval": "",
          "intervalFactor": 2,
          "legendFormat": "{{`{{pod}}`}}",
          "refId": "A"
        },
        {
          "exemplar": true,
          "expr": "sum(rate(twemproxy_exporter_server_requests_total{namespace=\"$namespace\",pod=~\"${deployment}-[a-z0-9]+-[a-z0-9]+\",pool=\"${pool}\"}[1m]))",
          "hide": false,
          "interval": "",
          "intervalFactor": 2,
          "legendFormat": "total",
          "refId": "B"
        }
      ],
      "title": "Server Requests Total  requests/second (by pod)",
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
          "unit": "reqps",
          "decimals": 0,
          "min": 0
        },
        "overrides": [
          {
            "matcher": {
              "id": "byName",
              "options": "total"
            },
            "properties": [
              {
                "id": "custom.fillOpacity",
                "value": 40
              },
              {
                "id": "custom.lineWidth",
                "value": 0
              },
              {
                "id": "custom.axisPlacement",
                "value": "right"
              }
            ]
          }
        ]
      },
      "options": {
        "alertThreshold": true,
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
        "y": 17
      },
      "id": 91,
      "links": [],
      "targets": [
        {
          "exemplar": true,
          "expr": "sum(rate(twemproxy_exporter_server_responses_total{namespace=\"$namespace\",pod=~\"${deployment}-[a-z0-9]+-[a-z0-9]+\",pool=\"${pool}\"}[1m])) by (server)",
          "format": "time_series",
          "interval": "",
          "intervalFactor": 2,
          "legendFormat": "{{`{{server}}`}}",
          "refId": "A"
        },
        {
          "exemplar": true,
          "expr": "sum(rate(twemproxy_exporter_server_responses_total{namespace=\"$namespace\",pod=~\"${deployment}-[a-z0-9]+-[a-z0-9]+\",pool=\"${pool}\"}[1m]))",
          "hide": false,
          "interval": "",
          "intervalFactor": 2,
          "legendFormat": "total",
          "refId": "B"
        },
        {
          "hide": false,
          "refId": "C"
        }
      ],
      "title": "Server Responses Total  requests/second (by shard)",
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
          "unit": "reqps",
          "decimals": 0,
          "min": 0
        },
        "overrides": [
          {
            "matcher": {
              "id": "byName",
              "options": "total"
            },
            "properties": [
              {
                "id": "custom.fillOpacity",
                "value": 40
              },
              {
                "id": "custom.lineWidth",
                "value": 0
              },
              {
                "id": "custom.axisPlacement",
                "value": "right"
              }
            ]
          }
        ]
      },
      "options": {
        "alertThreshold": true,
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
        "x": 12,
        "y": 17
      },
      "id": 92,
      "links": [],
      "targets": [
        {
          "exemplar": true,
          "expr": "sum(rate(twemproxy_exporter_server_responses_total{namespace=\"$namespace\",pod=~\"${deployment}-[a-z0-9]+-[a-z0-9]+\",pool=\"${pool}\"}[1m])) by (pod)",
          "format": "time_series",
          "interval": "",
          "intervalFactor": 2,
          "legendFormat": "{{`{{pod}}`}}",
          "refId": "A"
        },
        {
          "exemplar": true,
          "expr": "sum(rate(twemproxy_exporter_server_responses_total{namespace=\"$namespace\",pod=~\"${deployment}-[a-z0-9]+-[a-z0-9]+\",pool=\"${pool}\"}[1m]))",
          "hide": false,
          "interval": "",
          "intervalFactor": 2,
          "legendFormat": "total",
          "refId": "B"
        },
        {
          "hide": false,
          "refId": "C"
        }
      ],
      "title": "Server Responses Total  requests/second (by pod)",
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
          "unit": "reqps",
          "decimals": 0,
          "min": 0
        },
        "overrides": [
          {
            "matcher": {
              "id": "byName",
              "options": "total"
            },
            "properties": [
              {
                "id": "custom.fillOpacity",
                "value": 40
              },
              {
                "id": "custom.lineWidth",
                "value": 0
              },
              {
                "id": "custom.axisPlacement",
                "value": "right"
              }
            ]
          }
        ]
      },
      "options": {
        "alertThreshold": true,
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
        "y": 25
      },
      "id": 93,
      "links": [],
      "targets": [
        {
          "exemplar": true,
          "expr": "sum(rate(twemproxy_exporter_server_requests_bytes_total{namespace=\"$namespace\",pod=~\"${deployment}-[a-z0-9]+-[a-z0-9]+\",pool=\"${pool}\"}[1m])) by (server)",
          "format": "time_series",
          "interval": "",
          "intervalFactor": 2,
          "legendFormat": "{{`{{server}}`}}",
          "refId": "A"
        },
        {
          "exemplar": true,
          "expr": "sum(rate(twemproxy_exporter_server_requests_bytes_total{namespace=\"$namespace\",pod=~\"${deployment}-[a-z0-9]+-[a-z0-9]+\",pool=\"${pool}\"}[1m]))",
          "hide": false,
          "interval": "",
          "intervalFactor": 2,
          "legendFormat": "total",
          "refId": "B"
        },
        {
          "hide": false,
          "refId": "C"
        }
      ],
      "title": "Server Requests Total bytes (by shard)",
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
          "unit": "decbytes",
          "decimals": 0,
          "min": 0
        },
        "overrides": [
          {
            "matcher": {
              "id": "byName",
              "options": "total"
            },
            "properties": [
              {
                "id": "custom.fillOpacity",
                "value": 40
              },
              {
                "id": "custom.lineWidth",
                "value": 0
              },
              {
                "id": "custom.axisPlacement",
                "value": "right"
              }
            ]
          }
        ]
      },
      "options": {
        "alertThreshold": true,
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
        "x": 12,
        "y": 25
      },
      "id": 94,
      "links": [],
      "targets": [
        {
          "exemplar": true,
          "expr": "sum(rate(twemproxy_exporter_server_requests_bytes_total{namespace=\"$namespace\",pod=~\"${deployment}-[a-z0-9]+-[a-z0-9]+\",pool=\"${pool}\"}[1m])) by (pod)",
          "format": "time_series",
          "interval": "",
          "intervalFactor": 2,
          "legendFormat": "{{`{{pod}}`}}",
          "refId": "A"
        },
        {
          "exemplar": true,
          "expr": "sum(rate(twemproxy_exporter_server_requests_bytes_total{namespace=\"$namespace\",pod=~\"${deployment}-[a-z0-9]+-[a-z0-9]+\",pool=\"${pool}\"}[1m]))",
          "hide": false,
          "interval": "",
          "intervalFactor": 2,
          "legendFormat": "total",
          "refId": "B"
        },
        {
          "hide": false,
          "refId": "C"
        }
      ],
      "title": "Server Requests Total bytes (by pod)",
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
          "unit": "decbytes",
          "decimals": 0,
          "min": 0
        },
        "overrides": [
          {
            "matcher": {
              "id": "byName",
              "options": "total"
            },
            "properties": [
              {
                "id": "custom.fillOpacity",
                "value": 40
              },
              {
                "id": "custom.lineWidth",
                "value": 0
              },
              {
                "id": "custom.axisPlacement",
                "value": "right"
              }
            ]
          }
        ]
      },
      "options": {
        "alertThreshold": true,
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
        "y": 33
      },
      "id": 95,
      "links": [],
      "targets": [
        {
          "exemplar": true,
          "expr": "sum(rate(twemproxy_exporter_server_responses_bytes_total{namespace=\"$namespace\",pod=~\"${deployment}-[a-z0-9]+-[a-z0-9]+\",pool=\"${pool}\"}[1m])) by (server)",
          "format": "time_series",
          "interval": "",
          "intervalFactor": 2,
          "legendFormat": "{{`{{server}}`}}",
          "refId": "A"
        },
        {
          "exemplar": true,
          "expr": "sum(rate(twemproxy_exporter_server_responses_bytes_total{namespace=\"$namespace\",pod=~\"${deployment}-[a-z0-9]+-[a-z0-9]+\",pool=\"${pool}\"}[1m]))",
          "hide": false,
          "interval": "",
          "intervalFactor": 2,
          "legendFormat": "total",
          "refId": "B"
        },
        {
          "hide": false,
          "refId": "C"
        }
      ],
      "title": "Server Responses Total bytes (by shard)",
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
          "unit": "decbytes",
          "decimals": 0,
          "min": 0
        },
        "overrides": [
          {
            "matcher": {
              "id": "byName",
              "options": "total"
            },
            "properties": [
              {
                "id": "custom.fillOpacity",
                "value": 40
              },
              {
                "id": "custom.lineWidth",
                "value": 0
              },
              {
                "id": "custom.axisPlacement",
                "value": "right"
              }
            ]
          }
        ]
      },
      "options": {
        "alertThreshold": true,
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
        "x": 12,
        "y": 33
      },
      "id": 96,
      "links": [],
      "targets": [
        {
          "exemplar": true,
          "expr": "sum(rate(twemproxy_exporter_server_responses_bytes_total{namespace=\"$namespace\",pod=~\"${deployment}-[a-z0-9]+-[a-z0-9]+\",pool=\"${pool}\"}[1m])) by (pod)",
          "format": "time_series",
          "interval": "",
          "intervalFactor": 2,
          "legendFormat": "{{`{{pod}}`}}",
          "refId": "A"
        },
        {
          "exemplar": true,
          "expr": "sum(rate(twemproxy_exporter_server_responses_bytes_total{namespace=\"$namespace\",pod=~\"${deployment}-[a-z0-9]+-[a-z0-9]+\",pool=\"${pool}\"}[1m]))",
          "hide": false,
          "interval": "",
          "intervalFactor": 2,
          "legendFormat": "total",
          "refId": "B"
        },
        {
          "hide": false,
          "refId": "C"
        }
      ],
      "title": "Server Responses Total bytes (by pod)",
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
          "unit": "decbytes",
          "decimals": 0,
          "min": 0
        },
        "overrides": [
          {
            "matcher": {
              "id": "byName",
              "options": "total"
            },
            "properties": [
              {
                "id": "custom.fillOpacity",
                "value": 40
              },
              {
                "id": "custom.lineWidth",
                "value": 0
              },
              {
                "id": "custom.axisPlacement",
                "value": "right"
              }
            ]
          }
        ]
      },
      "options": {
        "alertThreshold": true,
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
        "y": 41
      },
      "id": 67,
      "links": [],
      "scopedVars": {
        "deployment": {}
      },
      "targets": [
        {
          "exemplar": true,
          "expr": "twemproxy_exporter_current_connections{namespace=\"$namespace\",pod=~\"${deployment}-[a-z0-9]+-[a-z0-9]+\"}",
          "format": "time_series",
          "interval": "",
          "intervalFactor": 2,
          "legendFormat": "{{`{{pod}}`}}",
          "refId": "A"
        },
        {
          "exemplar": true,
          "expr": "sum(twemproxy_exporter_current_connections{namespace=\"$namespace\",pod=~\"${deployment}-[a-z0-9]+-[a-z0-9]+\"})",
          "hide": false,
          "interval": "",
          "intervalFactor": 2,
          "legendFormat": "total",
          "refId": "B"
        }
      ],
      "title": "Current Connections (by pod)",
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
              "id": "byName",
              "options": "total"
            },
            "properties": [
              {
                "id": "custom.fillOpacity",
                "value": 40
              },
              {
                "id": "custom.lineWidth",
                "value": 0
              },
              {
                "id": "custom.axisPlacement",
                "value": "right"
              }
            ]
          }
        ]
      },
      "options": {
        "alertThreshold": true,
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
        "x": 12,
        "y": 41
      },
      "id": 89,
      "links": [],
      "scopedVars": {
        "deployment": {}
      },
      "targets": [
        {
          "exemplar": true,
          "expr": "twemproxy_exporter_client_connections_active{namespace=\"$namespace\",pod=~\"${deployment}-[a-z0-9]+-[a-z0-9]+\",pool=\"${pool}\"}",
          "format": "time_series",
          "interval": "",
          "intervalFactor": 2,
          "legendFormat": "{{`{{pod}}`}}",
          "refId": "A"
        },
        {
          "exemplar": true,
          "expr": "sum(twemproxy_exporter_client_connections_active{namespace=\"$namespace\",pod=~\"${deployment}-[a-z0-9]+-[a-z0-9]+\",pool=\"${pool}\"})",
          "hide": false,
          "interval": "",
          "intervalFactor": 2,
          "legendFormat": "total",
          "refId": "B"
        }
      ],
      "title": "Client Connections Active (by pod)",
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
              "id": "byName",
              "options": "total"
            },
            "properties": [
              {
                "id": "custom.fillOpacity",
                "value": 40
              },
              {
                "id": "custom.lineWidth",
                "value": 0
              },
              {
                "id": "custom.axisPlacement",
                "value": "right"
              }
            ]
          }
        ]
      },
      "options": {
        "alertThreshold": true,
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
        "y": 49
      },
      "id": 68,
      "links": [],
      "scopedVars": {
        "deployment": {}
      },
      "targets": [
        {
          "exemplar": true,
          "expr": "sum(twemproxy_exporter_server_connections_active{namespace=\"$namespace\",pod=~\"${deployment}-[a-z0-9]+-[a-z0-9]+\",pool=\"${pool}\"}) by (server)",
          "format": "time_series",
          "interval": "",
          "intervalFactor": 2,
          "legendFormat": "{{`{{server}}`}}",
          "refId": "A"
        },
        {
          "exemplar": true,
          "expr": "sum(twemproxy_exporter_server_connections_active{namespace=\"$namespace\",pod=~\"${deployment}-[a-z0-9]+-[a-z0-9]+\",pool=\"${pool}\"})",
          "hide": false,
          "interval": "",
          "intervalFactor": 2,
          "legendFormat": "total",
          "refId": "B"
        }
      ],
      "title": "Server Connections Active (by shard)",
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
              "id": "byName",
              "options": "total"
            },
            "properties": [
              {
                "id": "custom.fillOpacity",
                "value": 40
              },
              {
                "id": "custom.lineWidth",
                "value": 0
              },
              {
                "id": "custom.axisPlacement",
                "value": "right"
              }
            ]
          }
        ]
      },
      "options": {
        "alertThreshold": true,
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
        "x": 12,
        "y": 49
      },
      "id": 90,
      "links": [],
      "scopedVars": {
        "deployment": {}
      },
      "targets": [
        {
          "exemplar": true,
          "expr": "sum(twemproxy_exporter_server_connections_active{namespace=\"$namespace\",pod=~\"${deployment}-[a-z0-9]+-[a-z0-9]+\",pool=\"${pool}\"}) by (pod)",
          "format": "time_series",
          "interval": "",
          "intervalFactor": 2,
          "legendFormat": "{{`{{pod}}`}}",
          "refId": "A"
        },
        {
          "exemplar": true,
          "expr": "sum(twemproxy_exporter_server_connections_active{namespace=\"$namespace\",pod=~\"${deployment}-[a-z0-9]+-[a-z0-9]+\",pool=\"${pool}\"})",
          "hide": false,
          "interval": "",
          "intervalFactor": 2,
          "legendFormat": "total",
          "refId": "B"
        }
      ],
      "title": "Server Connections Active (by pod)",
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
              "id": "byName",
              "options": "total"
            },
            "properties": [
              {
                "id": "custom.fillOpacity",
                "value": 40
              },
              {
                "id": "custom.lineWidth",
                "value": 0
              },
              {
                "id": "custom.axisPlacement",
                "value": "right"
              }
            ]
          }
        ]
      },
      "options": {
        "alertThreshold": true,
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
        "y": 57
      },
      "id": 69,
      "links": [],
      "scopedVars": {
        "deployment": {}
      },
      "targets": [
        {
          "exemplar": true,
          "expr": "rate(twemproxy_exporter_client_err_total{namespace=\"$namespace\",pod=~\"${deployment}-[a-z0-9]+-[a-z0-9]+\",pool=\"${pool}\"}[1m])",
          "format": "time_series",
          "interval": "",
          "intervalFactor": 2,
          "legendFormat": "{{`{{pod}}`}}",
          "refId": "A"
        },
        {
          "exemplar": true,
          "expr": "sum(rate(twemproxy_exporter_client_err_total{namespace=\"$namespace\",pod=~\"${deployment}-[a-z0-9]+-[a-z0-9]+\",pool=\"${pool}\"}[1m]))",
          "hide": false,
          "interval": "",
          "intervalFactor": 2,
          "legendFormat": "total",
          "refId": "B"
        }
      ],
      "title": "Client Errors Total request/second (by pod)",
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
          "unit": "reqps",
          "decimals": 0,
          "min": 0
        },
        "overrides": [
          {
            "matcher": {
              "id": "byName",
              "options": "total"
            },
            "properties": [
              {
                "id": "custom.fillOpacity",
                "value": 40
              },
              {
                "id": "custom.lineWidth",
                "value": 0
              },
              {
                "id": "custom.axisPlacement",
                "value": "right"
              }
            ]
          }
        ]
      },
      "options": {
        "alertThreshold": true,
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
        "x": 12,
        "y": 57
      },
      "id": 70,
      "links": [],
      "scopedVars": {
        "deployment": {}
      },
      "targets": [
        {
          "exemplar": true,
          "expr": "rate(twemproxy_exporter_client_eof_total{namespace=\"$namespace\",pod=~\"${deployment}-[a-z0-9]+-[a-z0-9]+\",pool=\"${pool}\"}[1m])",
          "format": "time_series",
          "interval": "",
          "intervalFactor": 2,
          "legendFormat": "{{`{{pod}}`}}",
          "refId": "A"
        },
        {
          "exemplar": true,
          "expr": "sum(rate(twemproxy_exporter_client_eof_total{namespace=\"$namespace\",pod=~\"${deployment}-[a-z0-9]+-[a-z0-9]+\",pool=\"${pool}\"}[1m]))",
          "hide": false,
          "interval": "",
          "intervalFactor": 2,
          "legendFormat": "total",
          "refId": "B"
        }
      ],
      "title": "Client Eof Total request/second (by pod)",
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
          "unit": "reqps",
          "decimals": 0,
          "min": 0
        },
        "overrides": [
          {
            "matcher": {
              "id": "byName",
              "options": "total"
            },
            "properties": [
              {
                "id": "custom.fillOpacity",
                "value": 40
              },
              {
                "id": "custom.lineWidth",
                "value": 0
              },
              {
                "id": "custom.axisPlacement",
                "value": "right"
              }
            ]
          }
        ]
      },
      "options": {
        "alertThreshold": true,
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
        "y": 65
      },
      "id": 71,
      "links": [],
      "scopedVars": {
        "deployment": {}
      },
      "targets": [
        {
          "exemplar": true,
          "expr": "sum(rate(twemproxy_exporter_server_err_total{namespace=\"$namespace\",pod=~\"${deployment}-[a-z0-9]+-[a-z0-9]+\",pool=\"${pool}\"}[1m])) by (server)",
          "format": "time_series",
          "interval": "",
          "intervalFactor": 2,
          "legendFormat": "{{`{{server}}`}}",
          "refId": "A"
        },
        {
          "exemplar": true,
          "expr": "sum(rate(twemproxy_exporter_server_err_total{namespace=\"$namespace\",pod=~\"${deployment}-[a-z0-9]+-[a-z0-9]+\",pool=\"${pool}\"}[1m]))",
          "hide": false,
          "interval": "",
          "intervalFactor": 2,
          "legendFormat": "total",
          "refId": "B"
        }
      ],
      "title": "Server Error Total requests/second (by shard)",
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
          "unit": "reqps",
          "decimals": 0,
          "min": 0
        },
        "overrides": [
          {
            "matcher": {
              "id": "byName",
              "options": "total"
            },
            "properties": [
              {
                "id": "custom.fillOpacity",
                "value": 40
              },
              {
                "id": "custom.lineWidth",
                "value": 0
              },
              {
                "id": "custom.axisPlacement",
                "value": "right"
              }
            ]
          }
        ]
      },
      "options": {
        "alertThreshold": true,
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
        "x": 12,
        "y": 65
      },
      "id": 72,
      "links": [],
      "scopedVars": {
        "deployment": {}
      },
      "targets": [
        {
          "exemplar": true,
          "expr": "sum(rate(twemproxy_exporter_server_err_total{namespace=\"$namespace\",pod=~\"${deployment}-[a-z0-9]+-[a-z0-9]+\",pool=\"${pool}\"}[1m])) by (pod)",
          "format": "time_series",
          "interval": "",
          "intervalFactor": 2,
          "legendFormat": "{{`{{pod}}`}}",
          "refId": "A"
        },
        {
          "exemplar": true,
          "expr": "sum(rate(twemproxy_exporter_server_err_total{namespace=\"$namespace\",pod=~\"${deployment}-[a-z0-9]+-[a-z0-9]+\",pool=\"${pool}\"}[1m]))",
          "hide": false,
          "interval": "",
          "intervalFactor": 2,
          "legendFormat": "total",
          "refId": "B"
        }
      ],
      "title": "Server Error Total requests/second (by pod)",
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
          "unit": "reqps",
          "decimals": 0,
          "min": 0
        },
        "overrides": [
          {
            "matcher": {
              "id": "byName",
              "options": "total"
            },
            "properties": [
              {
                "id": "custom.fillOpacity",
                "value": 40
              },
              {
                "id": "custom.lineWidth",
                "value": 0
              },
              {
                "id": "custom.axisPlacement",
                "value": "right"
              }
            ]
          }
        ]
      },
      "options": {
        "alertThreshold": true,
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
        "y": 73
      },
      "id": 73,
      "links": [],
      "scopedVars": {
        "deployment": {}
      },
      "targets": [
        {
          "exemplar": true,
          "expr": "sum(rate(twemproxy_exporter_server_eof_total{namespace=\"$namespace\",pod=~\"${deployment}-[a-z0-9]+-[a-z0-9]+\",pool=\"${pool}\"}[1m])) by (server)",
          "format": "time_series",
          "interval": "",
          "intervalFactor": 2,
          "legendFormat": "{{`{{server}}`}}",
          "refId": "A"
        },
        {
          "exemplar": true,
          "expr": "sum(rate(twemproxy_exporter_server_eof_total{namespace=\"$namespace\",pod=~\"${deployment}-[a-z0-9]+-[a-z0-9]+\",pool=\"${pool}\"}[1m]))",
          "hide": false,
          "interval": "",
          "intervalFactor": 2,
          "legendFormat": "total",
          "refId": "B"
        }
      ],
      "title": "Server EoF Total requests/second (by shard)",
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
          "unit": "reqps",
          "decimals": 0,
          "min": 0
        },
        "overrides": [
          {
            "matcher": {
              "id": "byName",
              "options": "total"
            },
            "properties": [
              {
                "id": "custom.fillOpacity",
                "value": 40
              },
              {
                "id": "custom.lineWidth",
                "value": 0
              },
              {
                "id": "custom.axisPlacement",
                "value": "right"
              }
            ]
          }
        ]
      },
      "options": {
        "alertThreshold": true,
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
        "x": 12,
        "y": 73
      },
      "id": 74,
      "links": [],
      "scopedVars": {
        "deployment": {}
      },
      "targets": [
        {
          "exemplar": true,
          "expr": "sum(rate(twemproxy_exporter_server_eof_total{namespace=\"$namespace\",pod=~\"${deployment}-[a-z0-9]+-[a-z0-9]+\",pool=\"${pool}\"}[1m])) by (pod)",
          "format": "time_series",
          "interval": "",
          "intervalFactor": 2,
          "legendFormat": "{{`{{pod}}`}}",
          "refId": "A"
        },
        {
          "exemplar": true,
          "expr": "sum(rate(twemproxy_exporter_server_eof_total{namespace=\"$namespace\",pod=~\"${deployment}-[a-z0-9]+-[a-z0-9]+\",pool=\"${pool}\"}[1m]))",
          "hide": false,
          "interval": "",
          "intervalFactor": 2,
          "legendFormat": "total",
          "refId": "B"
        }
      ],
      "title": "Server EoF Total requests/second (by pod)",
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
          "unit": "reqps",
          "decimals": 0,
          "min": 0
        },
        "overrides": [
          {
            "matcher": {
              "id": "byName",
              "options": "total"
            },
            "properties": [
              {
                "id": "custom.fillOpacity",
                "value": 40
              },
              {
                "id": "custom.lineWidth",
                "value": 0
              },
              {
                "id": "custom.axisPlacement",
                "value": "right"
              }
            ]
          }
        ]
      },
      "options": {
        "alertThreshold": true,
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
        "y": 81
      },
      "id": 75,
      "links": [],
      "scopedVars": {
        "deployment": {}
      },
      "targets": [
        {
          "exemplar": true,
          "expr": "sum(rate(twemproxy_exporter_server_timeouts_total{namespace=\"$namespace\",pod=~\"${deployment}-[a-z0-9]+-[a-z0-9]+\",pool=\"${pool}\"}[1m])) by (server)",
          "format": "time_series",
          "interval": "",
          "intervalFactor": 2,
          "legendFormat": "{{`{{server}}`}}",
          "refId": "A"
        },
        {
          "exemplar": true,
          "expr": "sum(rate(twemproxy_exporter_server_timeouts_total{namespace=\"$namespace\",pod=~\"${deployment}-[a-z0-9]+-[a-z0-9]+\",pool=\"${pool}\"}[1m]))",
          "hide": false,
          "interval": "",
          "intervalFactor": 2,
          "legendFormat": "total",
          "refId": "B"
        }
      ],
      "title": "Server Timeouts Total requests/second (by shard)",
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
          "unit": "reqps",
          "decimals": 0,
          "min": 0
        },
        "overrides": [
          {
            "matcher": {
              "id": "byName",
              "options": "total"
            },
            "properties": [
              {
                "id": "custom.fillOpacity",
                "value": 40
              },
              {
                "id": "custom.lineWidth",
                "value": 0
              },
              {
                "id": "custom.axisPlacement",
                "value": "right"
              }
            ]
          }
        ]
      },
      "options": {
        "alertThreshold": true,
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
        "x": 12,
        "y": 81
      },
      "id": 76,
      "links": [],
      "scopedVars": {
        "deployment": {}
      },
      "targets": [
        {
          "exemplar": true,
          "expr": "sum(rate(twemproxy_exporter_server_timeouts_total{namespace=\"$namespace\",pod=~\"${deployment}-[a-z0-9]+-[a-z0-9]+\",pool=\"${pool}\"}[1m])) by (pod)",
          "format": "time_series",
          "interval": "",
          "intervalFactor": 2,
          "legendFormat": "{{`{{pod}}`}}",
          "refId": "A"
        },
        {
          "exemplar": true,
          "expr": "sum(rate(twemproxy_exporter_server_timeouts_total{namespace=\"$namespace\",pod=~\"${deployment}-[a-z0-9]+-[a-z0-9]+\",pool=\"${pool}\"}[1m]))",
          "hide": false,
          "interval": "",
          "intervalFactor": 2,
          "legendFormat": "total",
          "refId": "B"
        }
      ],
      "title": "Server Timeouts Total requests/second (by pod)",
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
          "unit": "reqps",
          "decimals": 0,
          "min": 0
        },
        "overrides": [
          {
            "matcher": {
              "id": "byName",
              "options": "total"
            },
            "properties": [
              {
                "id": "custom.fillOpacity",
                "value": 40
              },
              {
                "id": "custom.lineWidth",
                "value": 0
              },
              {
                "id": "custom.axisPlacement",
                "value": "right"
              }
            ]
          }
        ]
      },
      "options": {
        "alertThreshold": true,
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
        "y": 89
      },
      "id": 77,
      "links": [],
      "scopedVars": {
        "deployment": {}
      },
      "targets": [
        {
          "exemplar": true,
          "expr": "rate(twemproxy_exporter_backend_server_ejections_total{namespace=\"$namespace\",pod=~\"${deployment}-[a-z0-9]+-[a-z0-9]+\",pool=\"${pool}\"}[1m])",
          "format": "time_series",
          "interval": "",
          "intervalFactor": 2,
          "legendFormat": "{{`{{pod}}`}}",
          "refId": "A"
        },
        {
          "exemplar": true,
          "expr": "sum(rate(twemproxy_exporter_backend_server_ejections_total{namespace=\"$namespace\",pod=~\"${deployment}-[a-z0-9]+-[a-z0-9]+\",pool=\"${pool}\"}[1m]))",
          "hide": false,
          "interval": "",
          "intervalFactor": 2,
          "legendFormat": "total",
          "refId": "B"
        }
      ],
      "title": "Backend Server Ejections (by pod)",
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
              "id": "byName",
              "options": "total"
            },
            "properties": [
              {
                "id": "custom.fillOpacity",
                "value": 40
              },
              {
                "id": "custom.lineWidth",
                "value": 0
              },
              {
                "id": "custom.axisPlacement",
                "value": "right"
              }
            ]
          }
        ]
      },
      "options": {
        "alertThreshold": true,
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
        "x": 12,
        "y": 89
      },
      "id": 78,
      "links": [],
      "scopedVars": {
        "deployment": {}
      },
      "targets": [
        {
          "exemplar": true,
          "expr": "rate(twemproxy_exporter_forward_errors_total{namespace=\"$namespace\",pod=~\"${deployment}-[a-z0-9]+-[a-z0-9]+\",pool=\"${pool}\"}[1m])",
          "format": "time_series",
          "interval": "",
          "intervalFactor": 2,
          "legendFormat": "{{`{{pod}}`}}",
          "refId": "A"
        },
        {
          "exemplar": true,
          "expr": "sum(rate(twemproxy_exporter_forward_errors_total{namespace=\"$namespace\",pod=~\"${deployment}-[a-z0-9]+-[a-z0-9]+\",pool=\"${pool}\"}[1m]))",
          "hide": false,
          "interval": "",
          "intervalFactor": 2,
          "legendFormat": "total",
          "refId": "B"
        }
      ],
      "title": "Forward Error Total (by pod)",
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
              "id": "byName",
              "options": "total"
            },
            "properties": [
              {
                "id": "custom.fillOpacity",
                "value": 40
              },
              {
                "id": "custom.lineWidth",
                "value": 0
              },
              {
                "id": "custom.axisPlacement",
                "value": "right"
              }
            ]
          }
        ]
      },
      "options": {
        "alertThreshold": true,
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
        "y": 97
      },
      "id": 79,
      "links": [],
      "scopedVars": {
        "deployment": {}
      },
      "targets": [
        {
          "exemplar": true,
          "expr": "sum(twemproxy_exporter_incoming_queue{namespace=\"$namespace\",pod=~\"${deployment}-[a-z0-9]+-[a-z0-9]+\",pool=\"${pool}\"}) by (server)",
          "format": "time_series",
          "interval": "",
          "intervalFactor": 2,
          "legendFormat": "{{`{{server}}`}}",
          "refId": "A"
        },
        {
          "exemplar": true,
          "expr": "sum(twemproxy_exporter_incoming_queue{namespace=\"$namespace\",pod=~\"${deployment}-[a-z0-9]+-[a-z0-9]+\",pool=\"${pool}\"})",
          "hide": false,
          "interval": "",
          "intervalFactor": 2,
          "legendFormat": "total",
          "refId": "B"
        }
      ],
      "title": "Incoming queue requests/second (by shard)",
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
          "unit": "reqps",
          "decimals": 0,
          "min": 0
        },
        "overrides": [
          {
            "matcher": {
              "id": "byName",
              "options": "total"
            },
            "properties": [
              {
                "id": "custom.fillOpacity",
                "value": 40
              },
              {
                "id": "custom.lineWidth",
                "value": 0
              },
              {
                "id": "custom.axisPlacement",
                "value": "right"
              }
            ]
          }
        ]
      },
      "options": {
        "alertThreshold": true,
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
        "x": 12,
        "y": 97
      },
      "id": 80,
      "links": [],
      "scopedVars": {
        "deployment": {}
      },
      "targets": [
        {
          "exemplar": true,
          "expr": "sum(twemproxy_exporter_incoming_queue{namespace=\"$namespace\",pod=~\"${deployment}-[a-z0-9]+-[a-z0-9]+\",pool=\"${pool}\"}) by (pod)",
          "format": "time_series",
          "interval": "",
          "intervalFactor": 2,
          "legendFormat": "{{`{{pod}}`}}",
          "refId": "A"
        },
        {
          "exemplar": true,
          "expr": "sum(twemproxy_exporter_incoming_queue{namespace=\"$namespace\",pod=~\"${deployment}-[a-z0-9]+-[a-z0-9]+\",pool=\"${pool}\"})",
          "hide": false,
          "interval": "",
          "intervalFactor": 2,
          "legendFormat": "total",
          "refId": "B"
        }
      ],
      "title": "Incoming queue requests/second (by pod)",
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
          "unit": "reqps",
          "decimals": 0,
          "min": 0
        },
        "overrides": [
          {
            "matcher": {
              "id": "byName",
              "options": "total"
            },
            "properties": [
              {
                "id": "custom.fillOpacity",
                "value": 40
              },
              {
                "id": "custom.lineWidth",
                "value": 0
              },
              {
                "id": "custom.axisPlacement",
                "value": "right"
              }
            ]
          }
        ]
      },
      "options": {
        "alertThreshold": true,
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
        "y": 105
      },
      "id": 81,
      "links": [],
      "scopedVars": {
        "deployment": {}
      },
      "targets": [
        {
          "exemplar": true,
          "expr": "sum(twemproxy_exporter_outgoing_queue{namespace=\"$namespace\",pod=~\"${deployment}-[a-z0-9]+-[a-z0-9]+\",pool=\"${pool}\"}) by (server)",
          "format": "time_series",
          "interval": "",
          "intervalFactor": 2,
          "legendFormat": "{{`{{server}}`}}",
          "refId": "A"
        },
        {
          "exemplar": true,
          "expr": "sum(twemproxy_exporter_outgoing_queue{namespace=\"$namespace\",pod=~\"${deployment}-[a-z0-9]+-[a-z0-9]+\",pool=\"${pool}\"})",
          "hide": false,
          "interval": "",
          "intervalFactor": 2,
          "legendFormat": "total",
          "refId": "B"
        }
      ],
      "title": "Outgoing queue requests/second (by shard)",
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
          "unit": "reqps",
          "decimals": 0,
          "min": 0
        },
        "overrides": [
          {
            "matcher": {
              "id": "byName",
              "options": "total"
            },
            "properties": [
              {
                "id": "custom.fillOpacity",
                "value": 40
              },
              {
                "id": "custom.lineWidth",
                "value": 0
              },
              {
                "id": "custom.axisPlacement",
                "value": "right"
              }
            ]
          }
        ]
      },
      "options": {
        "alertThreshold": true,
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
        "x": 12,
        "y": 105
      },
      "id": 82,
      "links": [],
      "scopedVars": {
        "deployment": {}
      },
      "targets": [
        {
          "exemplar": true,
          "expr": "sum(twemproxy_exporter_outgoing_queue{namespace=\"$namespace\",pod=~\"${deployment}-[a-z0-9]+-[a-z0-9]+\",pool=\"${pool}\"}) by (pod)",
          "format": "time_series",
          "interval": "",
          "intervalFactor": 2,
          "legendFormat": "{{`{{pod}}`}}",
          "refId": "A"
        },
        {
          "exemplar": true,
          "expr": "sum(twemproxy_exporter_outgoing_queue{namespace=\"$namespace\",pod=~\"${deployment}-[a-z0-9]+-[a-z0-9]+\",pool=\"${pool}\"})",
          "hide": false,
          "interval": "",
          "intervalFactor": 2,
          "legendFormat": "total",
          "refId": "B"
        }
      ],
      "title": "Outgoing queue requests/second (by pod)",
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
          "unit": "reqps",
          "decimals": 0,
          "min": 0
        },
        "overrides": [
          {
            "matcher": {
              "id": "byName",
              "options": "total"
            },
            "properties": [
              {
                "id": "custom.fillOpacity",
                "value": 40
              },
              {
                "id": "custom.lineWidth",
                "value": 0
              },
              {
                "id": "custom.axisPlacement",
                "value": "right"
              }
            ]
          }
        ]
      },
      "options": {
        "alertThreshold": true,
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
      "description": "",
      "gridPos": {
        "h": 8,
        "w": 12,
        "x": 0,
        "y": 113
      },
      "id": 83,
      "links": [],
      "scopedVars": {
        "deployment": {}
      },
      "targets": [
        {
          "exemplar": true,
          "expr": "sum(twemproxy_exporter_incoming_queue_bytes{namespace=\"$namespace\",pod=~\"${deployment}-[a-z0-9]+-[a-z0-9]+\",pool=\"${pool}\"}) by (server)",
          "format": "time_series",
          "interval": "",
          "intervalFactor": 2,
          "legendFormat": "{{`{{server}}`}}",
          "refId": "A"
        },
        {
          "exemplar": true,
          "expr": "sum(twemproxy_exporter_incoming_queue_bytes{namespace=\"$namespace\",pod=~\"${deployment}-[a-z0-9]+-[a-z0-9]+\",pool=\"${pool}\"})",
          "hide": false,
          "interval": "",
          "intervalFactor": 2,
          "legendFormat": "total",
          "refId": "B"
        }
      ],
      "title": "Incoming queue bytes (by shard)",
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
          "unit": "decbytes",
          "decimals": 0,
          "min": 0
        },
        "overrides": [
          {
            "matcher": {
              "id": "byName",
              "options": "total"
            },
            "properties": [
              {
                "id": "custom.fillOpacity",
                "value": 40
              },
              {
                "id": "custom.lineWidth",
                "value": 0
              },
              {
                "id": "custom.axisPlacement",
                "value": "right"
              }
            ]
          }
        ]
      },
      "options": {
        "alertThreshold": true,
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
      "description": "",
      "gridPos": {
        "h": 8,
        "w": 12,
        "x": 12,
        "y": 113
      },
      "id": 84,
      "links": [],
      "scopedVars": {
        "deployment": {}
      },
      "targets": [
        {
          "exemplar": true,
          "expr": "sum(twemproxy_exporter_incoming_queue_bytes{namespace=\"$namespace\",pod=~\"${deployment}-[a-z0-9]+-[a-z0-9]+\",pool=\"${pool}\"}) by (pod)",
          "format": "time_series",
          "interval": "",
          "intervalFactor": 2,
          "legendFormat": "{{`{{pod}}`}}",
          "refId": "A"
        },
        {
          "exemplar": true,
          "expr": "sum(twemproxy_exporter_incoming_queue_bytes{namespace=\"$namespace\",pod=~\"${deployment}-[a-z0-9]+-[a-z0-9]+\",pool=\"${pool}\"})",
          "hide": false,
          "interval": "",
          "intervalFactor": 2,
          "legendFormat": "total",
          "refId": "B"
        }
      ],
      "title": "Incoming queue bytes (by pod)",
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
          "unit": "decbytes",
          "decimals": 0,
          "min": 0
        },
        "overrides": [
          {
            "matcher": {
              "id": "byName",
              "options": "total"
            },
            "properties": [
              {
                "id": "custom.fillOpacity",
                "value": 40
              },
              {
                "id": "custom.lineWidth",
                "value": 0
              },
              {
                "id": "custom.axisPlacement",
                "value": "right"
              }
            ]
          }
        ]
      },
      "options": {
        "alertThreshold": true,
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
      "description": "",
      "gridPos": {
        "h": 8,
        "w": 12,
        "x": 0,
        "y": 121
      },
      "id": 85,
      "links": [],
      "scopedVars": {
        "deployment": {}
      },
      "targets": [
        {
          "exemplar": true,
          "expr": "sum(twemproxy_exporter_outgoing_queue_bytes{namespace=\"$namespace\",pod=~\"${deployment}-[a-z0-9]+-[a-z0-9]+\",pool=\"${pool}\"}) by (server)",
          "format": "time_series",
          "interval": "",
          "intervalFactor": 2,
          "legendFormat": "{{`{{server}}`}}",
          "refId": "A"
        },
        {
          "exemplar": true,
          "expr": "sum(twemproxy_exporter_outgoing_queue_bytes{namespace=\"$namespace\",pod=~\"${deployment}-[a-z0-9]+-[a-z0-9]+\",pool=\"${pool}\"})",
          "hide": false,
          "interval": "",
          "intervalFactor": 2,
          "legendFormat": "total",
          "refId": "B"
        }
      ],
      "title": "Outgoing queue bytes (by shard)",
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
          "unit": "decbytes",
          "decimals": 0,
          "min": 0
        },
        "overrides": [
          {
            "matcher": {
              "id": "byName",
              "options": "total"
            },
            "properties": [
              {
                "id": "custom.fillOpacity",
                "value": 40
              },
              {
                "id": "custom.lineWidth",
                "value": 0
              },
              {
                "id": "custom.axisPlacement",
                "value": "right"
              }
            ]
          }
        ]
      },
      "options": {
        "alertThreshold": true,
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
      "description": "",
      "gridPos": {
        "h": 8,
        "w": 12,
        "x": 12,
        "y": 121
      },
      "id": 86,
      "links": [],
      "scopedVars": {
        "deployment": {}
      },
      "targets": [
        {
          "exemplar": true,
          "expr": "sum(twemproxy_exporter_outgoing_queue_bytes{namespace=\"$namespace\",pod=~\"${deployment}-[a-z0-9]+-[a-z0-9]+\",pool=\"${pool}\"}) by (pod)",
          "format": "time_series",
          "interval": "",
          "intervalFactor": 2,
          "legendFormat": "{{`{{pod}}`}}",
          "refId": "A"
        },
        {
          "exemplar": true,
          "expr": "sum(twemproxy_exporter_outgoing_queue_bytes{namespace=\"$namespace\",pod=~\"${deployment}-[a-z0-9]+-[a-z0-9]+\",pool=\"${pool}\"})",
          "hide": false,
          "interval": "",
          "intervalFactor": 2,
          "legendFormat": "total",
          "refId": "B"
        }
      ],
      "title": "Outgoing queue bytes (by pod)",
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
          "unit": "decbytes",
          "decimals": 0,
          "min": 0
        },
        "overrides": [
          {
            "matcher": {
              "id": "byName",
              "options": "total"
            },
            "properties": [
              {
                "id": "custom.fillOpacity",
                "value": 40
              },
              {
                "id": "custom.lineWidth",
                "value": 0
              },
              {
                "id": "custom.axisPlacement",
                "value": "right"
              }
            ]
          }
        ]
      },
      "options": {
        "alertThreshold": true,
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
      "datasource": null,
      "gridPos": {
        "h": 1,
        "w": 24,
        "x": 0,
        "y": 129
      },
      "id": 13,
      "panels": [],
      "repeat": "deployment",
      "scopedVars": {
        "deployment": {}
      },
      "title": "Pods ($deployment)",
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
        "y": 130
      },
      "hideTimeOverride": true,
      "id": 30,
      "links": [],
      "maxDataPoints": 100,
      "scopedVars": {
        "deployment": {}
      },
      "targets": [
        {
          "expr": "sum(kube_deployment_status_replicas_available{namespace='$namespace',deployment=~'$deployment'})",
          "format": "time_series",
          "intervalFactor": 1,
          "legendFormat": "",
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
        "y": 130
      },
      "hideTimeOverride": true,
      "id": 32,
      "links": [],
      "maxDataPoints": 100,
      "scopedVars": {
        "deployment": {}
      },
      "targets": [
        {
          "expr": "sum(kube_deployment_status_replicas_unavailable{namespace='$namespace',deployment=~'$deployment'})",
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
        "y": 130
      },
      "hideTimeOverride": true,
      "id": 37,
      "links": [],
      "maxDataPoints": 100,
      "scopedVars": {
        "deployment": {}
      },
      "targets": [
        {
          "expr": "count(count(container_memory_working_set_bytes{namespace='$namespace',pod=~'$deployment-[a-z0-9]+-[a-z0-9]+'}) by (node))",
          "format": "time_series",
          "intervalFactor": 1,
          "legendFormat": "",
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
        "y": 130
      },
      "hideTimeOverride": true,
      "id": 36,
      "links": [],
      "maxDataPoints": 100,
      "scopedVars": {
        "deployment": {}
      },
      "targets": [
        {
          "expr": "max(sum(delta(kube_pod_container_status_restarts_total{namespace='$namespace',pod=~'$deployment-[a-z0-9]+-[a-z0-9]+'}[5m])) by (pod))",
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
        "y": 133
      },
      "id": 11,
      "links": [],
      "scopedVars": {
        "deployment": {}
      },
      "targets": [
        {
          "expr": "kube_deployment_status_replicas{namespace='$namespace',deployment=~'$deployment'}",
          "format": "time_series",
          "intervalFactor": 2,
          "legendFormat": "{{`{{deployment}}`}}-total-pods",
          "legendLink": null,
          "refId": "A",
          "step": 10
        },
        {
          "expr": "kube_deployment_status_replicas_available{namespace='$namespace',deployment=~'$deployment'}",
          "format": "time_series",
          "intervalFactor": 1,
          "legendFormat": "{{`{{deployment}}`}}-avail-pods",
          "refId": "B"
        },
        {
          "expr": "kube_deployment_status_replicas_unavailable{namespace='$namespace',deployment=~'$deployment'}",
          "format": "time_series",
          "intervalFactor": 1,
          "legendFormat": "{{`{{deployment}}`}}-unavail-pods",
          "refId": "C"
        },
        {
          "expr": "count(count(container_memory_working_set_bytes{namespace='$namespace',pod=~'$deployment-[a-z0-9]+-[a-z0-9]+'}) by (node))",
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
        "alertThreshold": true,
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
        "y": 140
      },
      "id": 9,
      "links": [],
      "scopedVars": {
        "deployment": {}
      },
      "targets": [
        {
          "expr": "sum(delta(kube_pod_container_status_restarts_total{namespace='$namespace',pod=~'$deployment-[a-z0-9]+-[a-z0-9]+'}[5m])) by (pod)",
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
        "alertThreshold": true,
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
      "datasource": null,
      "gridPos": {
        "h": 1,
        "w": 24,
        "x": 0,
        "y": 146
      },
      "id": 4,
      "panels": [],
      "repeat": "deployment",
      "scopedVars": {
        "deployment": {}
      },
      "title": "CPU Usage ($deployment)",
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
        "y": 147
      },
      "id": 64,
      "links": [],
      "scopedVars": {
        "deployment": {}
      },
      "targets": [
        {
          "expr": "sum(node_namespace_pod_container:container_cpu_usage_seconds_total:sum_irate{namespace=~'$namespace',pod=~'$deployment-[a-z0-9]+-[a-z0-9]+'}) by (pod)",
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
        "alertThreshold": true,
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
      "datasource": null,
      "gridPos": {
        "h": 1,
        "w": 24,
        "x": 0,
        "y": 154
      },
      "id": 5,
      "panels": [],
      "repeat": "deployment",
      "scopedVars": {
        "deployment": {}
      },
      "title": "CPU Quota ($deployment)",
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
        "y": 155
      },
      "id": 1,
      "links": [],
      "scopedVars": {
        "deployment": {}
      },
      "targets": [
        {
          "expr": "sum(node_namespace_pod_container:container_cpu_usage_seconds_total:sum_irate{namespace=~'$namespace',pod=~'$deployment-[a-z0-9]+-[a-z0-9]+'}) by (pod)",
          "format": "table",
          "instant": true,
          "intervalFactor": 2,
          "legendFormat": "",
          "refId": "A",
          "step": 10
        },
        {
          "expr": "sum(kube_pod_container_resource_requests{unit='core',namespace=~'$namespace',pod=~'$deployment-[a-z0-9]+-[a-z0-9]+'}) by (pod)",
          "format": "table",
          "instant": true,
          "intervalFactor": 2,
          "legendFormat": "",
          "refId": "B",
          "step": 10
        },
        {
          "expr": "sum(node_namespace_pod_container:container_cpu_usage_seconds_total:sum_irate{namespace=~'$namespace',pod=~'$deployment-[a-z0-9]+-[a-z0-9]+'}) by (pod) / sum(kube_pod_container_resource_requests{unit='core',namespace=~'$namespace',pod=~'$deployment-[a-z0-9]+-[a-z0-9]+'}) by (pod)",
          "format": "table",
          "instant": true,
          "intervalFactor": 2,
          "legendFormat": "",
          "refId": "C",
          "step": 10
        },
        {
          "expr": "sum(kube_pod_container_resource_limits{unit='core',namespace=~'$namespace',pod=~'$deployment-[a-z0-9]+-[a-z0-9]+'}) by (pod)",
          "format": "table",
          "instant": true,
          "intervalFactor": 2,
          "legendFormat": "",
          "refId": "D",
          "step": 10
        },
        {
          "expr": "sum(node_namespace_pod_container:container_cpu_usage_seconds_total:sum_irate{namespace=~'$namespace',pod=~'$deployment-[a-z0-9]+-[a-z0-9]+'}) by (pod) / sum(kube_pod_container_resource_limits{unit='core',namespace=~'$namespace',pod=~'$deployment-[a-z0-9]+-[a-z0-9]+'}) by (pod)",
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
                    "url": "/d/6581e46e4e5c7ba40a07646395ef7b55/kubernetes-compute-resources-pod?var-namespace=$namespace&var-pod=$__cell",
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
      "datasource": null,
      "gridPos": {
        "h": 1,
        "w": 24,
        "x": 0,
        "y": 162
      },
      "id": 6,
      "panels": [],
      "repeat": "deployment",
      "scopedVars": {
        "deployment": {}
      },
      "title": "Memory Usage ($deployment)",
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
        "y": 163
      },
      "id": 2,
      "links": [],
      "scopedVars": {
        "deployment": {}
      },
      "targets": [
        {
          "expr": "sum(container_memory_working_set_bytes{namespace=~'$namespace', pod=~'$deployment-[a-z0-9]+-[a-z0-9]+', container!=''}) by (pod)",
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
        "alertThreshold": true,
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
      "datasource": null,
      "gridPos": {
        "h": 1,
        "w": 24,
        "x": 0,
        "y": 170
      },
      "id": 7,
      "panels": [],
      "repeat": "deployment",
      "scopedVars": {
        "deployment": {}
      },
      "title": "Memory Quota ($deployment)",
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
        "y": 171
      },
      "id": 3,
      "links": [],
      "scopedVars": {
        "deployment": {}
      },
      "targets": [
        {
          "expr": "sum(container_memory_working_set_bytes{namespace=~'$namespace',pod=~'$deployment-[a-z0-9]+-[a-z0-9]+', container!=''}) by (pod)",
          "format": "table",
          "instant": true,
          "intervalFactor": 2,
          "legendFormat": "",
          "refId": "A",
          "step": 10
        },
        {
          "expr": "sum(kube_pod_container_resource_requests{unit='byte',namespace=~'$namespace',pod=~'$deployment-[a-z0-9]+-[a-z0-9]+'}) by (pod)",
          "format": "table",
          "instant": true,
          "intervalFactor": 2,
          "legendFormat": "",
          "refId": "B",
          "step": 10
        },
        {
          "expr": "sum(container_memory_working_set_bytes{namespace=~'$namespace',pod=~'$deployment-[a-z0-9]+-[a-z0-9]+', container!=''}) by (pod) / sum(kube_pod_container_resource_requests{unit='byte',namespace=~'$namespace',pod=~'$deployment-[a-z0-9]+-[a-z0-9]+'}) by (pod)",
          "format": "table",
          "instant": true,
          "intervalFactor": 2,
          "legendFormat": "",
          "refId": "C",
          "step": 10
        },
        {
          "expr": "sum(kube_pod_container_resource_limits{unit='byte',namespace=~'$namespace',pod=~'$deployment-[a-z0-9]+-[a-z0-9]+'}) by (pod)",
          "format": "table",
          "instant": true,
          "intervalFactor": 2,
          "legendFormat": "",
          "refId": "D",
          "step": 10
        },
        {
          "expr": "sum(container_memory_working_set_bytes{namespace=~'$namespace',pod=~'$deployment-[a-z0-9]+-[a-z0-9]+', container!=''}) by (pod) / sum(kube_pod_container_resource_limits{unit='byte',namespace=~'$namespace',pod=~'$deployment-[a-z0-9]+-[a-z0-9]+'}) by (pod)",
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
                    "url": "/d/6581e46e4e5c7ba40a07646395ef7b55/kubernetes-compute-resources-pod?var-namespace=$namespace&var-pod=$__cell",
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
      "datasource": null,
      "gridPos": {
        "h": 1,
        "w": 24,
        "x": 0,
        "y": 178
      },
      "id": 15,
      "panels": [],
      "repeat": "deployment",
      "scopedVars": {
        "deployment": {}
      },
      "title": "Network Usage ($deployment)",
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
        "y": 179
      },
      "id": 17,
      "links": [],
      "scopedVars": {
        "deployment": {}
      },
      "targets": [
        {
          "expr": "sum(irate(container_network_receive_bytes_total{namespace=~'$namespace',pod=~'$deployment-[a-z0-9]+-[a-z0-9]+'}[5m])) by (pod)",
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
        "alertThreshold": true,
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
        "y": 185
      },
      "id": 18,
      "links": [],
      "scopedVars": {
        "deployment": {}
      },
      "targets": [
        {
          "expr": "sum(irate(container_network_transmit_bytes_total{namespace=~'$namespace',pod=~'$deployment-[a-z0-9]+-[a-z0-9]+'}[5m])) by (pod)",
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
        "alertThreshold": true,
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
    "redis",
    "twemproxy"
  ],
  "templating": {
    "list": [
      {
        "description": null,
        "error": null,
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
          "selected": false,
          "text": "{{ .Namespace }}",
          "value": "{{ .Namespace }}"
        },
        "description": null,
        "error": null,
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
        "datasource": {
          "type": "prometheus",
          "uid": "${datasource}"
        },
        "definition": "label_values(twemproxy_exporter_up{namespace='$namespace',}, pod)",
        "description": null,
        "error": null,
        "hide": 0,
        "includeAll": true,
        "label": "deployment",
        "multi": false,
        "name": "deployment",
        "options": [],
        "query": {
          "query": "label_values(twemproxy_exporter_up{namespace='$namespace',}, pod)",
          "refId": "StandardVariableQuery"
        },
        "refresh": 1,
        "regex": "/(.*)-[a-z0-9]+-[a-z0-9]+/",
        "skipUrlSync": false,
        "sort": 1,
        "type": "query"
      },
      {
        "allValue": null,
        "datasource": {
          "type": "prometheus",
          "uid": "${datasource}"
        },
        "definition": "label_values(twemproxy_exporter_client_err_total{namespace='$namespace'},pool)",
        "description": null,
        "error": null,
        "hide": 0,
        "includeAll": false,
        "label": null,
        "multi": false,
        "name": "pool",
        "options": [],
        "query": {
          "query": "label_values(twemproxy_exporter_client_err_total{namespace='$namespace'},pool)",
          "refId": "StandardVariableQuery"
        },
        "refresh": 1,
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
  "title": "3scale Redis Twemproxy {{ .Name }}"
}
