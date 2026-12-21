package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.AdobeError;
import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.EventSource;
import com.adobe.marketing.mobile.EventType;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.MessagingEdgeEventType;
import com.adobe.marketing.mobile.launch.rulesengine.LaunchRule;
import com.adobe.marketing.mobile.services.DeviceInforming;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.MapUtils;
import com.adobe.marketing.mobile.util.StringUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class InternalMessagingUtils {
    private static final String SELF_TAG = "InternalMessagingUtils";

    InternalMessagingUtils() {
    }

    static List<Proposition> getPropositionsFromPayloads(List<Map<String, Object>> list) {
        Proposition propositionFromEventData;
        ArrayList arrayList = new ArrayList();
        if (!MessagingUtils.isNullOrEmpty(list)) {
            for (Map<String, Object> map : list) {
                if (map != null && (propositionFromEventData = Proposition.fromEventData(map)) != null) {
                    arrayList.add(propositionFromEventData);
                }
            }
        }
        return arrayList;
    }

    static JSONObject getConsequenceDetails(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            if (getConsequence(jSONObject) == null) {
                return null;
            }
            return getConsequence(jSONObject).getJSONObject("detail");
        } catch (JSONException e) {
            Log.debug(MessagingConstants.LOG_TAG, "getConsequenceDetails", "Exception occurred retrieving consequence details: %s", e.getLocalizedMessage());
            return null;
        }
    }

    static JSONObject getConsequence(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            return jSONObject.getJSONArray("rules").getJSONObject(0).getJSONArray("consequences").getJSONObject(0);
        } catch (JSONException e) {
            Log.debug(MessagingConstants.LOG_TAG, "getConsequenceDetails", "Exception occurred retrieving rule consequence: %s", e.getLocalizedMessage());
            return null;
        }
    }

    static String getAssetCacheLocation() {
        File applicationCacheDir;
        DeviceInforming deviceInfoService = ServiceProvider.getInstance().getDeviceInfoService();
        if (deviceInfoService == null || (applicationCacheDir = deviceInfoService.getApplicationCacheDir()) == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(applicationCacheDir);
        String str = File.separator;
        sb.append(str);
        sb.append("messaging");
        sb.append(str);
        sb.append("images");
        return sb.toString();
    }

    static boolean isGenericIdentityRequestEvent(Event event) {
        return event != null && event.getEventData() != null && EventType.GENERIC_IDENTITY.equalsIgnoreCase(event.getType()) && EventSource.REQUEST_CONTENT.equalsIgnoreCase(event.getSource());
    }

    static boolean isMessagingRequestContentEvent(Event event) {
        return event != null && event.getEventData() != null && EventType.MESSAGING.equalsIgnoreCase(event.getType()) && EventSource.REQUEST_CONTENT.equalsIgnoreCase(event.getSource());
    }

    static boolean isRefreshMessagesEvent(Event event) {
        return isMessagingRequestContentEvent(event) && event.getEventData().containsKey("refreshmessages");
    }

    static boolean isEdgePersonalizationDecisionEvent(Event event) {
        return event != null && event.getEventData() != null && EventType.EDGE.equalsIgnoreCase(event.getType()) && "personalization:decisions".equalsIgnoreCase(event.getSource());
    }

    static boolean isPersonalizationRequestCompleteEvent(Event event) {
        return event != null && event.getEventData() != null && EventType.MESSAGING.equalsIgnoreCase(event.getType()) && EventSource.CONTENT_COMPLETE.equalsIgnoreCase(event.getSource());
    }

    static boolean isUpdatePropositionsEvent(Event event) {
        return event != null && event.getEventData() != null && EventType.MESSAGING.equalsIgnoreCase(event.getType()) && EventSource.REQUEST_CONTENT.equalsIgnoreCase(event.getSource()) && DataReader.optBoolean(event.getEventData(), "updatepropositions", false);
    }

    static boolean isGetPropositionsEvent(Event event) {
        return event != null && event.getEventData() != null && EventType.MESSAGING.equalsIgnoreCase(event.getType()) && EventSource.REQUEST_CONTENT.equalsIgnoreCase(event.getSource()) && DataReader.optBoolean(event.getEventData(), "getpropositions", false);
    }

    static boolean isTrackingPropositionsEvent(Event event) {
        return event != null && event.getEventData() != null && EventType.MESSAGING.equalsIgnoreCase(event.getType()) && EventSource.REQUEST_CONTENT.equalsIgnoreCase(event.getSource()) && DataReader.optBoolean(event.getEventData(), "trackpropositions", false);
    }

    static boolean isSchemaConsequence(Event event) {
        if (event == null || event.getEventData() == null) {
            return false;
        }
        Map mapOptTypedMap = DataReader.optTypedMap(Object.class, event.getEventData(), "triggeredconsequence", (Map) null);
        if (MapUtils.isNullOrEmpty(mapOptTypedMap)) {
            return false;
        }
        return DataReader.optString(mapOptTypedMap, "type", "").equals("schema");
    }

    static boolean isEventHistoryDisqualifyEvent(Event event) {
        return MessagingEdgeEventType.DISQUALIFY.getPropositionEventType().equalsIgnoreCase(DataReader.optString(DataReader.optTypedMap(Object.class, event.getEventData(), "iam", (Map) null), "eventType", ""));
    }

    static List<Surface> getSurfaces(Event event) {
        ArrayList arrayList = null;
        if (event != null && event.getEventData() != null) {
            List listOptTypedListOfMap = DataReader.optTypedListOfMap(Object.class, event.getEventData(), "surfaces", (List) null);
            if (MessagingUtils.isNullOrEmpty(listOptTypedListOfMap)) {
                Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Surface URI's were not found in the provided event.", new Object[0]);
                return null;
            }
            arrayList = new ArrayList();
            Iterator it = listOptTypedListOfMap.iterator();
            while (it.hasNext()) {
                arrayList.add(Surface.fromEventData((Map) it.next()));
            }
        }
        return arrayList;
    }

    static String getRequestEventId(Event event) {
        String parentID = event.getParentID();
        return StringUtils.isNullOrEmpty(parentID) ? DataReader.optString(event.getEventData(), "requestEventId", (String) null) : parentID;
    }

    static String getEndingEventId(Event event) {
        if (event == null || event.getEventData() == null) {
            return null;
        }
        return DataReader.optString(event.getEventData(), "endingEventId", (String) null);
    }

    static String getPropositionActivityId(Event event) {
        if (event == null || event.getEventData() == null) {
            return null;
        }
        return DataReader.optString(DataReader.optTypedMap(Object.class, event.getEventData(), "iam", new HashMap()), "id", (String) null);
    }

    static Event createErrorResponseEvent(Event event, AdobeError adobeError) {
        return new Event.Builder("Message propositions response", EventType.MESSAGING, EventSource.RESPONSE_CONTENT).inResponseToEvent(event).setEventData(new HashMap<String, Object>() { // from class: com.adobe.marketing.mobile.messaging.InternalMessagingUtils.1
            {
                put("responseerror", this.val$error.getErrorName());
            }
        }).build();
    }

    static void sendEvent(String str, String str2, String str3, Map<String, Object> map, String[] strArr, ExtensionApi extensionApi, Event event) {
        Event.Builder builder = new Event.Builder(str, str2, str3, strArr);
        builder.setEventData(map);
        if (event != null) {
            builder.chainToParentEvent(event);
        }
        extensionApi.dispatch(builder.build());
    }

    static void sendEvent(String str, String str2, String str3, Map<String, Object> map, ExtensionApi extensionApi, Event event) {
        sendEvent(str, str2, str3, map, null, extensionApi, event);
    }

    static void sendTrackingResponseEvent(PushTrackingStatus pushTrackingStatus, ExtensionApi extensionApi, Event event) {
        HashMap map = new HashMap();
        map.put("pushTrackingStatus", Integer.valueOf(pushTrackingStatus.getValue()));
        map.put("pushTrackingStatusMessage", pushTrackingStatus.getDescription());
        extensionApi.dispatch(new Event.Builder("Push tracking status event", EventType.MESSAGING, EventSource.RESPONSE_CONTENT).setEventData(map).inResponseToEvent(event).build());
    }

    static String getSharedStateEcid(Map<String, Object> map) {
        Map mapOptTypedMap = DataReader.optTypedMap(Object.class, map, "identityMap", (Map) null);
        if (MapUtils.isNullOrEmpty(mapOptTypedMap)) {
            return null;
        }
        List listOptTypedListOfMap = DataReader.optTypedListOfMap(Object.class, mapOptTypedMap, "ECID", (List) null);
        if (MessagingUtils.isNullOrEmpty(listOptTypedListOfMap)) {
            return null;
        }
        Map map2 = (Map) listOptTypedListOfMap.get(0);
        if (MapUtils.isNullOrEmpty(map2)) {
            return null;
        }
        return DataReader.optString(map2, "id", (String) null);
    }

    public static Map<Surface, List<LaunchRule>> updateRuleMapForSurface(Surface surface, List<LaunchRule> list, Map<Surface, List<LaunchRule>> map) {
        List listCreateMutableList;
        if (MessagingUtils.isNullOrEmpty(list)) {
            return map;
        }
        HashMap map2 = new HashMap(map);
        if (map2.get(surface) != null) {
            listCreateMutableList = (List) map2.get(surface);
        } else {
            listCreateMutableList = MessagingUtils.createMutableList((List) list);
        }
        if (map2.get(surface) != null) {
            listCreateMutableList.addAll(list);
        }
        map2.put(surface, listCreateMutableList);
        return map2;
    }
}
