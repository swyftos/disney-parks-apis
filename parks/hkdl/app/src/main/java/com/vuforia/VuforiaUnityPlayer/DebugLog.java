package com.vuforia.VuforiaUnityPlayer;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Instrumented
public class DebugLog {
    private static final String LOGTAG = "Vuforia";

    public static final void LOGD(String str) {
        LogInstrumentation.d(LOGTAG, str);
    }

    public static final void LOGE(String str) {
        LogInstrumentation.e(LOGTAG, str);
    }

    public static final void LOGI(String str) {
        LogInstrumentation.i(LOGTAG, str);
    }

    public static final void LOGW(String str) {
        LogInstrumentation.w(LOGTAG, str);
    }
}
