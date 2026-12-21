package com.adobe.marketing.mobile;

import android.net.Uri;
import apptentive.com.android.feedback.utils.FileStorageUtil;
import com.adobe.marketing.mobile.internal.configuration.MobileIdentitiesProvider;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.target.AdobeTargetDetailedCallback;
import com.adobe.marketing.mobile.target.TargetExtension;
import com.adobe.marketing.mobile.target.TargetParameters;
import com.adobe.marketing.mobile.target.TargetPrefetch;
import com.adobe.marketing.mobile.target.TargetRequest;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.DataReaderException;
import com.adobe.marketing.mobile.util.MapUtils;
import com.adobe.marketing.mobile.util.StringUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class Target {
    private static final String CLASS_NAME = "Target";
    private static final long DEFAULT_TIMEOUT_MS = 5000;
    public static final String EXTENSION_VERSION = "3.0.2";
    static final String LOG_TAG = "Target";
    private static final String NO_VALID_REQUEST_MESSAGE = "The provided request list for mboxes does not contain valid requests";
    private static final String NULL_MBOXES_MESSAGE = "List of Mbox names must not be empty or null";
    private static final String NULL_MBOX_MESSAGE = "Mbox name must not be empty or null";
    private static final String NULL_RAW_REQUEST_MESSAGE = "The provided request map is empty or null";
    private static final String NULL_REQUEST_MESSAGE = "The provided request list for mboxes is empty or null";
    private static boolean isResponseListenerRegistered = false;
    public static final Class<? extends Extension> EXTENSION = TargetExtension.class;
    private static final ConcurrentHashMap<String, TargetRequest> pendingTargetRequestsMap = new ConcurrentHashMap<>();

    static final class EventName {
        static final String CLEAR_PREFETCH_CACHE = "TargetClearPrefetchCache";
        static final String GET_SESSION_ID = "TargetGetSessionIdentifier";
        static final String GET_THIRD_PARTY_ID = "TargetGetThirdPartyIdentifier";
        static final String GET_TNT_ID = "TargetGetTnTIdentifier";
        static final String LOAD_REQUEST = "TargetLoadRequest";
        static final String LOCATIONS_DISPLAYED = "TargetLocationsDisplayed";
        static final String LOCATION_CLICKED = "TargetLocationClicked";
        static final String PREFETCH_REQUEST = "TargetPrefetchRequest";
        static final String REQUEST_RESET = "TargetRequestReset";
        static final String SET_PREVIEW_DEEPLINK = "TargetSetPreviewRestartDeeplink";
        static final String SET_SESSION_ID = "TargetSetSessionIdentifier";
        static final String SET_THIRD_PARTY_ID = "TargetSetThirdPartyIdentifier";
        static final String SET_TNT_ID = "TargetSetTnTIdentifier";
        static final String TARGET_RAW_NOTIFICATIONS = "TargetRawNotifications";
        static final String TARGET_RAW_REQUEST = "TargetRawRequest";
        static final String TARGET_REQUEST_RESPONSE = "TargetRequestResponse";

        private EventName() {
        }
    }

    static final class EventType {
        static final String TARGET = "com.adobe.eventType.target";

        private EventType() {
        }
    }

    static final class EventSource {
        static final String REQUEST_CONTENT = "com.adobe.eventSource.requestContent";
        static final String REQUEST_IDENTITY = "com.adobe.eventSource.requestIdentity";
        static final String REQUEST_RESET = "com.adobe.eventSource.requestReset";
        static final String RESPONSE_CONTENT = "com.adobe.eventSource.responseContent";

        private EventSource() {
        }
    }

    static final class EventDataKeys {
        static final String ANALYTICS_PAYLOAD = "analytics.payload";
        static final String CLEAR_PREFETCH_CACHE = "clearcache";
        static final String CLICK_METRIC_ANALYTICS_PAYLOAD = "clickmetric.analytics.payload";
        static final String EXECUTE = "execute";
        static final String IS_LOCATION_CLICKED = "islocationclicked";
        static final String IS_LOCATION_DISPLAYED = "islocationdisplayed";
        static final String IS_RAW_EVENT = "israwevent";
        static final String LOAD_REQUEST = "request";
        static final String MBOX_NAME = "name";
        static final String MBOX_NAMES = "names";
        static final String NOTIFICATIONS = "notifications";
        static final String PREFETCH = "prefetch";
        static final String PREFETCH_ERROR = "prefetcherror";
        static final String PREVIEW_RESTART_DEEP_LINK = "restartdeeplink";
        static final String RESET_EXPERIENCE = "resetexperience";
        static final String RESPONSE_DATA = "responsedata";
        static final String RESPONSE_TOKENS = "responseTokens";
        static final String SESSION_ID = "sessionid";
        static final String TARGET_CONTENT = "content";
        static final String TARGET_DATA_PAYLOAD = "data";
        static final String TARGET_PARAMETERS = "targetparams";
        static final String TARGET_RESPONSE_EVENT_ID = "responseEventId";
        static final String TARGET_RESPONSE_PAIR_ID = "responsePairId";
        static final String THIRD_PARTY_ID = "thirdpartyid";
        static final String TNT_ID = "tntid";

        private EventDataKeys() {
        }
    }

    private Target() {
    }

    public static String extensionVersion() {
        return "3.0.2";
    }

    public static void prefetchContent(List<TargetPrefetch> list, TargetParameters targetParameters, final AdobeCallback<String> adobeCallback) {
        final AdobeCallbackWithError adobeCallbackWithError = adobeCallback instanceof AdobeCallbackWithError ? (AdobeCallbackWithError) adobeCallback : null;
        if (list == null || list.isEmpty()) {
            String str = String.format("Failed to prefetch Target request (%s).", NULL_REQUEST_MESSAGE);
            Log.warning("Target", "Target", str, new Object[0]);
            if (adobeCallbackWithError != null) {
                adobeCallbackWithError.fail(AdobeError.UNEXPECTED_ERROR);
                return;
            } else {
                if (adobeCallback != null) {
                    adobeCallback.call(str);
                    return;
                }
                return;
            }
        }
        ArrayList arrayList = new ArrayList();
        for (TargetPrefetch targetPrefetch : list) {
            if (targetPrefetch != null) {
                arrayList.add(targetPrefetch.toEventData());
            }
        }
        if (arrayList.isEmpty()) {
            String str2 = String.format("Failed to prefetch Target request (%s).", NO_VALID_REQUEST_MESSAGE);
            Log.warning("Target", "Target", str2, new Object[0]);
            if (adobeCallbackWithError != null) {
                adobeCallbackWithError.fail(AdobeError.UNEXPECTED_ERROR);
            } else if (adobeCallback != null) {
                adobeCallback.call(str2);
            }
        }
        HashMap map = new HashMap();
        map.put(FileStorageUtil.PREFETCH_DIR, arrayList);
        if (targetParameters != null) {
            map.put("targetparams", targetParameters.toEventData());
        }
        MobileCore.dispatchEventWithResponseCallback(new Event.Builder("TargetPrefetchRequest", com.adobe.marketing.mobile.EventType.TARGET, com.adobe.marketing.mobile.EventSource.REQUEST_CONTENT).setEventData(map).build(), 5000L, new AdobeCallbackWithError<Event>() { // from class: com.adobe.marketing.mobile.Target.1
            @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
            public void fail(AdobeError adobeError) {
                AdobeCallbackWithError adobeCallbackWithError2 = adobeCallbackWithError;
                if (adobeCallbackWithError2 != null) {
                    adobeCallbackWithError2.fail(adobeError);
                }
            }

            @Override // com.adobe.marketing.mobile.AdobeCallback
            public void call(Event event) {
                Map<String, Object> eventData = event.getEventData();
                if (MapUtils.isNullOrEmpty(eventData)) {
                    AdobeCallbackWithError adobeCallbackWithError2 = adobeCallbackWithError;
                    if (adobeCallbackWithError2 != null) {
                        adobeCallbackWithError2.fail(AdobeError.UNEXPECTED_ERROR);
                        return;
                    }
                    return;
                }
                adobeCallback.call(DataReader.optString(eventData, "prefetcherror", (String) null));
            }
        });
    }

    public static void retrieveLocationContent(List<TargetRequest> list, TargetParameters targetParameters) {
        if (list == null || list.isEmpty()) {
            Log.warning("Target", "Target", "Failed to retrieve Target location content (%s).", NULL_REQUEST_MESSAGE);
            return;
        }
        ArrayList<TargetRequest> arrayList = new ArrayList(list);
        ArrayList arrayList2 = new ArrayList();
        HashMap map = new HashMap();
        for (TargetRequest targetRequest : arrayList) {
            if (targetRequest != null) {
                AdobeCallback contentCallback = targetRequest.getContentCallback();
                AdobeTargetDetailedCallback contentWithDataCallback = targetRequest.getContentWithDataCallback();
                if (StringUtils.isNullOrEmpty(targetRequest.getMboxName())) {
                    Log.warning("Target", "Target", "Failed to retrieve Target location content (%s), returning default content.", NULL_MBOX_MESSAGE);
                    String defaultContent = targetRequest.getDefaultContent();
                    if (contentWithDataCallback != null) {
                        contentWithDataCallback.call(defaultContent, (Map) null);
                    } else if (contentCallback != null) {
                        contentCallback.call(defaultContent);
                    }
                } else {
                    String string = UUID.randomUUID().toString();
                    targetRequest.setResponsePairId(string);
                    map.put(string, targetRequest);
                    arrayList2.add(targetRequest.toEventData());
                }
            }
        }
        if (arrayList2.isEmpty()) {
            Log.warning("Target", "Target", "Failed to retrieve Target location content (%s).", NO_VALID_REQUEST_MESSAGE);
            return;
        }
        registerResponseContentEventListener();
        HashMap map2 = new HashMap();
        map2.put("request", arrayList2);
        if (targetParameters != null) {
            map2.put("targetparams", targetParameters.toEventData());
        }
        Event eventBuild = new Event.Builder("TargetLoadRequest", com.adobe.marketing.mobile.EventType.TARGET, com.adobe.marketing.mobile.EventSource.REQUEST_CONTENT).setEventData(map2).build();
        for (Map.Entry entry : map.entrySet()) {
            pendingTargetRequestsMap.put(eventBuild.getUniqueIdentifier() + "-" + ((String) entry.getKey()), (TargetRequest) entry.getValue());
        }
        MobileCore.dispatchEvent(eventBuild);
    }

    public static void displayedLocations(List<String> list, TargetParameters targetParameters) {
        if (list == null || list.size() == 0) {
            Log.warning("Target", "Target", "Failed to send display notification (%s).", NULL_MBOXES_MESSAGE);
            return;
        }
        HashMap map = new HashMap();
        map.put("islocationdisplayed", Boolean.TRUE);
        map.put("names", list);
        if (targetParameters != null) {
            map.put("targetparams", targetParameters.toEventData());
        }
        MobileCore.dispatchEvent(new Event.Builder("TargetLocationsDisplayed", com.adobe.marketing.mobile.EventType.TARGET, com.adobe.marketing.mobile.EventSource.REQUEST_CONTENT).setEventData(map).build());
    }

    public static void clickedLocation(String str, TargetParameters targetParameters) {
        if (StringUtils.isNullOrEmpty(str)) {
            Log.warning("Target", "Target", "Failed to send click notification (%s).", NULL_MBOX_MESSAGE);
            return;
        }
        HashMap map = new HashMap();
        map.put("islocationclicked", Boolean.TRUE);
        map.put("name", str);
        if (targetParameters != null) {
            map.put("targetparams", targetParameters.toEventData());
        }
        MobileCore.dispatchEvent(new Event.Builder("TargetLocationClicked", com.adobe.marketing.mobile.EventType.TARGET, com.adobe.marketing.mobile.EventSource.REQUEST_CONTENT).setEventData(map).build());
    }

    public static void getThirdPartyId(final AdobeCallback<String> adobeCallback) {
        if (adobeCallback == null) {
            Log.warning("Target", "Target", "Failed to get Target session ID, provided AdobeCallback (callback) is null.", new Object[0]);
            return;
        }
        Event eventBuild = new Event.Builder("TargetGetThirdPartyIdentifier", com.adobe.marketing.mobile.EventType.TARGET, com.adobe.marketing.mobile.EventSource.REQUEST_IDENTITY).build();
        final AdobeCallbackWithError adobeCallbackWithError = adobeCallback instanceof AdobeCallbackWithError ? (AdobeCallbackWithError) adobeCallback : null;
        MobileCore.dispatchEventWithResponseCallback(eventBuild, 5000L, new AdobeCallbackWithError<Event>() { // from class: com.adobe.marketing.mobile.Target.2
            @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
            public void fail(AdobeError adobeError) {
                AdobeCallbackWithError adobeCallbackWithError2 = adobeCallbackWithError;
                if (adobeCallbackWithError2 != null) {
                    adobeCallbackWithError2.fail(adobeError);
                }
            }

            @Override // com.adobe.marketing.mobile.AdobeCallback
            public void call(Event event) {
                Map<String, Object> eventData = event.getEventData();
                if (MapUtils.isNullOrEmpty(eventData)) {
                    AdobeCallbackWithError adobeCallbackWithError2 = adobeCallbackWithError;
                    if (adobeCallbackWithError2 != null) {
                        adobeCallbackWithError2.fail(AdobeError.UNEXPECTED_ERROR);
                        return;
                    }
                    return;
                }
                adobeCallback.call((String) eventData.get(MobileIdentitiesProvider.SharedStateKeys.Target.THIRD_PARTY_ID));
            }
        });
    }

    public static void setThirdPartyId(String str) {
        HashMap map = new HashMap();
        map.put(MobileIdentitiesProvider.SharedStateKeys.Target.THIRD_PARTY_ID, str);
        MobileCore.dispatchEvent(new Event.Builder("TargetSetThirdPartyIdentifier", com.adobe.marketing.mobile.EventType.TARGET, com.adobe.marketing.mobile.EventSource.REQUEST_IDENTITY).setEventData(map).build());
    }

    public static void getTntId(final AdobeCallback<String> adobeCallback) {
        if (adobeCallback == null) {
            Log.warning("Target", "Target", "Failed to get Target session ID, provided AdobeCallback (callback) is null.", new Object[0]);
            return;
        }
        Event eventBuild = new Event.Builder("TargetGetTnTIdentifier", com.adobe.marketing.mobile.EventType.TARGET, com.adobe.marketing.mobile.EventSource.REQUEST_IDENTITY).build();
        final AdobeCallbackWithError adobeCallbackWithError = adobeCallback instanceof AdobeCallbackWithError ? (AdobeCallbackWithError) adobeCallback : null;
        MobileCore.dispatchEventWithResponseCallback(eventBuild, 5000L, new AdobeCallbackWithError<Event>() { // from class: com.adobe.marketing.mobile.Target.3
            @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
            public void fail(AdobeError adobeError) {
                AdobeCallbackWithError adobeCallbackWithError2 = adobeCallbackWithError;
                if (adobeCallbackWithError2 != null) {
                    adobeCallbackWithError2.fail(adobeError);
                }
            }

            @Override // com.adobe.marketing.mobile.AdobeCallback
            public void call(Event event) {
                Map<String, Object> eventData = event.getEventData();
                if (MapUtils.isNullOrEmpty(eventData)) {
                    AdobeCallbackWithError adobeCallbackWithError2 = adobeCallbackWithError;
                    if (adobeCallbackWithError2 != null) {
                        adobeCallbackWithError2.fail(AdobeError.UNEXPECTED_ERROR);
                        return;
                    }
                    return;
                }
                adobeCallback.call((String) eventData.get(MobileIdentitiesProvider.SharedStateKeys.Target.TNT_ID));
            }
        });
    }

    public static void setTntId(String str) {
        HashMap map = new HashMap();
        map.put(MobileIdentitiesProvider.SharedStateKeys.Target.TNT_ID, str);
        MobileCore.dispatchEvent(new Event.Builder("TargetSetTnTIdentifier", com.adobe.marketing.mobile.EventType.TARGET, com.adobe.marketing.mobile.EventSource.REQUEST_IDENTITY).setEventData(map).build());
    }

    public static void getSessionId(final AdobeCallback<String> adobeCallback) {
        if (adobeCallback == null) {
            Log.warning("Target", "Target", "Failed to get Target session ID, provided AdobeCallback (callback) is null.", new Object[0]);
            return;
        }
        Event eventBuild = new Event.Builder("TargetGetSessionIdentifier", com.adobe.marketing.mobile.EventType.TARGET, com.adobe.marketing.mobile.EventSource.REQUEST_IDENTITY).build();
        final AdobeCallbackWithError adobeCallbackWithError = adobeCallback instanceof AdobeCallbackWithError ? (AdobeCallbackWithError) adobeCallback : null;
        MobileCore.dispatchEventWithResponseCallback(eventBuild, 5000L, new AdobeCallbackWithError<Event>() { // from class: com.adobe.marketing.mobile.Target.4
            @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
            public void fail(AdobeError adobeError) {
                AdobeCallbackWithError adobeCallbackWithError2 = adobeCallbackWithError;
                if (adobeCallbackWithError2 != null) {
                    adobeCallbackWithError2.fail(adobeError);
                }
            }

            @Override // com.adobe.marketing.mobile.AdobeCallback
            public void call(Event event) {
                Map<String, Object> eventData = event.getEventData();
                if (MapUtils.isNullOrEmpty(eventData)) {
                    AdobeCallbackWithError adobeCallbackWithError2 = adobeCallbackWithError;
                    if (adobeCallbackWithError2 != null) {
                        adobeCallbackWithError2.fail(AdobeError.UNEXPECTED_ERROR);
                        return;
                    }
                    return;
                }
                adobeCallback.call((String) eventData.get("sessionid"));
            }
        });
    }

    public static void setSessionId(String str) {
        HashMap map = new HashMap();
        map.put("sessionid", str);
        MobileCore.dispatchEvent(new Event.Builder("TargetSetSessionIdentifier", com.adobe.marketing.mobile.EventType.TARGET, com.adobe.marketing.mobile.EventSource.REQUEST_IDENTITY).setEventData(map).build());
    }

    public static void resetExperience() {
        HashMap map = new HashMap();
        map.put("resetexperience", Boolean.TRUE);
        MobileCore.dispatchEvent(new Event.Builder("TargetRequestReset", com.adobe.marketing.mobile.EventType.TARGET, com.adobe.marketing.mobile.EventSource.REQUEST_RESET).setEventData(map).build());
    }

    public static void clearPrefetchCache() {
        HashMap map = new HashMap();
        map.put("clearcache", Boolean.TRUE);
        MobileCore.dispatchEvent(new Event.Builder("TargetClearPrefetchCache", com.adobe.marketing.mobile.EventType.TARGET, com.adobe.marketing.mobile.EventSource.REQUEST_RESET).setEventData(map).build());
    }

    public static void setPreviewRestartDeepLink(Uri uri) {
        if (uri == null) {
            Log.warning("Target", "Target", "Failed to set preview restart deeplink as the provided value is null.", new Object[0]);
            return;
        }
        HashMap map = new HashMap();
        map.put("restartdeeplink", uri.toString());
        MobileCore.dispatchEvent(new Event.Builder("TargetSetPreviewRestartDeeplink", com.adobe.marketing.mobile.EventType.TARGET, com.adobe.marketing.mobile.EventSource.REQUEST_CONTENT).setEventData(map).build());
    }

    public static void executeRawRequest(Map<String, Object> map, final AdobeCallback<Map<String, Object>> adobeCallback) {
        final AdobeCallbackWithError adobeCallbackWithError = adobeCallback instanceof AdobeCallbackWithError ? (AdobeCallbackWithError) adobeCallback : null;
        if (MapUtils.isNullOrEmpty(map)) {
            Log.warning("Target", "Target", "Failed to execute raw Target request (%s).", NULL_RAW_REQUEST_MESSAGE);
            if (adobeCallbackWithError != null) {
                adobeCallbackWithError.fail(AdobeError.UNEXPECTED_ERROR);
                return;
            } else {
                if (adobeCallback != null) {
                    adobeCallback.call(null);
                    return;
                }
                return;
            }
        }
        if (!map.containsKey("execute") && !map.containsKey(FileStorageUtil.PREFETCH_DIR)) {
            Log.warning("Target", "Target", "Failed to execute raw Target request, provided request doesn't contain prefetch or execute data.", new Object[0]);
            if (adobeCallbackWithError != null) {
                adobeCallbackWithError.fail(AdobeError.UNEXPECTED_ERROR);
                return;
            } else {
                if (adobeCallback != null) {
                    adobeCallback.call(null);
                    return;
                }
                return;
            }
        }
        HashMap map2 = new HashMap(map);
        map2.put("israwevent", Boolean.TRUE);
        MobileCore.dispatchEventWithResponseCallback(new Event.Builder("TargetRawRequest", com.adobe.marketing.mobile.EventType.TARGET, com.adobe.marketing.mobile.EventSource.REQUEST_CONTENT).setEventData(map2).build(), 5000L, new AdobeCallbackWithError<Event>() { // from class: com.adobe.marketing.mobile.Target.5
            @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
            public void fail(AdobeError adobeError) {
                AdobeCallbackWithError adobeCallbackWithError2 = adobeCallbackWithError;
                if (adobeCallbackWithError2 != null) {
                    adobeCallbackWithError2.fail(adobeError);
                }
            }

            @Override // com.adobe.marketing.mobile.AdobeCallback
            public void call(Event event) {
                Map<String, Object> eventData = event.getEventData();
                if (MapUtils.isNullOrEmpty(eventData)) {
                    AdobeCallbackWithError adobeCallbackWithError2 = adobeCallbackWithError;
                    if (adobeCallbackWithError2 != null) {
                        adobeCallbackWithError2.fail(AdobeError.UNEXPECTED_ERROR);
                        return;
                    }
                    return;
                }
                adobeCallback.call(DataReader.optTypedMap(Object.class, eventData, "responsedata", (Map) null));
            }
        });
    }

    public static void sendRawNotifications(Map<String, Object> map) {
        if (MapUtils.isNullOrEmpty(map)) {
            Log.warning("Target", "Target", "Failed to send raw Target notification(s) (%s).", NULL_RAW_REQUEST_MESSAGE);
        } else {
            if (!map.containsKey("notifications")) {
                Log.warning("Target", "Target", "Failed to send raw Target notification(s), provided request doesn't contain notifications data.", new Object[0]);
                return;
            }
            HashMap map2 = new HashMap(map);
            map2.put("israwevent", Boolean.TRUE);
            MobileCore.dispatchEvent(new Event.Builder("TargetRawNotifications", com.adobe.marketing.mobile.EventType.TARGET, com.adobe.marketing.mobile.EventSource.REQUEST_CONTENT).setEventData(map2).build());
        }
    }

    private static void registerResponseContentEventListener() {
        if (isResponseListenerRegistered) {
            return;
        }
        MobileCore.registerEventListener(com.adobe.marketing.mobile.EventType.TARGET, com.adobe.marketing.mobile.EventSource.RESPONSE_CONTENT, new AdobeCallback() { // from class: com.adobe.marketing.mobile.Target$$ExternalSyntheticLambda0
            @Override // com.adobe.marketing.mobile.AdobeCallback
            public final void call(Object obj) {
                Target.$r8$lambda$sgIRvQLBJ63JcBS2dVvIZN156VI((Event) obj);
            }
        });
        isResponseListenerRegistered = true;
    }

    public static /* synthetic */ void $r8$lambda$sgIRvQLBJ63JcBS2dVvIZN156VI(Event event) {
        String string;
        String string2;
        if (event.getName().equals("TargetRequestResponse")) {
            Map<String, Object> eventData = event.getEventData();
            if (MapUtils.isNullOrEmpty(eventData)) {
                Log.debug("Target", "Target", "Cannot find target request, response event data is null or empty.", new Object[0]);
                return;
            }
            try {
                string = DataReader.getString(eventData, "responseEventId");
            } catch (DataReaderException e) {
                Log.debug("Target", "Target", "Cannot find target request, responseEventId is invalid (%s).", e.getLocalizedMessage());
                string = null;
            }
            if (StringUtils.isNullOrEmpty(string)) {
                Log.debug("Target", "Target", "Cannot find target request, responseEventId is not available.", new Object[0]);
                return;
            }
            try {
                string2 = DataReader.getString(eventData, "responsePairId");
            } catch (DataReaderException e2) {
                Log.debug("Target", "Target", "Cannot find target request, responsePairId is invalid (%s).", e2.getLocalizedMessage());
                string2 = null;
            }
            if (StringUtils.isNullOrEmpty(string2)) {
                Log.debug("Target", "Target", "Cannot find target request, responsePairId is not available.", new Object[0]);
                return;
            }
            String str = string + "-" + string2;
            TargetRequest targetRequest = pendingTargetRequestsMap.get(str);
            if (targetRequest == null) {
                Log.warning("Target", "Target", "Missing target request for (%s)", str);
                return;
            }
            AdobeCallback contentCallback = targetRequest.getContentCallback();
            AdobeTargetDetailedCallback contentWithDataCallback = targetRequest.getContentWithDataCallback();
            try {
                if (contentWithDataCallback != null) {
                    contentWithDataCallback.call(DataReader.optString(eventData, MessagingConstants.ContentCard.UIKeys.CONTENT, targetRequest.getDefaultContent()), createMboxPayloadMap(DataReader.optTypedMap(Object.class, eventData, "data", (Map) null), targetRequest));
                } else if (contentCallback == null) {
                } else {
                    contentCallback.call(DataReader.optString(eventData, MessagingConstants.ContentCard.UIKeys.CONTENT, targetRequest.getDefaultContent()));
                }
            } catch (Exception e3) {
                Log.warning("Target", "Target", "Exception (%s) when calling provided AdobeCallback.", e3.getLocalizedMessage());
            }
        }
    }

    private static Map<String, Object> createMboxPayloadMap(Map<String, Object> map, TargetRequest targetRequest) {
        if (MapUtils.isNullOrEmpty(map)) {
            Log.debug("Target", "Target", "The data payload map containing response tokens and analytics payload is not present for the mbox location (%s)", targetRequest.getMboxName());
            return null;
        }
        HashMap map2 = new HashMap();
        Map mapOptStringMap = DataReader.optStringMap(map, "analytics.payload", (Map) null);
        if (mapOptStringMap != null) {
            Log.trace("Target", "Target", "A4t params map is present for mbox location (%s)", targetRequest.getMboxName());
            map2.put("analytics.payload", mapOptStringMap);
        }
        Map mapOptTypedMap = DataReader.optTypedMap(Object.class, map, "responseTokens", (Map) null);
        if (mapOptTypedMap != null) {
            Log.trace("Target", "Target", "Response tokens map is present for mbox location (%s)", targetRequest.getMboxName());
            map2.put("responseTokens", mapOptTypedMap);
        }
        Map mapOptStringMap2 = DataReader.optStringMap(map, "clickmetric.analytics.payload", (Map) null);
        if (mapOptStringMap2 != null) {
            Log.trace("Target", "Target", "Click metrics map is present for mbox location (%s)", targetRequest.getMboxName());
            map2.put("clickmetric.analytics.payload", mapOptStringMap2);
        }
        if (!map2.isEmpty()) {
            return map2;
        }
        Log.debug("Target", "Target", "Neither response tokens are activated on Target UI nor activity is A4T enabled, returning null data payload for mbox location (%s)", targetRequest.getMboxName());
        return null;
    }

    static void resetListeners() {
        isResponseListenerRegistered = false;
    }
}
