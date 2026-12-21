package com.wdpr.ee.ra.rahybrid.util;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Instrumented
public class RAHybridLog {
    private static boolean isDebuggable = false;

    private RAHybridLog() {
        throw new AssertionError();
    }

    public static void initRAHybridLog(Context context) {
        isDebuggable = DebuggableUtil.isAppDebuggable(context);
    }

    public static void v(String str, String str2) {
        if (isDebuggable) {
            LogInstrumentation.v(str, str2);
        }
    }

    public static void d(String str, String str2) {
        if (isDebuggable) {
            LogInstrumentation.d(str, str2);
        }
    }

    public static void i(String str, String str2) {
        if (isDebuggable) {
            longInfo(str, str2);
        }
    }

    public static void e(String str, String str2) {
        if (isDebuggable) {
            LogInstrumentation.e(str, str2);
        }
    }

    public static void e(String str, String str2, Throwable th) {
        if (isDebuggable) {
            LogInstrumentation.e(str, str2, th);
        }
    }

    public static void w(String str, String str2) {
        if (isDebuggable) {
            LogInstrumentation.w(str, str2);
        }
    }

    private static void longInfo(String str, String str2) {
        if (str2.length() > 4000) {
            LogInstrumentation.i(str, str2.substring(0, C4Constants.WebSocketError.USER));
            longInfo(str, str2.substring(C4Constants.WebSocketError.USER));
        } else {
            LogInstrumentation.i(str, str2);
        }
    }
}
