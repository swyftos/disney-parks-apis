package com.adobe.marketing.mobile;

import com.adobe.marketing.mobile.assurance.internal.AssuranceExtension;
import com.adobe.marketing.mobile.services.Log;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class Assurance {
    private static final String DEEPLINK_SESSION_ID_KEY = "adb_validation_sessionid";
    public static final Class<? extends Extension> EXTENSION = AssuranceExtension.class;
    public static final String EXTENSION_FRIENDLY_NAME = "Assurance";
    public static final String EXTENSION_NAME = "com.adobe.assurance";
    public static final String EXTENSION_VERSION = "3.0.6";
    private static final String IS_QUICK_CONNECT = "quickConnect";
    public static final String LOG_TAG = "Assurance";
    private static final String START_SESSION_URL = "startSessionURL";

    public static String extensionVersion() {
        return EXTENSION_VERSION;
    }

    public static void startSession(String str) {
        if (str == null || !str.contains("adb_validation_sessionid")) {
            Log.warning("Assurance", "Assurance", String.format("Not a valid Assurance deeplink, Ignorning start session API call. URL : %s", str), new Object[0]);
            return;
        }
        HashMap map = new HashMap();
        map.put("startSessionURL", str);
        MobileCore.dispatchEvent(new Event.Builder("Assurance Start Session", EventType.ASSURANCE, EventSource.REQUEST_CONTENT).setEventData(map).build());
    }

    public static void startSession() {
        Log.debug("Assurance", "Assurance", "QuickConnect api triggered.", new Object[0]);
        MobileCore.dispatchEvent(new Event.Builder("Assurance Start Session (Quick Connect)", EventType.ASSURANCE, EventSource.REQUEST_CONTENT).setEventData(Collections.singletonMap("quickConnect", Boolean.TRUE)).build());
    }
}
