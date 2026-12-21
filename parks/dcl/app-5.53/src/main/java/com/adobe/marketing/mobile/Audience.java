package com.adobe.marketing.mobile;

import com.adobe.marketing.mobile.audience.AudienceExtension;
import com.adobe.marketing.mobile.internal.configuration.ConfigurationExtension;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.DataReader;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public final class Audience {
    private static final int CALLBACK_TIMEOUT_MILLIS = 5000;
    public static final Class<? extends Extension> EXTENSION = AudienceExtension.class;
    private static final String EXTENSION_VERSION = "3.0.0";
    private static final String LOG_SOURCE = "Audience";
    private static final String LOG_TAG = "Audience";

    private Audience() {
    }

    public static String extensionVersion() {
        return EXTENSION_VERSION;
    }

    public static void getVisitorProfile(final AdobeCallback<Map<String, String>> adobeCallback) {
        if (adobeCallback == null) {
            Log.debug("Audience", "Audience", "Unexpected null callback, provide a callback to retrieve current visitorProfile.", new Object[0]);
            return;
        }
        Event eventBuild = new Event.Builder("AudienceRequestIdentity", EventType.AUDIENCEMANAGER, EventSource.REQUEST_IDENTITY).build();
        Log.debug("Audience", "Audience", "Dispatching Audience IdentityRequest event: %s", eventBuild);
        MobileCore.dispatchEventWithResponseCallback(eventBuild, ConfigurationExtension.CONFIG_DOWNLOAD_RETRY_ATTEMPT_DELAY_MS, new AdobeCallbackWithError<Event>() { // from class: com.adobe.marketing.mobile.Audience.1
            @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
            public void fail(AdobeError adobeError) {
                Log.warning("Audience", "Audience", "An error occurred retrieving Audience Profile data: %s", adobeError.getErrorName());
                AdobeCallback adobeCallback2 = adobeCallback;
                AdobeCallbackWithError adobeCallbackWithError = adobeCallback2 instanceof AdobeCallbackWithError ? (AdobeCallbackWithError) adobeCallback2 : null;
                if (adobeCallbackWithError != null) {
                    adobeCallbackWithError.fail(adobeError);
                }
            }

            @Override // com.adobe.marketing.mobile.AdobeCallback
            public void call(Event event) {
                adobeCallback.call(DataReader.optStringMap(event.getEventData(), "aamprofile", (Map) null));
            }
        });
    }

    public static void signalWithData(Map<String, String> map, final AdobeCallback<Map<String, String>> adobeCallback) {
        Event eventBuild = new Event.Builder("AudienceRequestContent", EventType.AUDIENCEMANAGER, EventSource.REQUEST_CONTENT).setEventData(new HashMap<String, Object>(map) { // from class: com.adobe.marketing.mobile.Audience.2
            final /* synthetic */ Map val$data;

            {
                this.val$data = map;
                put("aamtraits", map);
            }
        }).build();
        Log.debug("Audience", "Audience", "Audience event was submitted for signalWithData: %s", map != null ? map.toString() : "no data");
        if (adobeCallback == null) {
            MobileCore.dispatchEvent(eventBuild);
        } else {
            MobileCore.dispatchEventWithResponseCallback(eventBuild, ConfigurationExtension.CONFIG_DOWNLOAD_RETRY_ATTEMPT_DELAY_MS, new AdobeCallbackWithError<Event>() { // from class: com.adobe.marketing.mobile.Audience.3
                @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
                public void fail(AdobeError adobeError) {
                    Log.warning("Audience", "Audience", "An error occurred dispatching Audience Profile data: %s", adobeError.getErrorName());
                    AdobeCallback adobeCallback2 = adobeCallback;
                    AdobeCallbackWithError adobeCallbackWithError = adobeCallback2 instanceof AdobeCallbackWithError ? (AdobeCallbackWithError) adobeCallback2 : null;
                    if (adobeCallbackWithError != null) {
                        adobeCallbackWithError.fail(adobeError);
                    }
                }

                @Override // com.adobe.marketing.mobile.AdobeCallback
                public void call(Event event) {
                    adobeCallback.call(DataReader.optStringMap(event.getEventData(), "aamprofile", (Map) null));
                }
            });
        }
    }

    public static void reset() {
        MobileCore.dispatchEvent(new Event.Builder("AudienceRequestReset", EventType.AUDIENCEMANAGER, EventSource.REQUEST_RESET).build());
        Log.debug("Audience", "Audience", "Request to reset Audience Manager values for this device has been dispatched.", new Object[0]);
    }

    private static final class EventDataKeys {
        static final String VISITOR_PROFILE = "aamprofile";
        static final String VISITOR_TRAITS = "aamtraits";

        private EventDataKeys() {
        }
    }
}
