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
      "title": "Listeners",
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
      "id": 39,
      "links": [],
      "targets": [
        {
          "exemplar": true,
          "expr": "sum(rate(apisonator_listener_response_codes{namespace=\"$namespace\",pod!~\".*canary.*\"}[1m])) by (request_type)",
          "format": "time_series",
          "interval": "1m",
          "intervalFactor": 10,
          "legendFormat": "{{`{{request_type}}`}}",
          "refId": "A"
        },
        {
          "exemplar": true,
          "expr": "sum(rate(apisonator_listener_response_codes{namespace=\"$namespace\",pod=~\".*canary.*\"}[1m])) by (request_type)",
          "hide": false,
          "interval": "1m",
          "intervalFactor": 10,
          "legendFormat": "{{`{{request_type}}`}}-canary",
          "refId": "B"
        }
      ],
      "title": "Total listener requests per second (by request type)",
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
        "h": 8,
        "w": 12,
        "x": 12,
        "y": 1
      },
      "id": 41,
      "links": [],
      "targets": [
        {
          "exemplar": true,
          "expr": "sum(rate(apisonator_listener_response_codes{namespace=\"$namespace\",pod!~\".*canary.*\"}[1m])) by (resp_code)",
          "format": "time_series",
          "interval": "1m",
          "intervalFactor": 10,
          "legendFormat": "{{`{{resp_code}}`}}",
          "refId": "A"
        },
        {
          "exemplar": true,
          "expr": "sum(rate(apisonator_listener_response_codes{namespace=\"$namespace\",pod=~\".*canary.*\"}[1m])) by (resp_code)",
          "hide": false,
          "interval": "1m",
          "intervalFactor": 10,
          "legendFormat": "{{`{{resp_code}}`}}-canary",
          "refId": "B"
        }
      ],
      "title": "Total listener requests per second (by response code)",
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
        "h": 8,
        "w": 24,
        "x": 0,
        "y": 9
      },
      "id": 43,
      "links": [],
      "targets": [
        {
          "exemplar": true,
          "expr": "sum(rate(apisonator_listener_response_times_seconds_bucket{namespace=\"$namespace\",request_type=\"authorize\",pod!~\".*canary.*\"}[1m])) by (le)",
          "format": "heatmap",
          "interval": "1m",
          "intervalFactor": 10,
          "legendFormat": "{{`{{le}}`}}",
          "refId": "A"
        }
      ],
      "title": "Authorize requests per second heatmap (by response time bucket in seconds)",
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
          "show": false
        },
        "showValue": "never",
        "tooltip": {
          "mode": "single",
          "yHistogram": false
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
        "h": 8,
        "w": 24,
        "x": 0,
        "y": 17
      },
      "id": 47,
      "links": [],
      "targets": [
        {
          "exemplar": true,
          "expr": "sum(rate(apisonator_listener_response_times_seconds_bucket{namespace=\"$namespace\",request_type=\"authrep\",pod!~\".*canary.*\"}[1m])) by (le)",
          "format": "heatmap",
          "interval": "1m",
          "intervalFactor": 10,
          "legendFormat": "{{`{{le}}`}}",
          "refId": "A"
        }
      ],
      "title": "Authrep requests per second heatmap (by response time bucket in seconds)",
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
          "fill": "#5794F2",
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
          "show": false
        },
        "showValue": "never",
        "tooltip": {
          "mode": "single",
          "yHistogram": false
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
        "h": 8,
        "w": 24,
        "x": 0,
        "y": 25
      },
      "id": 50,
      "links": [],
      "targets": [
        {
          "exemplar": true,
          "expr": "sum(rate(apisonator_listener_response_times_seconds_bucket{namespace=\"$namespace\",request_type=\"report\",pod!~\".*canary.*\"}[1m])) by (le)",
          "format": "heatmap",
          "interval": "1m",
          "intervalFactor": 10,
          "legendFormat": "{{`{{le}}`}}",
          "refId": "A"
        }
      ],
      "title": "Report requests per second heatmap (by response time bucket in seconds)",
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
          "fill": "#F2495C",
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
          "show": false
        },
        "showValue": "never",
        "tooltip": {
          "mode": "single",
          "yHistogram": false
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
        "h": 8,
        "w": 24,
        "x": 0,
        "y": 33
      },
      "id": 60,
      "links": [],
      "targets": [
        {
          "exemplar": true,
          "expr": "sum(rate(apisonator_listener_response_times_seconds_bucket{namespace=\"$namespace\",request_type=\"authorize_oauth\",pod!~\".*canary.*\"}[1m])) by (le)",
          "format": "heatmap",
          "interval": "1m",
          "intervalFactor": 10,
          "legendFormat": "{{`{{le}}`}}",
          "refId": "A"
        }
      ],
      "title": "Authorize (oauth) requests per second heatmap (by response time bucket in seconds)",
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
          "fill": "#FF9830",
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
          "show": false
        },
        "showValue": "never",
        "tooltip": {
          "mode": "single",
          "yHistogram": false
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
        "h": 8,
        "w": 24,
        "x": 0,
        "y": 41
      },
      "id": 62,
      "links": [],
      "targets": [
        {
          "exemplar": true,
          "expr": "sum(rate(apisonator_listener_response_times_seconds_bucket{namespace=\"$namespace\",request_type=\"authrep_oauth\",pod!~\".*canary.*\"}[1m])) by (le)",
          "format": "heatmap",
          "interval": "1m",
          "intervalFactor": 10,
          "legendFormat": "{{`{{le}}`}}",
          "refId": "A"
        }
      ],
      "title": "Authrep (oauth) requests per second heatmap (by response time bucket in seconds)",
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
          "fill": "#B877D9",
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
          "show": false
        },
        "showValue": "never",
        "tooltip": {
          "mode": "single",
          "yHistogram": false
        },
        "exemplars": {
          "color": "rgba(255,0,255,0.7)"
        }
      },
      "pluginVersion": "12.3.0"
    },
    {
      "collapsed": true,
      "gridPos": {
        "h": 1,
        "w": 24,
        "x": 0,
        "y": 49
      },
      "id": 93,
      "panels": [
        {
          "datasource": {
            "type": "prometheus",
            "uid": "${datasource}"
          },
          "gridPos": {
            "h": 8,
            "w": 12,
            "x": 0,
            "y": 50
          },
          "id": 45,
          "links": [],
          "targets": [
            {
              "exemplar": true,
              "expr": "sum(rate(apisonator_listener_response_times_seconds_bucket{namespace=\"$namespace\",request_type=\"authorize\",pod=~\".*canary.*\"}[1m])) by (le)",
              "format": "heatmap",
              "interval": "1m",
              "intervalFactor": 10,
              "legendFormat": "{{`{{le}}`}}",
              "refId": "A"
            }
          ],
          "title": "Canary Authorize requests per second heatmap (by response time bucket in seconds)",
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
              "show": false
            },
            "showValue": "never",
            "tooltip": {
              "mode": "single",
              "yHistogram": false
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
            "h": 8,
            "w": 12,
            "x": 12,
            "y": 50
          },
          "id": 59,
          "links": [],
          "targets": [
            {
              "exemplar": true,
              "expr": "sum(rate(apisonator_listener_response_times_seconds_bucket{namespace=\"$namespace\",request_type=\"authrep\",pod=~\".*canary.*\"}[1m])) by (le)",
              "format": "heatmap",
              "interval": "1m",
              "intervalFactor": 10,
              "legendFormat": "{{`{{le}}`}}",
              "refId": "A"
            }
          ],
          "title": "Canary Authrep requests per second heatmap (by response time bucket in seconds)",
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
              "fill": "#5794F2",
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
              "show": false
            },
            "showValue": "never",
            "tooltip": {
              "mode": "single",
              "yHistogram": false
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
            "h": 8,
            "w": 12,
            "x": 0,
            "y": 58
          },
          "id": 58,
          "links": [],
          "targets": [
            {
              "exemplar": true,
              "expr": "sum(rate(apisonator_listener_response_times_seconds_bucket{namespace=\"$namespace\",request_type=\"report\",pod=~\".*canary.*\"}[1m])) by (le)",
              "format": "heatmap",
              "interval": "1m",
              "intervalFactor": 10,
              "legendFormat": "{{`{{le}}`}}",
              "refId": "A"
            }
          ],
          "title": "Canary Report requests per second heatmap (by response time bucket in seconds)",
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
              "fill": "#F2495C",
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
              "show": false
            },
            "showValue": "never",
            "tooltip": {
              "mode": "single",
              "yHistogram": false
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
            "h": 8,
            "w": 12,
            "x": 12,
            "y": 58
          },
          "id": 61,
          "links": [],
          "targets": [
            {
              "exemplar": true,
              "expr": "sum(rate(apisonator_listener_response_times_seconds_bucket{namespace=\"$namespace\",request_type=\"authorize_oauth\",pod=~\".*canary.*\"}[1m])) by (le)",
              "format": "heatmap",
              "interval": "1m",
              "intervalFactor": 10,
              "legendFormat": "{{`{{le}}`}}",
              "refId": "A"
            }
          ],
          "title": "Canary Authorize (oauth) requests per second heatmap (by response time bucket in seconds)",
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
              "fill": "#FF9830",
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
              "show": false
            },
            "showValue": "never",
            "tooltip": {
              "mode": "single",
              "yHistogram": false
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
            "h": 8,
            "w": 12,
            "x": 0,
            "y": 66
          },
          "id": 63,
          "links": [],
          "targets": [
            {
              "exemplar": true,
              "expr": "sum(rate(apisonator_listener_response_times_seconds_bucket{namespace=\"$namespace\",request_type=\"authrep_oauth\",pod=~\".*canary.*\"}[1m])) by (le)",
              "format": "heatmap",
              "interval": "1m",
              "intervalFactor": 10,
              "legendFormat": "{{`{{le}}`}}",
              "refId": "A"
            }
          ],
          "title": "Canary Authrep (oauth) requests per second heatmap (by response time bucket in seconds)",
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
              "fill": "#B877D9",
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
              "show": false
            },
            "showValue": "never",
            "tooltip": {
              "mode": "single",
              "yHistogram": false
            },
            "exemplars": {
              "color": "rgba(255,0,255,0.7)"
            }
          },
          "pluginVersion": "12.3.0"
        }
      ],
      "title": "Canary - Listeners (collapsed: queried only when expanded)",
      "type": "row"
    },
    {
      "collapsed": false,
      "datasource": null,
      "gridPos": {
        "h": 1,
        "w": 24,
        "x": 0,
        "y": 50
      },
      "id": 66,
      "panels": [],
      "title": "Listeners Internal API",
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
        "y": 51
      },
      "id": 67,
      "links": [],
      "targets": [
        {
          "exemplar": true,
          "expr": "sum(rate(apisonator_listener_internal_api_response_codes{namespace=\"$namespace\",pod!~\".*canary.*\"}[1m])) by (request_type)",
          "format": "time_series",
          "interval": "1m",
          "intervalFactor": 10,
          "legendFormat": "{{`{{request_type}}`}}",
          "refId": "A"
        },
        {
          "exemplar": true,
          "expr": "sum(rate(apisonator_listener_internal_api_response_codes{namespace=\"$namespace\",pod=~\".*canary.*\"}[1m])) by (request_type)",
          "hide": false,
          "interval": "1m",
          "intervalFactor": 10,
          "legendFormat": "{{`{{request_type}}`}}-canary",
          "refId": "B"
        }
      ],
      "title": "Total listener Internal API requests per second (by request type)",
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
        "h": 8,
        "w": 12,
        "x": 12,
        "y": 51
      },
      "id": 68,
      "links": [],
      "targets": [
        {
          "exemplar": true,
          "expr": "sum(rate(apisonator_listener_internal_api_response_codes{namespace=\"$namespace\",pod!~\".*canary.*\"}[1m])) by (resp_code)",
          "format": "time_series",
          "interval": "1m",
          "intervalFactor": 10,
          "legendFormat": "{{`{{resp_code}}`}}",
          "refId": "A"
        },
        {
          "exemplar": true,
          "expr": "sum(rate(apisonator_listener_internal_api_response_codes{namespace=\"$namespace\",pod=~\".*canary.*\"}[1m])) by (resp_code)",
          "hide": false,
          "interval": "1m",
          "intervalFactor": 10,
          "legendFormat": "{{`{{resp_code}}`}}-canary",
          "refId": "B"
        }
      ],
      "title": "Total listener Internal API requests per second (by response code)",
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
      "description": "",
      "gridPos": {
        "h": 8,
        "w": 24,
        "x": 0,
        "y": 59
      },
      "id": 69,
      "links": [],
      "targets": [
        {
          "exemplar": true,
          "expr": "sum(rate(apisonator_listener_internal_api_response_times_seconds_bucket{namespace=\"$namespace\",request_type=\"alerts\",pod!~\".*canary.*\"}[1m])) by (le)",
          "format": "heatmap",
          "interval": "1m",
          "intervalFactor": 10,
          "legendFormat": "{{`{{le}}`}}",
          "refId": "A"
        }
      ],
      "title": "Alerts requests per second heatmap (by response time bucket in seconds)",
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
          "show": false
        },
        "showValue": "never",
        "tooltip": {
          "mode": "single",
          "yHistogram": false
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
      "description": "",
      "gridPos": {
        "h": 8,
        "w": 24,
        "x": 0,
        "y": 67
      },
      "id": 71,
      "links": [],
      "targets": [
        {
          "exemplar": true,
          "expr": "sum(rate(apisonator_listener_internal_api_response_times_seconds_bucket{namespace=\"$namespace\",request_type=\"application_keys\",pod!~\".*canary.*\"}[1m])) by (le)",
          "format": "heatmap",
          "interval": "1m",
          "intervalFactor": 10,
          "legendFormat": "{{`{{le}}`}}",
          "refId": "A"
        }
      ],
      "title": "Application Keys requests per second heatmap (by response time bucket in seconds)",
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
          "show": false
        },
        "showValue": "never",
        "tooltip": {
          "mode": "single",
          "yHistogram": false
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
      "description": "",
      "gridPos": {
        "h": 8,
        "w": 24,
        "x": 0,
        "y": 75
      },
      "id": 73,
      "links": [],
      "targets": [
        {
          "exemplar": true,
          "expr": "sum(rate(apisonator_listener_internal_api_response_times_seconds_bucket{namespace=\"$namespace\",request_type=\"application_referrer_filters\",pod!~\".*canary.*\"}[1m])) by (le)",
          "format": "heatmap",
          "interval": "1m",
          "intervalFactor": 10,
          "legendFormat": "{{`{{le}}`}}",
          "refId": "A"
        }
      ],
      "title": "Referrer Filters requests per second heatmap (by response time bucket in seconds)",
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
          "show": false
        },
        "showValue": "never",
        "tooltip": {
          "mode": "single",
          "yHistogram": false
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
      "description": "",
      "gridPos": {
        "h": 8,
        "w": 24,
        "x": 0,
        "y": 83
      },
      "id": 75,
      "links": [],
      "targets": [
        {
          "exemplar": true,
          "expr": "sum(rate(apisonator_listener_internal_api_response_times_seconds_bucket{namespace=\"$namespace\",request_type=\"applications\",pod!~\".*canary.*\"}[1m])) by (le)",
          "format": "heatmap",
          "interval": "1m",
          "intervalFactor": 10,
          "legendFormat": "{{`{{le}}`}}",
          "refId": "A"
        }
      ],
      "title": "Applications requests per second heatmap (by response time bucket in seconds)",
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
          "show": false
        },
        "showValue": "never",
        "tooltip": {
          "mode": "single",
          "yHistogram": false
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
      "description": "",
      "gridPos": {
        "h": 8,
        "w": 24,
        "x": 0,
        "y": 91
      },
      "id": 77,
      "links": [],
      "targets": [
        {
          "exemplar": true,
          "expr": "sum(rate(apisonator_listener_internal_api_response_times_seconds_bucket{namespace=\"$namespace\",request_type=\"errors\",pod!~\".*canary.*\"}[1m])) by (le)",
          "format": "heatmap",
          "interval": "1m",
          "intervalFactor": 10,
          "legendFormat": "{{`{{le}}`}}",
          "refId": "A"
        }
      ],
      "title": "Integration Errors API requests per second heatmap (by response time bucket in seconds)",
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
          "show": false
        },
        "showValue": "never",
        "tooltip": {
          "mode": "single",
          "yHistogram": false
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
      "description": "",
      "gridPos": {
        "h": 8,
        "w": 24,
        "x": 0,
        "y": 99
      },
      "id": 79,
      "links": [],
      "targets": [
        {
          "exemplar": true,
          "expr": "sum(rate(apisonator_listener_internal_api_response_times_seconds_bucket{namespace=\"$namespace\",request_type=\"events\",pod!~\".*canary.*\"}[1m])) by (le)",
          "format": "heatmap",
          "interval": "1m",
          "intervalFactor": 10,
          "legendFormat": "{{`{{le}}`}}",
          "refId": "A"
        }
      ],
      "title": "Events requests per second heatmap (by response time bucket in seconds)",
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
          "show": false
        },
        "showValue": "never",
        "tooltip": {
          "mode": "single",
          "yHistogram": false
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
      "description": "",
      "gridPos": {
        "h": 8,
        "w": 24,
        "x": 0,
        "y": 107
      },
      "id": 81,
      "links": [],
      "targets": [
        {
          "exemplar": true,
          "expr": "sum(rate(apisonator_listener_internal_api_response_times_seconds_bucket{namespace=\"$namespace\",request_type=\"metrics\",pod!~\".*canary.*\"}[1m])) by (le)",
          "format": "heatmap",
          "interval": "1m",
          "intervalFactor": 10,
          "legendFormat": "{{`{{le}}`}}",
          "refId": "A"
        }
      ],
      "title": "Metrics requests per second heatmap (by response time bucket in seconds)",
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
          "show": false
        },
        "showValue": "never",
        "tooltip": {
          "mode": "single",
          "yHistogram": false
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
      "description": "",
      "gridPos": {
        "h": 8,
        "w": 24,
        "x": 0,
        "y": 115
      },
      "id": 83,
      "links": [],
      "targets": [
        {
          "exemplar": true,
          "expr": "sum(rate(apisonator_listener_internal_api_response_times_seconds_bucket{namespace=\"$namespace\",request_type=\"service_tokens\",pod!~\".*canary.*\"}[1m])) by (le)",
          "format": "heatmap",
          "interval": "1m",
          "intervalFactor": 10,
          "legendFormat": "{{`{{le}}`}}",
          "refId": "A"
        }
      ],
      "title": "Service Tokens requests per second heatmap (by response time bucket in seconds)",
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
          "show": false
        },
        "showValue": "never",
        "tooltip": {
          "mode": "single",
          "yHistogram": false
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
      "description": "",
      "gridPos": {
        "h": 8,
        "w": 24,
        "x": 0,
        "y": 123
      },
      "id": 85,
      "links": [],
      "targets": [
        {
          "exemplar": true,
          "expr": "sum(rate(apisonator_listener_internal_api_response_times_seconds_bucket{namespace=\"$namespace\",request_type=\"services\",pod!~\".*canary.*\"}[1m])) by (le)",
          "format": "heatmap",
          "interval": "1m",
          "intervalFactor": 10,
          "legendFormat": "{{`{{le}}`}}",
          "refId": "A"
        }
      ],
      "title": "Services requests per second heatmap (by response time bucket in seconds)",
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
          "show": false
        },
        "showValue": "never",
        "tooltip": {
          "mode": "single",
          "yHistogram": false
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
      "description": "",
      "gridPos": {
        "h": 8,
        "w": 24,
        "x": 0,
        "y": 131
      },
      "id": 87,
      "links": [],
      "targets": [
        {
          "exemplar": true,
          "expr": "sum(rate(apisonator_listener_internal_api_response_times_seconds_bucket{namespace=\"$namespace\",request_type=\"stats\",pod!~\".*canary.*\"}[1m])) by (le)",
          "format": "heatmap",
          "interval": "1m",
          "intervalFactor": 10,
          "legendFormat": "{{`{{le}}`}}",
          "refId": "A"
        }
      ],
      "title": "Stats requests per second heatmap (by response time bucket in seconds)",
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
          "show": false
        },
        "showValue": "never",
        "tooltip": {
          "mode": "single",
          "yHistogram": false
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
      "description": "",
      "gridPos": {
        "h": 8,
        "w": 24,
        "x": 0,
        "y": 139
      },
      "id": 89,
      "links": [],
      "targets": [
        {
          "exemplar": true,
          "expr": "sum(rate(apisonator_listener_internal_api_response_times_seconds_bucket{namespace=\"$namespace\",request_type=\"usage_limits\",pod!~\".*canary.*\"}[1m])) by (le)",
          "format": "heatmap",
          "interval": "1m",
          "intervalFactor": 10,
          "legendFormat": "{{`{{le}}`}}",
          "refId": "A"
        }
      ],
      "title": "Usage Limits requests per second heatmap (by response time bucket in seconds)",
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
          "show": false
        },
        "showValue": "never",
        "tooltip": {
          "mode": "single",
          "yHistogram": false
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
      "description": "",
      "gridPos": {
        "h": 8,
        "w": 24,
        "x": 0,
        "y": 147
      },
      "id": 91,
      "links": [],
      "targets": [
        {
          "exemplar": true,
          "expr": "sum(rate(apisonator_listener_internal_api_response_times_seconds_bucket{namespace=\"$namespace\",request_type=\"utilization\",pod!~\".*canary.*\"}[1m])) by (le)",
          "format": "heatmap",
          "interval": "1m",
          "intervalFactor": 10,
          "legendFormat": "{{`{{le}}`}}",
          "refId": "A"
        }
      ],
      "title": "Utilization requests per second heatmap (by response time bucket in seconds)",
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
          "show": false
        },
        "showValue": "never",
        "tooltip": {
          "mode": "single",
          "yHistogram": false
        },
        "exemplars": {
          "color": "rgba(255,0,255,0.7)"
        }
      },
      "pluginVersion": "12.3.0"
    },
    {
      "collapsed": true,
      "gridPos": {
        "h": 1,
        "w": 24,
        "x": 0,
        "y": 155
      },
      "id": 94,
      "panels": [
        {
          "datasource": {
            "type": "prometheus",
            "uid": "${datasource}"
          },
          "gridPos": {
            "h": 8,
            "w": 12,
            "x": 0,
            "y": 156
          },
          "id": 70,
          "links": [],
          "targets": [
            {
              "exemplar": true,
              "expr": "sum(rate(apisonator_listener_internal_api_response_times_seconds_bucket{namespace=\"$namespace\",request_type=\"alerts\",pod=~\".*canary.*\"}[1m])) by (le)",
              "format": "heatmap",
              "interval": "1m",
              "intervalFactor": 10,
              "legendFormat": "{{`{{le}}`}}",
              "refId": "A"
            }
          ],
          "title": "Canary Alerts requests per second heatmap (by response time bucket in seconds)",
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
              "show": false
            },
            "showValue": "never",
            "tooltip": {
              "mode": "single",
              "yHistogram": false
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
            "h": 8,
            "w": 12,
            "x": 12,
            "y": 156
          },
          "id": 72,
          "links": [],
          "targets": [
            {
              "exemplar": true,
              "expr": "sum(rate(apisonator_listener_internal_api_response_times_seconds_bucket{namespace=\"$namespace\",request_type=\"application_keys\",pod=~\".*canary.*\"}[1m])) by (le)",
              "format": "heatmap",
              "interval": "1m",
              "intervalFactor": 10,
              "legendFormat": "{{`{{le}}`}}",
              "refId": "A"
            }
          ],
          "title": "Canary Application Keys requests per second heatmap (by response time bucket in seconds)",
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
              "show": false
            },
            "showValue": "never",
            "tooltip": {
              "mode": "single",
              "yHistogram": false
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
            "h": 8,
            "w": 12,
            "x": 0,
            "y": 164
          },
          "id": 74,
          "links": [],
          "targets": [
            {
              "exemplar": true,
              "expr": "sum(rate(apisonator_listener_internal_api_response_times_seconds_bucket{namespace=\"$namespace\",request_type=\"application_referrer_filters\",pod=~\".*canary.*\"}[1m])) by (le)",
              "format": "heatmap",
              "interval": "1m",
              "intervalFactor": 10,
              "legendFormat": "{{`{{le}}`}}",
              "refId": "A"
            }
          ],
          "title": "Canary Referrer Filters requests per second heatmap (by response time bucket in seconds)",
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
              "show": false
            },
            "showValue": "never",
            "tooltip": {
              "mode": "single",
              "yHistogram": false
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
            "h": 8,
            "w": 12,
            "x": 12,
            "y": 164
          },
          "id": 76,
          "links": [],
          "targets": [
            {
              "exemplar": true,
              "expr": "sum(rate(apisonator_listener_internal_api_response_times_seconds_bucket{namespace=\"$namespace\",request_type=\"applications\",pod=~\".*canary.*\"}[1m])) by (le)",
              "format": "heatmap",
              "interval": "1m",
              "intervalFactor": 10,
              "legendFormat": "{{`{{le}}`}}",
              "refId": "A"
            }
          ],
          "title": "Canary Applications requests per second heatmap (by response time bucket in seconds)",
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
              "show": false
            },
            "showValue": "never",
            "tooltip": {
              "mode": "single",
              "yHistogram": false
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
            "h": 8,
            "w": 12,
            "x": 0,
            "y": 172
          },
          "id": 78,
          "links": [],
          "targets": [
            {
              "exemplar": true,
              "expr": "sum(rate(apisonator_listener_internal_api_response_times_seconds_bucket{namespace=\"$namespace\",request_type=\"errors\",pod=~\".*canary.*\"}[1m])) by (le)",
              "format": "heatmap",
              "interval": "1m",
              "intervalFactor": 10,
              "legendFormat": "{{`{{le}}`}}",
              "refId": "A"
            }
          ],
          "title": "Canary Integration Errors API requests per second heatmap (by response time bucket in seconds)",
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
              "show": false
            },
            "showValue": "never",
            "tooltip": {
              "mode": "single",
              "yHistogram": false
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
            "h": 8,
            "w": 12,
            "x": 12,
            "y": 172
          },
          "id": 80,
          "links": [],
          "targets": [
            {
              "exemplar": true,
              "expr": "sum(rate(apisonator_listener_internal_api_response_times_seconds_bucket{namespace=\"$namespace\",request_type=\"events\",pod=~\".*canary.*\"}[1m])) by (le)",
              "format": "heatmap",
              "interval": "1m",
              "intervalFactor": 10,
              "legendFormat": "{{`{{le}}`}}",
              "refId": "A"
            }
          ],
          "title": "Canary Events requests per second heatmap (by response time bucket in seconds)",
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
              "show": false
            },
            "showValue": "never",
            "tooltip": {
              "mode": "single",
              "yHistogram": false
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
          "description": "",
          "gridPos": {
            "h": 8,
            "w": 12,
            "x": 0,
            "y": 180
          },
          "id": 82,
          "links": [],
          "targets": [
            {
              "exemplar": true,
              "expr": "sum(rate(apisonator_listener_internal_api_response_times_seconds_bucket{namespace=\"$namespace\",request_type=\"metrics\",pod=~\".*canary.*\"}[1m])) by (le)",
              "format": "heatmap",
              "interval": "1m",
              "intervalFactor": 10,
              "legendFormat": "{{`{{le}}`}}",
              "refId": "A"
            }
          ],
          "title": "Canary Metrics requests per second heatmap (by response time bucket in seconds)",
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
              "show": false
            },
            "showValue": "never",
            "tooltip": {
              "mode": "single",
              "yHistogram": false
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
          "description": "",
          "gridPos": {
            "h": 8,
            "w": 12,
            "x": 12,
            "y": 180
          },
          "id": 84,
          "links": [],
          "targets": [
            {
              "exemplar": true,
              "expr": "sum(rate(apisonator_listener_internal_api_response_times_seconds_bucket{namespace=\"$namespace\",request_type=\"service_tokens\",pod=~\".*canary.*\"}[1m])) by (le)",
              "format": "heatmap",
              "interval": "1m",
              "intervalFactor": 10,
              "legendFormat": "{{`{{le}}`}}",
              "refId": "A"
            }
          ],
          "title": "Canary Service Tokens requests per second heatmap (by response time bucket in seconds)",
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
              "show": false
            },
            "showValue": "never",
            "tooltip": {
              "mode": "single",
              "yHistogram": false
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
          "description": "",
          "gridPos": {
            "h": 8,
            "w": 12,
            "x": 0,
            "y": 188
          },
          "id": 86,
          "links": [],
          "targets": [
            {
              "expr": "sum(rate(apisonator_listener_internal_api_response_times_seconds_bucket{namespace=\"$namespace\",request_type=\"services\",pod=~\".*canary.*\"}[1m])) by (le)",
              "format": "heatmap",
              "interval": "1m",
              "intervalFactor": 10,
              "legendFormat": "{{`{{le}}`}}",
              "refId": "A"
            }
          ],
          "title": "Canary Services requests per second heatmap (by response time bucket in seconds)",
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
              "show": false
            },
            "showValue": "never",
            "tooltip": {
              "mode": "single",
              "yHistogram": false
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
          "description": "",
          "gridPos": {
            "h": 8,
            "w": 12,
            "x": 12,
            "y": 188
          },
          "id": 88,
          "links": [],
          "targets": [
            {
              "exemplar": true,
              "expr": "sum(rate(apisonator_listener_internal_api_response_times_seconds_bucket{namespace=\"$namespace\",request_type=\"stats\",pod=~\".*canary.*\"}[1m])) by (le)",
              "format": "heatmap",
              "interval": "1m",
              "intervalFactor": 10,
              "legendFormat": "{{`{{le}}`}}",
              "refId": "A"
            }
          ],
          "title": "Canary Stats requests per second heatmap (by response time bucket in seconds)",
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
              "show": false
            },
            "showValue": "never",
            "tooltip": {
              "mode": "single",
              "yHistogram": false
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
          "description": "",
          "gridPos": {
            "h": 8,
            "w": 12,
            "x": 0,
            "y": 196
          },
          "id": 90,
          "links": [],
          "targets": [
            {
              "exemplar": true,
              "expr": "sum(rate(apisonator_listener_internal_api_response_times_seconds_bucket{namespace=\"$namespace\",request_type=\"usage_limits\",pod=~\".*canary.*\"}[1m])) by (le)",
              "format": "heatmap",
              "interval": "1m",
              "intervalFactor": 10,
              "legendFormat": "{{`{{le}}`}}",
              "refId": "A"
            }
          ],
          "title": "Canary Usage Limits requests per second heatmap (by response time bucket in seconds)",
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
              "show": false
            },
            "showValue": "never",
            "tooltip": {
              "mode": "single",
              "yHistogram": false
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
          "description": "",
          "gridPos": {
            "h": 8,
            "w": 12,
            "x": 12,
            "y": 196
          },
          "id": 92,
          "links": [],
          "targets": [
            {
              "exemplar": true,
              "expr": "sum(rate(apisonator_listener_internal_api_response_times_seconds_bucket{namespace=\"$namespace\",request_type=\"utilization\",pod=~\".*canary.*\"}[1m])) by (le)",
              "format": "heatmap",
              "interval": "1m",
              "intervalFactor": 10,
              "legendFormat": "{{`{{le}}`}}",
              "refId": "A"
            }
          ],
          "title": "Canary Utilization requests per second heatmap (by response time bucket in seconds)",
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
              "show": false
            },
            "showValue": "never",
            "tooltip": {
              "mode": "single",
              "yHistogram": false
            },
            "exemplars": {
              "color": "rgba(255,0,255,0.7)"
            }
          },
          "pluginVersion": "12.3.0"
        }
      ],
      "title": "Canary - Listeners Internal API (collapsed: queried only when expanded)",
      "type": "row"
    },
    {
      "collapsed": false,
      "datasource": null,
      "gridPos": {
        "h": 1,
        "w": 24,
        "x": 0,
        "y": 156
      },
      "id": 52,
      "panels": [],
      "title": "Workers",
      "type": "row"
    },
    {
      "datasource": {
        "type": "prometheus",
        "uid": "${datasource}"
      },
      "gridPos": {
        "h": 8,
        "w": 24,
        "x": 0,
        "y": 157
      },
      "id": 49,
      "links": [],
      "targets": [
        {
          "exemplar": true,
          "expr": "sum(rate(apisonator_worker_job_count{namespace=\"$namespace\",pod!~\".*canary.*\"} [1m])) by (type)",
          "format": "time_series",
          "interval": "1m",
          "intervalFactor": 10,
          "legendFormat": "{{`{{type}}`}}",
          "refId": "A"
        },
        {
          "exemplar": true,
          "expr": "sum(rate(apisonator_worker_job_count{namespace=\"$namespace\",pod=~\".*canary.*\"} [1m])) by (type)",
          "hide": false,
          "interval": "1m",
          "intervalFactor": 10,
          "legendFormat": "{{`{{type}}`}}-canary",
          "refId": "B"
        }
      ],
      "title": "Total jobs per second (by job type)",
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
          "unit": "ops",
          "decimals": 0,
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
        "h": 8,
        "w": 24,
        "x": 0,
        "y": 165
      },
      "id": 54,
      "links": [],
      "targets": [
        {
          "exemplar": true,
          "expr": "sum(rate(apisonator_worker_job_runtime_seconds_bucket{namespace=\"$namespace\",type=\"ReportJob\",pod!~\".*canary.*\"}[1m])) by (le)",
          "format": "heatmap",
          "interval": "1m",
          "intervalFactor": 10,
          "legendFormat": "{{`{{le}}`}}",
          "refId": "A"
        }
      ],
      "title": "Report jobs per second heatmap (by runtime bucket in seconds)",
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
          "fill": "#5794F2",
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
          "show": false
        },
        "showValue": "never",
        "tooltip": {
          "mode": "single",
          "yHistogram": false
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
        "h": 8,
        "w": 24,
        "x": 0,
        "y": 173
      },
      "id": 56,
      "links": [],
      "targets": [
        {
          "exemplar": true,
          "expr": "sum(rate(apisonator_worker_job_runtime_seconds_bucket{namespace=\"$namespace\",type=\"NotifyJob\",pod!~\".*canary.*\"}[1m])) by (le)",
          "format": "heatmap",
          "interval": "1m",
          "intervalFactor": 10,
          "legendFormat": "{{`{{le}}`}}",
          "refId": "A"
        }
      ],
      "title": "Notify jobs per second heatmap (by runtime bucket in seconds)",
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
          "fill": "#b4ff00",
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
          "show": false
        },
        "showValue": "never",
        "tooltip": {
          "mode": "single",
          "yHistogram": false
        },
        "exemplars": {
          "color": "rgba(255,0,255,0.7)"
        }
      },
      "pluginVersion": "12.3.0"
    },
    {
      "collapsed": true,
      "gridPos": {
        "h": 1,
        "w": 24,
        "x": 0,
        "y": 181
      },
      "id": 95,
      "panels": [
        {
          "datasource": {
            "type": "prometheus",
            "uid": "${datasource}"
          },
          "gridPos": {
            "h": 8,
            "w": 12,
            "x": 0,
            "y": 182
          },
          "id": 55,
          "links": [],
          "targets": [
            {
              "exemplar": true,
              "expr": "sum(rate(apisonator_worker_job_runtime_seconds_bucket{namespace=\"$namespace\",type=\"ReportJob\",pod=~\".*canary.*\"}[1m])) by (le)",
              "format": "heatmap",
              "interval": "1m",
              "intervalFactor": 10,
              "legendFormat": "{{`{{le}}`}}",
              "refId": "A"
            }
          ],
          "title": "Canary Report jobs per second heatmap (by runtime bucket in seconds)",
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
              "fill": "#5794F2",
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
              "show": false
            },
            "showValue": "never",
            "tooltip": {
              "mode": "single",
              "yHistogram": false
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
            "h": 8,
            "w": 12,
            "x": 12,
            "y": 182
          },
          "id": 57,
          "links": [],
          "targets": [
            {
              "exemplar": true,
              "expr": "sum(rate(apisonator_worker_job_runtime_seconds_bucket{namespace=\"$namespace\",type=\"NotifyJob\",pod=~\".*canary.*\"}[1m])) by (le)",
              "format": "heatmap",
              "interval": "1m",
              "intervalFactor": 10,
              "legendFormat": "{{`{{le}}`}}",
              "refId": "A"
            }
          ],
          "title": "Canary Notify jobs per second heatmap (by runtime bucket in seconds)",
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
              "fill": "#b4ff00",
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
              "show": false
            },
            "showValue": "never",
            "tooltip": {
              "mode": "single",
              "yHistogram": false
            },
            "exemplars": {
              "color": "rgba(255,0,255,0.7)"
            }
          },
          "pluginVersion": "12.3.0"
        }
      ],
      "title": "Canary - Workers (collapsed: queried only when expanded)",
      "type": "row"
    },
    {
      "collapsed": false,
      "datasource": null,
      "gridPos": {
        "h": 1,
        "w": 24,
        "x": 0,
        "y": 182
      },
      "id": 13,
      "panels": [],
      "repeat": "deployment",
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
        "y": 183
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
        "y": 183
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
        "y": 183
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
        "y": 183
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
        "y": 186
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
        "y": 193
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
        "y": 199
      },
      "id": 4,
      "panels": [],
      "repeat": "deployment",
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
        "y": 200
      },
      "id": 64,
      "links": [],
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
        "y": 207
      },
      "id": 5,
      "panels": [],
      "repeat": "deployment",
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
        "y": 208
      },
      "id": 1,
      "links": [],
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
        "y": 215
      },
      "id": 6,
      "panels": [],
      "repeat": "deployment",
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
        "y": 216
      },
      "id": 2,
      "links": [],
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
        "y": 223
      },
      "id": 7,
      "panels": [],
      "repeat": "deployment",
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
        "y": 224
      },
      "id": 3,
      "links": [],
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
        "y": 231
      },
      "id": 15,
      "panels": [],
      "repeat": "deployment",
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
        "y": 232
      },
      "id": 17,
      "links": [],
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
        "y": 238
      },
      "id": 18,
      "links": [],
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
    "backend"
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
          "tags": [],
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
        "definition": "label_values(kube_pod_info{namespace='$namespace',pod=~'backend-.*'}, pod)",
        "description": null,
        "error": null,
        "hide": 0,
        "includeAll": true,
        "label": "deployment",
        "multi": false,
        "name": "deployment",
        "options": [],
        "query": {
          "query": "label_values(kube_pod_info{namespace='$namespace',pod=~'backend-.*'}, pod)",
          "refId": "StandardVariableQuery"
        },
        "refresh": 1,
        "regex": "/(.*)-[a-z0-9]+-[a-z0-9]+/",
        "skipUrlSync": false,
        "sort": 1,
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
  "title": "3scale Backend"
}