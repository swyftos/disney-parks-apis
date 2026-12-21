package com.twilio.voice;

import android.net.TrafficStats;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import java.io.IOException;
import java.net.URL;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Instrumented
class VoiceURLConnection {
    static final int CONNECTION_TIMEOUT = 10000;
    private static final String HEADER_ACCEPT_KEY = "Accept";
    private static final String HEADER_CONTENT_TYPE_KEY = "Content-Type";
    private static final String HEADER_CONTENT_TYPE_VALUE = "application/json";
    private static final String HEADER_TWILIO_TOKEN_KEY = "X-Twilio-Token";
    static final int HTTP_TOO_MANY_REQUEST = 429;
    static final int HTTP_UPGRADE_REQUIRED = 426;
    public static final String METHOD_TYPE_DELETE = "DELETE";
    public static final String METHOD_TYPE_POST = "POST";
    static final int SOCKET_READ_TIMEOUT = 10000;
    private static final int VOICE_URL_CONNECTION_THREAD_ID = 1000;
    private static final Logger logger = Logger.getLogger(VoiceURLConnection.class);

    private VoiceURLConnection() {
    }

    static HttpsURLConnection create(String str, String str2, String str3) throws IOException {
        TrafficStats.setThreadStatsTag(VOICE_URL_CONNECTION_THREAD_ID);
        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) URLConnectionInstrumentation.openConnection(new URL(str2).openConnection());
        if (str3.equals(METHOD_TYPE_DELETE)) {
            httpsURLConnection.setDoOutput(false);
        } else {
            httpsURLConnection.setDoOutput(true);
        }
        httpsURLConnection.setDoInput(true);
        httpsURLConnection.setRequestProperty("Content-Type", "application/json");
        httpsURLConnection.setRequestProperty(HEADER_ACCEPT_KEY, "application/json");
        httpsURLConnection.setRequestProperty(HEADER_TWILIO_TOKEN_KEY, str);
        httpsURLConnection.setConnectTimeout(10000);
        httpsURLConnection.setReadTimeout(10000);
        httpsURLConnection.setRequestMethod(str3);
        return httpsURLConnection;
    }

    static void release(HttpsURLConnection httpsURLConnection) {
        if (httpsURLConnection != null) {
            try {
                httpsURLConnection.getInputStream().close();
            } catch (Exception unused) {
            }
            try {
                httpsURLConnection.getOutputStream().close();
            } catch (Exception unused2) {
            }
            try {
                httpsURLConnection.getErrorStream().close();
            } catch (Exception unused3) {
            }
            httpsURLConnection.disconnect();
        }
    }
}
