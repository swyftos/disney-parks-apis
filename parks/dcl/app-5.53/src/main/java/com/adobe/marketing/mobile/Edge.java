package com.adobe.marketing.mobile;

import com.adobe.marketing.mobile.internal.configuration.ConfigurationExtension;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.DataReaderException;
import com.adobe.marketing.mobile.util.MapUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class Edge {
    public static final Class<? extends Extension> EXTENSION = EdgeExtension.class;
    private static final String LOG_SOURCE = "Edge";

    private Edge() {
    }

    public static String extensionVersion() {
        return "3.0.2";
    }

    public static void sendEvent(ExperienceEvent experienceEvent, EdgeCallback edgeCallback) {
        if (experienceEvent == null) {
            Log.warning(LOG_SOURCE, LOG_SOURCE, "sendEvent API cannot make the request, the ExperienceEvent should not be null.", new Object[0]);
            return;
        }
        if (MapUtils.isNullOrEmpty(experienceEvent.getXdmSchema())) {
            Log.warning(LOG_SOURCE, LOG_SOURCE, "sendEvent API cannot make the request with null/empty XDM data.", new Object[0]);
            return;
        }
        Map<String, Object> objectMap = experienceEvent.toObjectMap();
        if (MapUtils.isNullOrEmpty(objectMap)) {
            Log.warning(LOG_SOURCE, LOG_SOURCE, "sendEvent API cannot make the request with null/empty event data.", new Object[0]);
            return;
        }
        Event eventBuild = new Event.Builder("AEP Request Event", EventType.EDGE, EventSource.REQUEST_CONTENT).setEventData(objectMap).build();
        CompletionCallbacksManager.getInstance().registerCallback(eventBuild.getUniqueIdentifier(), edgeCallback);
        MobileCore.dispatchEvent(eventBuild);
    }

    public static void getLocationHint(final AdobeCallback<String> adobeCallback) {
        if (adobeCallback == null) {
            Log.debug(LOG_SOURCE, LOG_SOURCE, "Unexpected null callback, provide a callback to receive current location hint.", new Object[0]);
        } else {
            MobileCore.dispatchEventWithResponseCallback(new Event.Builder("Edge Request Location Hint", EventType.EDGE, EventSource.REQUEST_IDENTITY).setEventData(new HashMap<String, Object>() { // from class: com.adobe.marketing.mobile.Edge.1
                {
                    put("locationHint", Boolean.TRUE);
                }
            }).build(), ConfigurationExtension.CONFIG_DOWNLOAD_RETRY_ATTEMPT_DELAY_MS, new AdobeCallbackWithError<Event>() { // from class: com.adobe.marketing.mobile.Edge.2
                @Override // com.adobe.marketing.mobile.AdobeCallback
                public void call(Event event) {
                    if (event == null) {
                        Edge.returnError(adobeCallback, AdobeError.CALLBACK_TIMEOUT);
                        return;
                    }
                    Map<String, Object> eventData = event.getEventData();
                    if (eventData == null || !eventData.containsKey("locationHint")) {
                        Edge.returnError(adobeCallback, AdobeError.UNEXPECTED_ERROR);
                        return;
                    }
                    try {
                        adobeCallback.call(DataReader.getString(eventData, "locationHint"));
                    } catch (DataReaderException e) {
                        Edge.returnError(adobeCallback, AdobeError.UNEXPECTED_ERROR);
                        Log.warning(Edge.LOG_SOURCE, Edge.LOG_SOURCE, "Failed to parse getLocationHint value to String. %s", e.getLocalizedMessage());
                    }
                }

                @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
                public void fail(AdobeError adobeError) {
                    if (adobeError == null) {
                        adobeError = AdobeError.UNEXPECTED_ERROR;
                    }
                    Edge.returnError(adobeCallback, adobeError);
                    Log.debug(Edge.LOG_SOURCE, Edge.LOG_SOURCE, "Failed to dispatch %s event: %s.", "Edge Request Location Hint", adobeError.getErrorName());
                }
            });
        }
    }

    public static void setLocationHint(String str) {
        MobileCore.dispatchEvent(new Event.Builder("Edge Update Location Hint", EventType.EDGE, EventSource.UPDATE_IDENTITY).setEventData(new HashMap<String, Object>(str) { // from class: com.adobe.marketing.mobile.Edge.3
            final /* synthetic */ String val$hint;

            {
                this.val$hint = str;
                put("locationHint", str);
            }
        }).build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T> void returnError(AdobeCallback<T> adobeCallback, AdobeError adobeError) {
        AdobeCallbackWithError adobeCallbackWithError = adobeCallback instanceof AdobeCallbackWithError ? (AdobeCallbackWithError) adobeCallback : null;
        if (adobeCallbackWithError != null) {
            adobeCallbackWithError.fail(adobeError);
        }
    }
}
