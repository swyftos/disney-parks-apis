package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.AdobeError;
import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.EventSource;
import com.adobe.marketing.mobile.EventType;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.launch.rulesengine.LaunchRule;
import com.adobe.marketing.mobile.services.DeviceInforming;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.NamedCollection;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.MapUtils;
import com.adobe.marketing.mobile.util.StringUtils;
import com.disney.id.android.Guest;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class InternalMessagingUtils {
    private static final String SELF_TAG = "InternalMessagingUtils";
    private static long lastPushTokenSyncTimestamp;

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
        return applicationCacheDir + File.separator + "messaging" + File.separator + "images";
    }

    static boolean isGenericIdentityRequestEvent(Event event) {
        return event != null && event.getEventData() != null && EventType.GENERIC_IDENTITY.equalsIgnoreCase(event.getType()) && EventSource.REQUEST_CONTENT.equalsIgnoreCase(event.getSource());
    }

    static boolean isGenericIdentityResetEvent(Event event) {
        return event != null && EventType.GENERIC_IDENTITY.equalsIgnoreCase(event.getType()) && EventSource.REQUEST_RESET.equalsIgnoreCase(event.getSource());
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

    static boolean isPushNotificationReceivedEvent(Event event) {
        return event != null && event.getEventData() != null && EventType.MESSAGING.equalsIgnoreCase(event.getType()) && EventSource.REQUEST_CONTENT.equalsIgnoreCase(event.getSource()) && DataReader.optBoolean(event.getEventData(), "pushnotificationreceived", false);
    }

    static boolean isSchemaConsequence(Event event) {
        if (event == null || event.getEventData() == null) {
            return false;
        }
        Map mapOptTypedMap = DataReader.optTypedMap(Object.class, event.getEventData(), "triggeredconsequence", null);
        if (MapUtils.isNullOrEmpty(mapOptTypedMap)) {
            return false;
        }
        return DataReader.optString(mapOptTypedMap, "type", "").equals("schema");
    }

    static boolean isClearPersistedPropositionsEvent(Event event) {
        return event != null && event.getEventData() != null && EventType.MESSAGING.equalsIgnoreCase(event.getType()) && EventSource.REQUEST_CONTENT.equalsIgnoreCase(event.getSource()) && DataReader.optBoolean(event.getEventData(), "clearpersistedpropositions", false);
    }

    static boolean isEdgeErrorResponseEvent(Event event) {
        return event != null && event.getEventData() != null && EventType.EDGE.equalsIgnoreCase(event.getType()) && EventSource.ERROR_RESPONSE_CONTENT.equalsIgnoreCase(event.getSource());
    }

    static List<Surface> getSurfaces(Event event) {
        ArrayList arrayList = null;
        if (event != null && event.getEventData() != null) {
            List listOptTypedListOfMap = DataReader.optTypedListOfMap(Object.class, event.getEventData(), "surfaces", null);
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

    static Map<String, Object> getUpdatePropositionsXdm(Event event) {
        if (event == null || event.getEventData() == null) {
            return null;
        }
        return DataReader.optTypedMap(Object.class, event.getEventData(), "xdm", null);
    }

    static Map<String, Object> getUpdatePropositionsData(Event event) {
        if (event == null || event.getEventData() == null) {
            return null;
        }
        return DataReader.optTypedMap(Object.class, event.getEventData(), Guest.DATA, null);
    }

    static String getRequestEventId(Event event) {
        String parentID = event.getParentID();
        return StringUtils.isNullOrEmpty(parentID) ? DataReader.optString(event.getEventData(), "requestEventId", null) : parentID;
    }

    static String getEndingEventId(Event event) {
        if (event == null || event.getEventData() == null) {
            return null;
        }
        return DataReader.optString(event.getEventData(), "endingEventId", null);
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
        Map mapOptTypedMap = DataReader.optTypedMap(Object.class, map, "identityMap", null);
        if (MapUtils.isNullOrEmpty(mapOptTypedMap)) {
            return null;
        }
        List listOptTypedListOfMap = DataReader.optTypedListOfMap(Object.class, mapOptTypedMap, "ECID", null);
        if (MessagingUtils.isNullOrEmpty(listOptTypedListOfMap)) {
            return null;
        }
        Map map2 = (Map) listOptTypedListOfMap.get(0);
        if (MapUtils.isNullOrEmpty(map2)) {
            return null;
        }
        return DataReader.optString(map2, "id", null);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0056  */
    static boolean shouldSyncPushToken(Map<String, Object> map, String str, long j) {
        String str2;
        boolean z = false;
        if (StringUtils.isNullOrEmpty(str)) {
            Log.debug(MessagingConstants.LOG_TAG, "shouldSyncPushToken", "New push token is null or empty, push token will not be synced.", new Object[0]);
            return false;
        }
        boolean zOptBoolean = DataReader.optBoolean(map, "messaging.optimizePushSync", true);
        String pushTokenFromPersistence = getPushTokenFromPersistence();
        if (StringUtils.isNullOrEmpty(pushTokenFromPersistence) || !pushTokenFromPersistence.equals(str)) {
            Log.debug(MessagingConstants.LOG_TAG, "shouldSyncPushToken", "Push token is new or changed. The push token will be synced.", new Object[0]);
        } else {
            if (!zOptBoolean && isPushTokenSyncTimeoutExpired(j)) {
                Log.debug(MessagingConstants.LOG_TAG, "shouldSyncPushToken", "Push registration sync optimization is disabled. The push token will be synced.", new Object[0]);
            } else {
                if (zOptBoolean) {
                    str2 = "Push token sync optimization is enabled";
                } else {
                    str2 = "Push registration sync optimization is disabled but the sync is within the 1 second timeout";
                }
                Log.debug(MessagingConstants.LOG_TAG, "shouldSyncPushToken", "%s. The push token will not be synced.", str2);
            }
            if (z) {
                persistPushToken(str);
                lastPushTokenSyncTimestamp = j;
            }
            return z;
        }
        z = true;
        if (z) {
            persistPushToken(str);
            lastPushTokenSyncTimestamp = j;
        }
        return z;
    }

    private static boolean isPushTokenSyncTimeoutExpired(long j) {
        return j - lastPushTokenSyncTimestamp > 1000;
    }

    static void persistPushToken(String str) {
        NamedCollection namedCollection = getNamedCollection();
        if (str == null) {
            namedCollection.remove("pushidentifier");
        } else {
            namedCollection.setString("pushidentifier", str);
        }
    }

    private static NamedCollection getNamedCollection() {
        return ServiceProvider.getInstance().getDataStoreService().getNamedCollection("com.adobe.messaging");
    }

    static String getPushTokenFromPersistence() {
        return getNamedCollection().getString("pushidentifier", null);
    }

    static Map<Surface, List<LaunchRule>> updateRuleMapForSurface(Surface surface, LaunchRule launchRule, Map<Surface, List<LaunchRule>> map) {
        if (launchRule == null) {
            return map;
        }
        HashMap map2 = new HashMap(map);
        List listCreateMutableList = (List) map2.get(surface);
        if (listCreateMutableList != null) {
            listCreateMutableList.add(launchRule);
        } else {
            listCreateMutableList = MessagingUtils.createMutableList(launchRule);
        }
        map2.put(surface, listCreateMutableList);
        return map2;
    }

    static void resetPushTokenSyncTimestamp() {
        lastPushTokenSyncTimestamp = 0L;
    }
}
