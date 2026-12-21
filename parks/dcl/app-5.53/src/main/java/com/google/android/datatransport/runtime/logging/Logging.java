package com.google.android.datatransport.runtime.logging;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: compiled from: com.google.android.datatransport:transport-runtime@@2.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Instrumented
public final class Logging {
    private Logging() {
    }

    private static String getTag(String str) {
        return "TransportRuntime." + str;
    }

    public static void d(String str, String str2, Object obj) {
        LogInstrumentation.d(getTag(str), String.format(str2, obj));
    }

    public static void d(String str, String str2, Object... objArr) {
        LogInstrumentation.d(getTag(str), String.format(str2, objArr));
    }

    public static void i(String str, String str2) {
        LogInstrumentation.i(getTag(str), str2);
    }

    public static void e(String str, String str2, Throwable th) {
        LogInstrumentation.e(getTag(str), str2, th);
    }

    public static void w(String str, String str2, Object obj) {
        LogInstrumentation.w(getTag(str), String.format(str2, obj));
    }
}
