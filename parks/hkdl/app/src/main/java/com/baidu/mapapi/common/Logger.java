package com.baidu.mapapi.common;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Instrumented
public class Logger {
    public static boolean debugEnable() {
        return false;
    }

    public static void logD(String str, String str2) {
    }

    public static void logE(String str, String str2) {
        LogInstrumentation.e(str, str2);
    }

    public static void logI(String str, String str2) {
    }

    public static void logV(String str, String str2) {
    }

    public static void logW(String str, String str2) {
    }
}
