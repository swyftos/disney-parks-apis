package com.adobe.marketing.mobile.edge.consent;

import com.adobe.marketing.mobile.AdobeCallback;
import com.adobe.marketing.mobile.AdobeCallbackWithError;
import com.adobe.marketing.mobile.AdobeError;
import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.EventSource;
import com.adobe.marketing.mobile.EventType;
import com.adobe.marketing.mobile.Extension;
import com.adobe.marketing.mobile.MobileCore;
import com.adobe.marketing.mobile.services.Log;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class Consent {
    private static final long CALLBACK_TIMEOUT_MILLIS = 5000;
    public static final Class<? extends Extension> EXTENSION = ConsentExtension.class;
    private static final String LOG_SOURCE = "Consent";

    private Consent() {
    }

    public static String extensionVersion() {
        return "3.0.1";
    }

    public static void update(Map<String, Object> map) {
        if (map == null || map.isEmpty()) {
            Log.debug(LOG_SOURCE, LOG_SOURCE, "Null/Empty consents passed to update API. Ignoring the API call.", new Object[0]);
        } else {
            MobileCore.dispatchEvent(new Event.Builder("Consent Update Request", EventType.CONSENT, EventSource.UPDATE_CONSENT).setEventData(map).build());
        }
    }

    public static void getConsents(final AdobeCallback<Map<String, Object>> adobeCallback) {
        if (adobeCallback == null) {
            Log.debug(LOG_SOURCE, LOG_SOURCE, "Unexpected null callback, provide a callback to retrieve current consents.", new Object[0]);
        } else {
            MobileCore.dispatchEventWithResponseCallback(new Event.Builder("Get Consents Request", EventType.CONSENT, EventSource.REQUEST_CONTENT).build(), 5000L, new AdobeCallbackWithError<Event>() { // from class: com.adobe.marketing.mobile.edge.consent.Consent.1
                @Override // com.adobe.marketing.mobile.AdobeCallback
                public void call(Event event) {
                    if (event == null || event.getEventData() == null) {
                        Consent.returnError(adobeCallback, AdobeError.UNEXPECTED_ERROR);
                    } else {
                        adobeCallback.call(Utils.optDeepCopy(event.getEventData(), new HashMap()));
                    }
                }

                @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
                public void fail(AdobeError adobeError) {
                    Consent.returnError(adobeCallback, adobeError);
                    Log.error(Consent.LOG_SOURCE, Consent.LOG_SOURCE, "Failed to dispatch %s event: Error : %s.", adobeError.getErrorName());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void returnError(AdobeCallback<Map<String, Object>> adobeCallback, AdobeError adobeError) {
        if (adobeCallback == null) {
            return;
        }
        AdobeCallbackWithError adobeCallbackWithError = adobeCallback instanceof AdobeCallbackWithError ? (AdobeCallbackWithError) adobeCallback : null;
        if (adobeCallbackWithError != null) {
            adobeCallbackWithError.fail(adobeError);
        }
    }
}
