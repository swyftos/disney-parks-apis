package com.adobe.marketing.mobile;

import android.content.Intent;
import com.adobe.marketing.mobile.messaging.CompletionHandler;
import com.adobe.marketing.mobile.messaging.IamRefreshHandler;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.adobe.marketing.mobile.messaging.MessagingExtension;
import com.adobe.marketing.mobile.messaging.MessagingUtils;
import com.adobe.marketing.mobile.messaging.Proposition;
import com.adobe.marketing.mobile.messaging.PushCallbackHandler;
import com.adobe.marketing.mobile.messaging.PushTrackingStatus;
import com.adobe.marketing.mobile.messaging.Surface;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.DataReaderException;
import com.adobe.marketing.mobile.util.MapUtils;
import com.adobe.marketing.mobile.util.StringUtils;
import com.google.firebase.messaging.RemoteMessage;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class Messaging {
    private static final String CLASS_NAME = "Messaging";
    private static final String CLEAR_PERSISTED_PROPOSITIONS = "clearpersistedpropositions";
    private static final String CLEAR_PERSISTED_PROPOSITIONS_EVENT_NAME = "Clear cached propositions";
    private static final String DATA = "data";
    private static final String EVENT_SOURCE_NOTIFICATION = "com.adobe.eventSource.notification";
    private static final String EVENT_TYPE_PUSH_TRACKING_APPLICATION_OPENED = "pushTracking.applicationOpened";
    private static final String EVENT_TYPE_PUSH_TRACKING_CUSTOM_ACTION = "pushTracking.customAction";
    private static final String EVENT_TYPE_PUSH_TRACKING_RECEIVED = "pushTracking.receive";
    private static final String EXTENSION_VERSION = "3.12.0";
    private static final String GET_PROPOSITIONS = "Get propositions";
    private static final String GET_PROPOSITIONS_EVENT = "getpropositions";
    private static final long GET_PROPOSITIONS_TIMEOUT_MILLIS = 10000;
    private static final String LOG_TAG = "Messaging";
    private static final String PROPOSITIONS = "propositions";
    private static final String PUSH_NOTIFICATION_INTERACTION_EVENT = "Push notification interaction event";
    private static final String PUSH_NOTIFICATION_RECEIVED = "pushnotificationreceived";
    private static final String PUSH_NOTIFICATION_RECEIVED_EVENT = "Push notification received";
    private static final String PUSH_NOTIFICATION_TRACKING_STATUS = "pushTrackingStatus";
    private static final String PUSH_TO_INAPP_EVENT = "Push to in-app";
    private static final String PUSH_TO_INAPP_PAYLOAD_KEY = "adb_iam_id";
    private static final String REFRESH_MESSAGES = "Refresh in-app messages";
    private static final String REFRESH_MESSAGES_EVENT = "refreshmessages";
    private static final String RESPONSE_ERROR = "responseerror";
    private static final String SCOPE = "scope";
    private static final String SURFACES = "surfaces";
    private static final long TIMEOUT_MILLIS = 5000;
    private static final String TRACK_INFO_KEY_ACTION_ID = "actionId";
    private static final String TRACK_INFO_KEY_ADOBE_XDM = "adobe_xdm";
    private static final String TRACK_INFO_KEY_APPLICATION_OPENED = "applicationOpened";
    private static final String TRACK_INFO_KEY_EVENT_TYPE = "eventType";
    private static final String TRACK_INFO_KEY_GOOGLE_MESSAGE_ID = "google.message_id";
    private static final String TRACK_INFO_KEY_MESSAGE_ID = "messageId";
    private static final String UPDATE_PROPOSITIONS = "Update propositions";
    private static final String UPDATE_PROPOSITIONS_EVENT = "updatepropositions";
    private static final String XDM = "xdm";
    private static final String _XDM = "_xdm";
    private static AdobeCallback<Map<Surface, List<Proposition>>> propositionsResponseHandler;
    public static final Class<? extends Extension> EXTENSION = MessagingExtension.class;
    private static boolean isPropositionsResponseListenerRegistered = false;

    private Messaging() {
    }

    public static String extensionVersion() {
        return EXTENSION_VERSION;
    }

    public static boolean addPushTrackingDetails(Intent intent, String str, Map<String, String> map) {
        if (intent == null) {
            Log.warning(MessagingConstants.LOG_TAG, MessagingConstants.LOG_TAG, "Failed to add push tracking details as intent is null.", new Object[0]);
            return false;
        }
        if (StringUtils.isNullOrEmpty(str)) {
            Log.warning(MessagingConstants.LOG_TAG, MessagingConstants.LOG_TAG, "Failed to add push tracking details as MessageId is null.", new Object[0]);
            return false;
        }
        if (MapUtils.isNullOrEmpty(map)) {
            Log.warning(MessagingConstants.LOG_TAG, MessagingConstants.LOG_TAG, "Failed to add push tracking details as data is null or empty.", new Object[0]);
            return false;
        }
        intent.putExtra("messageId", str);
        String str2 = map.get(_XDM);
        if (str2 == null || str2.isEmpty()) {
            Log.warning(MessagingConstants.LOG_TAG, MessagingConstants.LOG_TAG, "XDM data is not added as push tracking details to the intent, XDM data is null or empty", new Object[0]);
            return true;
        }
        intent.putExtra(TRACK_INFO_KEY_ADOBE_XDM, str2);
        return true;
    }

    public static void trackPushReceived(RemoteMessage remoteMessage) {
        String messageId = remoteMessage.getMessageId();
        PushCallbackHandler.notifyReceived(new MessagingPushPayload(remoteMessage));
        if (StringUtils.isNullOrEmpty(messageId)) {
            Log.warning(MessagingConstants.LOG_TAG, MessagingConstants.LOG_TAG, "Failed to track push notification received, messageId is null or empty.", new Object[0]);
            return;
        }
        Map data = remoteMessage.getData();
        if (MapUtils.isNullOrEmpty(data)) {
            Log.warning(MessagingConstants.LOG_TAG, MessagingConstants.LOG_TAG, "Failed to track push notification received, data map is null or empty.", new Object[0]);
            return;
        }
        HashMap map = new HashMap();
        map.put("messageId", messageId);
        map.put(TRACK_INFO_KEY_ADOBE_XDM, data.get(_XDM));
        map.put("eventType", EVENT_TYPE_PUSH_TRACKING_RECEIVED);
        map.put(PUSH_NOTIFICATION_RECEIVED, true);
        Event eventBuild = new Event.Builder(PUSH_NOTIFICATION_RECEIVED_EVENT, EventType.MESSAGING, EventSource.REQUEST_CONTENT).setEventData(map).build();
        Log.debug(MessagingConstants.LOG_TAG, MessagingConstants.LOG_TAG, "trackPushReceived: dispatching push-receive event for messageId=%s (uniqueIdentifier=%s).", messageId, eventBuild.getUniqueIdentifier());
        MobileCore.dispatchEvent(eventBuild);
    }

    public static void handleNotificationResponse(Intent intent, boolean z, String str) {
        handleNotificationResponse(intent, z, str, null);
    }

    public static void handleNotificationResponse(Intent intent, boolean z, String str, final AdobeCallback<PushTrackingStatus> adobeCallback) {
        if (intent == null) {
            Log.warning(MessagingConstants.LOG_TAG, MessagingConstants.LOG_TAG, "Failed to track notification interactions, intent provided is null", new Object[0]);
            callTrackingCallback(PushTrackingStatus.INVALID_INTENT, adobeCallback);
            return;
        }
        String stringExtra = intent.getStringExtra("messageId");
        if (StringUtils.isNullOrEmpty(stringExtra)) {
            stringExtra = intent.getStringExtra("google.message_id");
            if (StringUtils.isNullOrEmpty(stringExtra)) {
                Log.warning(MessagingConstants.LOG_TAG, MessagingConstants.LOG_TAG, "Failed to track notification interactions, message id provided is null", new Object[0]);
                callTrackingCallback(PushTrackingStatus.INVALID_MESSAGE_ID, adobeCallback);
                return;
            }
        }
        String stringExtra2 = intent.getStringExtra(TRACK_INFO_KEY_ADOBE_XDM);
        if (StringUtils.isNullOrEmpty(stringExtra2)) {
            stringExtra2 = intent.getStringExtra(_XDM);
        }
        if (StringUtils.isNullOrEmpty(stringExtra2)) {
            Log.warning(MessagingConstants.LOG_TAG, MessagingConstants.LOG_TAG, "No tracking data found in the intent, Ignoring to track AJO notification interactions.", new Object[0]);
            callTrackingCallback(PushTrackingStatus.NO_TRACKING_DATA, adobeCallback);
            return;
        }
        String stringExtra3 = intent.getStringExtra("adb_iam_id");
        if (!StringUtils.isNullOrEmpty(stringExtra3)) {
            getPushToInappExecutor().submit(new AnonymousClass1(stringExtra3));
        }
        HashMap map = new HashMap();
        map.put("messageId", stringExtra);
        map.put(TRACK_INFO_KEY_APPLICATION_OPENED, Boolean.valueOf(z));
        map.put(TRACK_INFO_KEY_ADOBE_XDM, stringExtra2);
        if (StringUtils.isNullOrEmpty(str)) {
            map.put("eventType", EVENT_TYPE_PUSH_TRACKING_APPLICATION_OPENED);
        } else {
            map.put("actionId", str);
            map.put("eventType", EVENT_TYPE_PUSH_TRACKING_CUSTOM_ACTION);
        }
        PushCallbackHandler.notifyInteraction(intent, str);
        MobileCore.dispatchEventWithResponseCallback(new Event.Builder(PUSH_NOTIFICATION_INTERACTION_EVENT, EventType.MESSAGING, EventSource.REQUEST_CONTENT).setEventData(map).build(), 5000L, new AdobeCallbackWithError<Event>() { // from class: com.adobe.marketing.mobile.Messaging.2
            @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
            public void fail(AdobeError adobeError) {
                Messaging.callTrackingCallback(PushTrackingStatus.UNKNOWN_ERROR, adobeCallback);
            }

            @Override // com.adobe.marketing.mobile.AdobeCallback
            public void call(Event event) {
                Map<String, Object> eventData = event.getEventData();
                if (MapUtils.isNullOrEmpty(eventData)) {
                    Messaging.callTrackingCallback(PushTrackingStatus.UNKNOWN_ERROR, adobeCallback);
                    return;
                }
                try {
                    Messaging.callTrackingCallback(PushTrackingStatus.fromInt(DataReader.getInt(eventData, Messaging.PUSH_NOTIFICATION_TRACKING_STATUS)), adobeCallback);
                } catch (DataReaderException unused) {
                    Messaging.callTrackingCallback(PushTrackingStatus.UNKNOWN_ERROR, adobeCallback);
                }
            }
        });
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.Messaging$1, reason: invalid class name */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ String val$pushToInappIdentifier;

        AnonymousClass1(String str) {
            this.val$pushToInappIdentifier = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            Log.trace(MessagingConstants.LOG_TAG, MessagingConstants.LOG_TAG, "Found an in-app message to show based on user interaction with a push notification. Downloading updated message definitions to ensure availability of the desired in-app message.", new Object[0]);
            ArrayList arrayList = new ArrayList();
            arrayList.add(new Surface());
            final String str = this.val$pushToInappIdentifier;
            Messaging.updatePropositionsForSurfaces(arrayList, new AdobeCallback() { // from class: com.adobe.marketing.mobile.Messaging$1$$ExternalSyntheticLambda0
                @Override // com.adobe.marketing.mobile.AdobeCallback
                public final void call(Object obj) {
                    Messaging.AnonymousClass1.lambda$run$0(str, (Boolean) obj);
                }
            });
        }

        static /* synthetic */ void lambda$run$0(String str, Boolean bool) {
            if (!bool.booleanValue()) {
                Log.debug(MessagingConstants.LOG_TAG, MessagingConstants.LOG_TAG, "Failed to download updated in-app message definitions. Attempting to show the in-app message anyway.", new Object[0]);
            }
            HashMap map = new HashMap();
            map.put("adb_iam_id", str);
            MobileCore.dispatchEvent(new Event.Builder(Messaging.PUSH_TO_INAPP_EVENT, EventType.RULES_ENGINE, EventSource.REQUEST_CONTENT).setEventData(map).build());
        }
    }

    public static void refreshInAppMessages() {
        IamRefreshHandler.INSTANCE.refreshInAppMessages(null);
    }

    public static void getPropositionsForSurfaces(List<Surface> list, final AdobeCallback<Map<Surface, List<Proposition>>> adobeCallback) {
        if (adobeCallback == null) {
            Log.warning(MessagingConstants.LOG_TAG, MessagingConstants.LOG_TAG, "Cannot get propositions as the provided callback is null.", new Object[0]);
            return;
        }
        if (list == null || list.isEmpty()) {
            Log.warning(MessagingConstants.LOG_TAG, MessagingConstants.LOG_TAG, "Cannot get propositions as the provided list of surfaces is null or empty.", new Object[0]);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Surface surface : list) {
            if (surface.isValid()) {
                arrayList.add(surface.toEventData());
            }
        }
        if (arrayList.isEmpty()) {
            Log.warning(MessagingConstants.LOG_TAG, MessagingConstants.LOG_TAG, "Cannot get propositions as the provided list of surfaces has no valid items.", new Object[0]);
            return;
        }
        HashMap map = new HashMap();
        map.put(GET_PROPOSITIONS_EVENT, true);
        map.put(SURFACES, arrayList);
        MobileCore.dispatchEventWithResponseCallback(new Event.Builder(GET_PROPOSITIONS, EventType.MESSAGING, EventSource.REQUEST_CONTENT).setEventData(map).build(), 10000L, new AdobeCallbackWithError<Event>() { // from class: com.adobe.marketing.mobile.Messaging.3
            @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
            public void fail(AdobeError adobeError) {
                Messaging.failWithError(adobeCallback, adobeError);
            }

            @Override // com.adobe.marketing.mobile.AdobeCallback
            public void call(Event event) {
                try {
                    Map<String, Object> eventData = event.getEventData();
                    if (MapUtils.isNullOrEmpty(eventData)) {
                        Messaging.failWithError(adobeCallback, AdobeError.UNEXPECTED_ERROR);
                        return;
                    }
                    if (eventData.containsKey(Messaging.RESPONSE_ERROR)) {
                        Messaging.failWithError(adobeCallback, Messaging.convertToAdobeError(DataReader.getInt(eventData, Messaging.RESPONSE_ERROR)));
                        return;
                    }
                    Map<Surface, List<Proposition>> map2 = new HashMap<>();
                    List listOptTypedListOfMap = DataReader.optTypedListOfMap(Object.class, eventData, Messaging.PROPOSITIONS, Collections.emptyList());
                    if (listOptTypedListOfMap != null && !listOptTypedListOfMap.isEmpty()) {
                        Iterator it = listOptTypedListOfMap.iterator();
                        while (it.hasNext()) {
                            Proposition propositionFromEventData = Proposition.fromEventData((Map) it.next());
                            if (propositionFromEventData != null) {
                                map2 = MessagingUtils.updatePropositionMapForSurface(MessagingUtils.scopeToSurface(propositionFromEventData.getScope()), propositionFromEventData, map2);
                            }
                        }
                        adobeCallback.call(map2);
                        return;
                    }
                    Messaging.failWithError(adobeCallback, AdobeError.UNEXPECTED_ERROR);
                } catch (DataReaderException unused) {
                    Messaging.failWithError(adobeCallback, AdobeError.UNEXPECTED_ERROR);
                }
            }
        });
    }

    public static void clearCachedPropositions() {
        HashMap map = new HashMap();
        map.put(CLEAR_PERSISTED_PROPOSITIONS, true);
        MobileCore.dispatchEvent(new Event.Builder(CLEAR_PERSISTED_PROPOSITIONS_EVENT_NAME, EventType.MESSAGING, EventSource.REQUEST_CONTENT).setEventData(map).build());
    }

    public static void updatePropositionsForSurfaces(List<Surface> list) {
        updatePropositionsForSurfaces(list, null, null, null);
    }

    public static void updatePropositionsForSurfaces(List<Surface> list, AdobeCallback<Boolean> adobeCallback) {
        updatePropositionsForSurfaces(list, null, null, adobeCallback);
    }

    public static void updatePropositionsForSurfaces(List<Surface> list, Map<String, Object> map, Map<String, Object> map2) {
        updatePropositionsForSurfaces(list, map, map2, null);
    }

    public static void updatePropositionsForSurfaces(List<Surface> list, Map<String, Object> map, Map<String, Object> map2, AdobeCallback<Boolean> adobeCallback) {
        if (list == null || list.isEmpty()) {
            Log.warning(MessagingConstants.LOG_TAG, MessagingConstants.LOG_TAG, "Cannot update propositions as the provided list of surfaces is empty", new Object[0]);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Surface surface : list) {
            if (surface.isValid()) {
                arrayList.add(surface.toEventData());
            }
        }
        if (arrayList.isEmpty()) {
            Log.warning(MessagingConstants.LOG_TAG, MessagingConstants.LOG_TAG, "Cannot update propositions as the provided list of surfaces has no valid items.", new Object[0]);
            return;
        }
        HashMap map3 = new HashMap();
        map3.put(UPDATE_PROPOSITIONS_EVENT, true);
        map3.put(SURFACES, arrayList);
        if (map != null && !map.isEmpty()) {
            map3.put(XDM, map);
        }
        if (map2 != null && !map2.isEmpty()) {
            map3.put("data", map2);
        }
        Event eventBuild = new Event.Builder(UPDATE_PROPOSITIONS, EventType.MESSAGING, EventSource.REQUEST_CONTENT).setEventData(map3).build();
        if (adobeCallback != null) {
            MessagingExtension.addCompletionHandler(new CompletionHandler(eventBuild.getUniqueIdentifier(), adobeCallback));
        }
        MobileCore.dispatchEvent(eventBuild);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void failWithError(AdobeCallback<?> adobeCallback, AdobeError adobeError) {
        AdobeCallbackWithError adobeCallbackWithError = adobeCallback instanceof AdobeCallbackWithError ? (AdobeCallbackWithError) adobeCallback : null;
        if (adobeCallbackWithError != null) {
            adobeCallbackWithError.fail(adobeError);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static AdobeError convertToAdobeError(int i) {
        if (i == 0) {
            return AdobeError.UNEXPECTED_ERROR;
        }
        if (i == 1) {
            return AdobeError.CALLBACK_TIMEOUT;
        }
        if (i == 2) {
            return AdobeError.CALLBACK_NULL;
        }
        if (i == 11) {
            return AdobeError.EXTENSION_NOT_INITIALIZED;
        }
        return AdobeError.UNEXPECTED_ERROR;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void callTrackingCallback(PushTrackingStatus pushTrackingStatus, AdobeCallback<PushTrackingStatus> adobeCallback) {
        if (adobeCallback != null) {
            adobeCallback.call(pushTrackingStatus);
        }
    }

    private static class ExecutorHolder {
        static final ExecutorService INSTANCE = Executors.newSingleThreadExecutor();

        private ExecutorHolder() {
        }
    }

    private static ExecutorService getPushToInappExecutor() {
        return ExecutorHolder.INSTANCE;
    }

    public static void setPushNotificationListener(PushNotificationListener pushNotificationListener) {
        PushCallbackHandler.setListener(pushNotificationListener);
    }
}
