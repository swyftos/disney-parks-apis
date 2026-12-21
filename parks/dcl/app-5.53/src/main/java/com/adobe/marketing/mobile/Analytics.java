package com.adobe.marketing.mobile;

import com.adobe.marketing.mobile.analytics.internal.AnalyticsExtension;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.DataReader;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class Analytics {
    private static final String ANALYTICS_ID = "aid";
    private static final String CLEAR_HITS_QUEUE = "clearhitsqueue";
    private static final long EVENT_PROCESSING_TIMEOUT_MS = 5000;
    public static final Class<? extends Extension> EXTENSION = AnalyticsExtension.class;
    private static final String EXTENSION_VERSION = "3.0.2";
    private static final String FORCE_KICK_HITS = "forcekick";
    private static final String GET_QUEUE_SIZE = "getqueuesize";
    private static final String LOG_TAG = "Analytics";
    private static final String QUEUE_SIZE = "queuesize";
    private static final String VISITOR_IDENTIFIER = "vid";

    private Analytics() {
    }

    public static String extensionVersion() {
        return "3.0.2";
    }

    public static void getTrackingIdentifier(final AdobeCallback<String> adobeCallback) {
        if (adobeCallback == null) {
            return;
        }
        final AdobeCallbackWithError adobeCallbackWithError = adobeCallback instanceof AdobeCallbackWithError ? (AdobeCallbackWithError) adobeCallback : null;
        MobileCore.dispatchEventWithResponseCallback(new Event.Builder("GetTrackingIdentifier", EventType.ANALYTICS, EventSource.REQUEST_IDENTITY).build(), 5000L, new AdobeCallbackWithError<Event>() { // from class: com.adobe.marketing.mobile.Analytics.1
            @Override // com.adobe.marketing.mobile.AdobeCallback
            public void call(Event event) {
                Map<String, Object> eventData = event.getEventData();
                adobeCallback.call(eventData != null ? DataReader.optString(eventData, "aid", (String) null) : null);
            }

            @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
            public void fail(AdobeError adobeError) {
                AdobeCallbackWithError adobeCallbackWithError2 = adobeCallbackWithError;
                if (adobeCallbackWithError2 != null) {
                    adobeCallbackWithError2.fail(adobeError);
                }
            }
        });
        Log.debug("Analytics", "Analytics", "getTrackingIdentifier - Get tracking identifier request event was sent", new Object[0]);
    }

    public static void getQueueSize(final AdobeCallback<Long> adobeCallback) {
        if (adobeCallback == null) {
            return;
        }
        final AdobeCallbackWithError adobeCallbackWithError = adobeCallback instanceof AdobeCallbackWithError ? (AdobeCallbackWithError) adobeCallback : null;
        HashMap map = new HashMap();
        map.put("getqueuesize", Boolean.TRUE);
        MobileCore.dispatchEventWithResponseCallback(new Event.Builder("GetQueueSize", EventType.ANALYTICS, EventSource.REQUEST_CONTENT).setEventData(map).build(), 5000L, new AdobeCallbackWithError<Event>() { // from class: com.adobe.marketing.mobile.Analytics.2
            @Override // com.adobe.marketing.mobile.AdobeCallback
            public void call(Event event) {
                Map<String, Object> eventData = event.getEventData();
                adobeCallback.call(Long.valueOf(eventData != null ? DataReader.optLong(eventData, "queuesize", 0L) : 0L));
            }

            @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
            public void fail(AdobeError adobeError) {
                AdobeCallbackWithError adobeCallbackWithError2 = adobeCallbackWithError;
                if (adobeCallbackWithError2 != null) {
                    adobeCallbackWithError2.fail(adobeError);
                }
            }
        });
        Log.debug("Analytics", "Analytics", "getQueueSize - Get hits queue size request event was sent", new Object[0]);
    }

    public static void clearQueue() {
        HashMap map = new HashMap();
        map.put("clearhitsqueue", Boolean.TRUE);
        MobileCore.dispatchEvent(new Event.Builder("ClearHitsQueue", EventType.ANALYTICS, EventSource.REQUEST_CONTENT).setEventData(map).build());
        Log.debug("Analytics", "Analytics", "clearQueue - Clear hits queue event was sent", new Object[0]);
    }

    public static void sendQueuedHits() {
        HashMap map = new HashMap();
        map.put("forcekick", Boolean.TRUE);
        MobileCore.dispatchEvent(new Event.Builder("ForceKickHits", EventType.ANALYTICS, EventSource.REQUEST_CONTENT).setEventData(map).build());
        Log.debug("Analytics", "Analytics", "sendQueuedHits - Kick all hits event was sent", new Object[0]);
    }

    public static void getVisitorIdentifier(final AdobeCallback<String> adobeCallback) {
        if (adobeCallback == null) {
            return;
        }
        Event eventBuild = new Event.Builder("GetVisitorIdentifier", EventType.ANALYTICS, EventSource.REQUEST_IDENTITY).build();
        final AdobeCallbackWithError adobeCallbackWithError = adobeCallback instanceof AdobeCallbackWithError ? (AdobeCallbackWithError) adobeCallback : null;
        MobileCore.dispatchEventWithResponseCallback(eventBuild, 5000L, new AdobeCallbackWithError<Event>() { // from class: com.adobe.marketing.mobile.Analytics.3
            @Override // com.adobe.marketing.mobile.AdobeCallback
            public void call(Event event) {
                Map<String, Object> eventData = event.getEventData();
                adobeCallback.call(eventData != null ? DataReader.optString(eventData, "vid", (String) null) : null);
            }

            @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
            public void fail(AdobeError adobeError) {
                AdobeCallbackWithError adobeCallbackWithError2 = adobeCallbackWithError;
                if (adobeCallbackWithError2 != null) {
                    adobeCallbackWithError2.fail(adobeError);
                }
            }
        });
    }

    public static void setVisitorIdentifier(String str) {
        HashMap map = new HashMap();
        map.put("vid", str);
        MobileCore.dispatchEvent(new Event.Builder("UpdateVisitorIdentifier", EventType.ANALYTICS, EventSource.REQUEST_IDENTITY).setEventData(map).build());
        Log.debug("Analytics", "Analytics", "setVisitorIdentifier - vid is (%s)", str);
    }
}
