package com.vuforia.ar.pl;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Instrumented
public class DebugLog {
    private static final String LOGTAG = "AR";

    public static final void LOGD(String str, String str2) {
        if (str.length() > 0) {
            str2 = str + ": " + str2;
        }
        LogInstrumentation.d(LOGTAG, str2);
    }

    public static final void LOGE(String str, String str2) {
        if (str.length() > 0) {
            str2 = str + ": " + str2;
        }
        LogInstrumentation.e(LOGTAG, str2);
    }

    public static final void LOGI(String str, String str2) {
        if (str.length() > 0) {
            str2 = str + ": " + str2;
        }
        LogInstrumentation.i(LOGTAG, str2);
    }

    public static final void LOGW(String str, String str2) {
        if (str.length() > 0) {
            str2 = str + ": " + str2;
        }
        LogInstrumentation.w(LOGTAG, str2);
    }
}
