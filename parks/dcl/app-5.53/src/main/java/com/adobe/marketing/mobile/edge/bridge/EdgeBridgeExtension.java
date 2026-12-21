package com.adobe.marketing.mobile.edge.bridge;

import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.EventSource;
import com.adobe.marketing.mobile.EventType;
import com.adobe.marketing.mobile.Extension;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.ExtensionEventListener;
import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.CloneFailedException;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.EventDataUtils;
import com.adobe.marketing.mobile.util.MapUtils;
import com.adobe.marketing.mobile.util.StringUtils;
import com.adobe.marketing.mobile.util.TimeUtils;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class EdgeBridgeExtension extends Extension {
    private static final String LOG_SOURCE = "EdgeBridgeExtension";

    protected EdgeBridgeExtension(ExtensionApi extensionApi) {
        super(extensionApi);
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String getName() {
        return "com.adobe.edge.bridge";
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String getFriendlyName() {
        return "Edge Bridge";
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String getVersion() {
        return "3.0.1";
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected void onRegistered() {
        getApi().registerEventListener(EventType.GENERIC_TRACK, EventSource.REQUEST_CONTENT, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.edge.bridge.EdgeBridgeExtension$$ExternalSyntheticLambda0
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.handleTrackRequest(event);
            }
        });
        getApi().registerEventListener(EventType.RULES_ENGINE, EventSource.RESPONSE_CONTENT, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.edge.bridge.EdgeBridgeExtension$$ExternalSyntheticLambda1
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.handleRulesEngineResponse(event);
            }
        });
    }

    void handleTrackRequest(Event event) {
        Map<String, Object> eventData = event.getEventData();
        if (MapUtils.isNullOrEmpty(eventData)) {
            Log.trace("EdgeBridge", LOG_SOURCE, "Unable to handle track request event with id '%s': event data is missing or empty.", event.getUniqueIdentifier());
        } else {
            dispatchTrackRequest(eventData, event);
        }
    }

    void handleRulesEngineResponse(Event event) {
        Map<String, Object> eventData = event.getEventData();
        if (MapUtils.isNullOrEmpty(eventData)) {
            Log.trace("EdgeBridge", LOG_SOURCE, "Ignoring Rules Engine response event with id '%s': event data is missing or empty.", event.getUniqueIdentifier());
            return;
        }
        Map mapOptTypedMap = DataReader.optTypedMap(Object.class, eventData, "triggeredconsequence", (Map) null);
        if (MapUtils.isNullOrEmpty(mapOptTypedMap)) {
            Log.trace("EdgeBridge", LOG_SOURCE, "Ignoring Rule Engine response event with id '%s': consequence data is invalid or empty.", event.getUniqueIdentifier());
            return;
        }
        if (AnalyticsConstants.EventDataKeys.Analytics.RULES_CONSEQUENCE_TYPE_TRACK.equals(DataReader.optString(mapOptTypedMap, "type", (String) null))) {
            if (StringUtils.isNullOrEmpty(DataReader.optString(mapOptTypedMap, "id", (String) null))) {
                Log.trace("EdgeBridge", LOG_SOURCE, "Ignoring Rule Engine response event with id '%s': consequence id is invalid or empty.", event.getUniqueIdentifier());
                return;
            }
            Map<String, Object> mapOptTypedMap2 = DataReader.optTypedMap(Object.class, mapOptTypedMap, "detail", (Map) null);
            if (MapUtils.isNullOrEmpty(mapOptTypedMap2)) {
                Log.trace("EdgeBridge", LOG_SOURCE, "Ignoring Rule Engine response event with id '%s': consequence detail is invalid or empty.", event.getUniqueIdentifier());
            } else {
                dispatchTrackRequest(mapOptTypedMap2, event);
            }
        }
    }

    private void dispatchTrackRequest(Map<String, Object> map, Event event) {
        Map<String, Object> data = formatData(map);
        if (data == null) {
            Log.warning("EdgeBridge", LOG_SOURCE, "Event '" + event.getUniqueIdentifier() + "' did not contain any mappable data. Experience event not dispatched.", new Object[0]);
            return;
        }
        HashMap map2 = new HashMap();
        map2.put("eventType", "analytics.track");
        map2.put(AssuranceConstants.AssuranceEventKeys.TIMESTAMP, TimeUtils.getISO8601UTCDateWithMilliseconds(new Date(event.getTimestamp())));
        HashMap map3 = new HashMap();
        map3.put("xdm", map2);
        map3.put("data", data);
        getApi().dispatch(new Event.Builder("Edge Bridge Request", EventType.EDGE, EventSource.REQUEST_CONTENT).chainToParentEvent(event).setEventData(map3).build());
    }

    Map<String, Object> formatData(Map<String, Object> map) {
        boolean z;
        boolean z2;
        try {
            Map<String, Object> mapClone = EventDataUtils.clone(map);
            if (MapUtils.isNullOrEmpty(mapClone)) {
                return null;
            }
            HashMap map2 = new HashMap();
            Map<String, Object> mapOptTypedMap = DataReader.optTypedMap(Object.class, mapClone, "contextdata", (Map) null);
            mapClone.remove("contextdata");
            String strOptString = DataReader.optString(mapClone, "action", (String) null);
            mapClone.remove("action");
            String strOptString2 = DataReader.optString(mapClone, "state", (String) null);
            mapClone.remove("state");
            boolean zIsNullOrEmpty = StringUtils.isNullOrEmpty(strOptString);
            boolean zIsNullOrEmpty2 = StringUtils.isNullOrEmpty(strOptString2);
            if (MapUtils.isNullOrEmpty(mapClone) && MapUtils.isNullOrEmpty(mapOptTypedMap) && zIsNullOrEmpty && zIsNullOrEmpty2) {
                return null;
            }
            if (MapUtils.isNullOrEmpty(mapOptTypedMap)) {
                z = zIsNullOrEmpty;
                z2 = zIsNullOrEmpty2;
            } else {
                Map<String, String> mapCleanContextData = cleanContextData(mapOptTypedMap);
                HashMap map3 = new HashMap();
                HashMap map4 = new HashMap();
                Iterator<Map.Entry<String, String>> it = mapCleanContextData.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry<String, String> next = it.next();
                    String key = next.getKey();
                    String value = next.getValue();
                    it = it;
                    zIsNullOrEmpty = zIsNullOrEmpty;
                    if (StringUtils.isNullOrEmpty(key)) {
                        Log.debug("EdgeBridge", LOG_SOURCE, "formatData - Dropping Key(" + key + ") with Value(" + ((Object) value) + "). Key must be a non-empty String.", new Object[0]);
                    } else {
                        if (key.startsWith(AnalyticsConstants.VAR_ESCAPE_PREFIX)) {
                            String strSubstring = key.substring(2);
                            if (StringUtils.isNullOrEmpty(strSubstring)) {
                                Log.debug("EdgeBridge", LOG_SOURCE, "formatData - Dropping Key(" + key + " -> " + strSubstring + ") with Value(" + ((Object) value) + "). Key must be a non-empty String.", new Object[0]);
                            } else {
                                map3.put(strSubstring, value);
                            }
                        } else {
                            map4.put(key, value);
                        }
                        zIsNullOrEmpty2 = zIsNullOrEmpty2;
                    }
                }
                z = zIsNullOrEmpty;
                z2 = zIsNullOrEmpty2;
                if (!map3.isEmpty()) {
                    map2.putAll(map3);
                }
                if (!map4.isEmpty()) {
                    map2.put("contextData", map4);
                }
            }
            if (!z) {
                map2.put("linkName", strOptString);
                map2.put("linkType", "other");
            }
            if (!z2) {
                map2.put(AnalyticsConstants.ANALYTICS_REQUEST_PAGE_NAME_KEY, strOptString2);
            }
            if (!map2.isEmpty()) {
                addAnalyticsProperties(map2);
                HashMap map5 = new HashMap();
                map5.put("analytics", map2);
                mapClone.put("__adobe", map5);
            }
            return mapClone;
        } catch (CloneFailedException e) {
            Log.warning("EdgeBridge", LOG_SOURCE, "Failed to format data due to map clone failure: " + e.getMessage(), new Object[0]);
            return null;
        }
    }

    private Map<String, String> cleanContextData(Map<String, Object> map) {
        HashMap map2 = new HashMap();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            if (entry.getValue() instanceof String) {
                map2.put(entry.getKey(), (String) entry.getValue());
            }
        }
        return map2;
    }

    void addAnalyticsProperties(Map<String, Object> map) {
        map.put(AnalyticsConstants.ANALYTICS_REQUEST_CUSTOMER_PERSPECTIVE_KEY, EdgeBridgeProperties.getCustomerPerspective());
        String applicationIdentifier = EdgeBridgeProperties.getApplicationIdentifier();
        if (StringUtils.isNullOrEmpty(applicationIdentifier)) {
            return;
        }
        Map mapOptTypedMap = DataReader.optTypedMap(Object.class, map, "contextData", new HashMap());
        if (mapOptTypedMap.isEmpty()) {
            map.put("contextData", mapOptTypedMap);
        }
        mapOptTypedMap.put(AnalyticsConstants.ContextDataKeys.APPLICATION_IDENTIFIER, applicationIdentifier);
    }
}
