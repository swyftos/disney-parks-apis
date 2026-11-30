package com.baidu.lbsapi.auth;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Instrumented
class b {
    public static boolean a = false;
    private static String b = "BaiduApiAuth";

    public static String a() {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[2];
        return stackTraceElement.getFileName() + "[" + stackTraceElement.getLineNumber() + "]";
    }

    public static void b(String str) {
        if (!a || Thread.currentThread().getStackTrace().length == 0) {
            return;
        }
        LogInstrumentation.e(b, a() + ";" + str);
    }

    public static void c(String str) {
        if (Thread.currentThread().getStackTrace().length == 0) {
            return;
        }
        LogInstrumentation.i(b, str);
    }

    public static void a(String str) {
        if (!a || Thread.currentThread().getStackTrace().length == 0) {
            return;
        }
        LogInstrumentation.d(b, a() + ";" + str);
    }
}
