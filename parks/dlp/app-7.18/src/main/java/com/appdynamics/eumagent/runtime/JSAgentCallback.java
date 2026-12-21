package com.appdynamics.eumagent.runtime;

import android.os.SystemClock;
import android.webkit.JavascriptInterface;
import com.appdynamics.eumagent.runtime.logging.ADLog;
import com.appdynamics.eumagent.runtime.p000private.am;
import com.appdynamics.eumagent.runtime.p000private.bc;
import com.appdynamics.eumagent.runtime.p000private.cs;
import com.appdynamics.eumagent.runtime.p000private.q;
import com.appdynamics.repacked.gson.stream.JsonReader;
import java.io.StringReader;
import java.net.URL;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@DontObfuscate
public class JSAgentCallback {
    private static final String APPD_JSAGENT = "AppDynamics.JSAgent";
    private static final String EVENTS = "events";
    private static final String EVENT_TYPE = "eventType";
    private static final String EVENT_URL = "eventUrl";
    private static final String FET = "FET";
    public static final int JSAGENT_BASE_PAGE = 0;
    public static final int JSAGENT_IFRAME = 1;
    public static final int JSAGENT_PAGE_ERROR = 4;
    public static final int JSAGENT_VIRTUAL_PAGE = 3;
    public static final int JSAGENT_XHR = 2;
    private static final String METRICS = "metrics";
    private static final String PLT = "PLT";
    private static final String TIMESTAMP = "timestamp";
    private static final String XHR_STATUS = "xhrStatus";

    @JavascriptInterface
    public void postMessage(String str) {
        try {
            ADLog.logVerbose("Callback from JS Agent:".concat(String.valueOf(str)));
            Instrumentation instrumentation = Instrumentation.h;
            if (instrumentation == null) {
                return;
            }
            am amVar = Instrumentation.a;
            q qVar = instrumentation.l;
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            int i = 1;
            jsonReader.setLenient(true);
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                if ("events".equalsIgnoreCase(jsonReader.nextName())) {
                    jsonReader.beginArray();
                    long jNextLong = -1;
                    int iNextLong = -1;
                    int i2 = -1;
                    String str2 = null;
                    long jNextLong2 = -1;
                    while (jsonReader.hasNext()) {
                        jsonReader.beginObject();
                        int iNextLong2 = i2;
                        String strNextString = str2;
                        while (jsonReader.hasNext()) {
                            String strNextName = jsonReader.nextName();
                            if (EVENT_TYPE.equalsIgnoreCase(strNextName)) {
                                iNextLong = (int) jsonReader.nextLong();
                            } else if (EVENT_URL.equalsIgnoreCase(strNextName)) {
                                strNextString = jsonReader.nextString();
                            } else if (XHR_STATUS.equalsIgnoreCase(strNextName)) {
                                iNextLong2 = (int) jsonReader.nextLong();
                            } else if ("timestamp".equalsIgnoreCase(strNextName)) {
                                jNextLong = jsonReader.nextLong();
                            } else if (METRICS.equalsIgnoreCase(strNextName)) {
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    String strNextName2 = jsonReader.nextName();
                                    if (PLT.equalsIgnoreCase(strNextName2)) {
                                        jNextLong2 = jsonReader.nextLong();
                                    } else if (FET.equalsIgnoreCase(strNextName2)) {
                                        jNextLong2 = jsonReader.nextLong();
                                    } else {
                                        jsonReader.skipValue();
                                    }
                                }
                                jsonReader.endObject();
                            } else {
                                jsonReader.skipValue();
                            }
                        }
                        jsonReader.endObject();
                        if (iNextLong == 0 || iNextLong == i || (iNextLong == 2 ? !(!qVar.b.jsAgentInjectionEnabled || !qVar.a.e.booleanValue() || !qVar.b.jsAgentAjaxEnabled || !qVar.a.f.booleanValue()) : iNextLong == 3)) {
                            long j = jNextLong + jNextLong2;
                            amVar.a(new bc(new URL(strNextString), new cs(SystemClock.uptimeMillis() - (System.currentTimeMillis() - jNextLong), jNextLong), new cs(SystemClock.uptimeMillis() - (System.currentTimeMillis() - j), j), iNextLong2, null, null, -1L, -1L, APPD_JSAGENT, null));
                        }
                        i2 = iNextLong2;
                        str2 = strNextString;
                        i = 1;
                    }
                    jsonReader.endArray();
                } else {
                    jsonReader.skipValue();
                }
                i = 1;
            }
            jsonReader.endObject();
        } catch (Throwable th) {
            ADLog.logAgentError("Failed to transform JS Agent beacons", th);
        }
    }
}
