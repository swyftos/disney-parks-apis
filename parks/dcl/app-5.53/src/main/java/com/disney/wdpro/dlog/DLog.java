package com.disney.wdpro.dlog;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Instrumented
public final class DLog {
    private static final LogPrinter PRINTER;

    static {
        if (isAndroidEnvironment()) {
            PRINTER = new AndroidPrinter();
        } else {
            PRINTER = new DefaulPrinter();
        }
    }

    private DLog() {
    }

    private static boolean isAndroidEnvironment() {
        try {
            Class.forName("android.util.Log");
            LogInstrumentation.d("DLog", "Android detected");
            return true;
        } catch (ClassNotFoundException | RuntimeException e) {
            LogInstrumentation.e("DLog", "Android not detected: " + e);
            System.out.println("Android not detected");
            return false;
        }
    }

    public static int v(String str, Object... objArr) {
        return PRINTER.v(str, objArr);
    }

    public static int d(String str, Object... objArr) {
        return PRINTER.d(str, objArr);
    }

    public static int d(Throwable th, String str, Object... objArr) {
        return PRINTER.d(th, str, objArr);
    }

    public static int i(String str, Object... objArr) {
        return PRINTER.i(str, objArr);
    }

    public static int i(Throwable th, String str, Object... objArr) {
        return PRINTER.i(th, str, objArr);
    }

    public static boolean logCustomEvent(String str, String str2, Map<String, Object> map) {
        return PRINTER.logCustomEvent(str, str2, map);
    }

    public static int w(String str, Object... objArr) {
        return PRINTER.w(str, objArr);
    }

    public static int w(Throwable th, String str, Object... objArr) {
        return PRINTER.w(th, str, objArr);
    }

    public static int e(String str, Object... objArr) {
        return PRINTER.e(str, objArr);
    }

    public static int e(Throwable th, String str, Object... objArr) {
        return PRINTER.e(th, str, objArr);
    }

    public static int e(int i, Throwable th, String str, Object... objArr) {
        return PRINTER.e(i, th, str, objArr);
    }

    public static void setLoggingLevel(int i) {
        PRINTER.setLoggingLevel(i);
    }
}
