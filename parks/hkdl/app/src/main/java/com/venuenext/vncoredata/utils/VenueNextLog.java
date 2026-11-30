package com.venuenext.vncoredata.utils;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Instrumented
public class VenueNextLog {

    private static class Constants {
        public static boolean ENABLE_APP_LOGS = true;

        private Constants() {
        }
    }

    public static void d(Object obj, String str) {
        String simpleName = obj.getClass().getSimpleName();
        if (Utils.Str.isEmpty(str)) {
            str = "Missing message";
        }
        d(simpleName, str);
    }

    public static void e(Object obj, String str) {
        String simpleName = obj.getClass().getSimpleName();
        if (Utils.Str.isEmpty(str)) {
            str = "Missing message";
        }
        e(simpleName, str);
    }

    public static void i(Object obj, String str) {
        String simpleName = obj.getClass().getSimpleName();
        if (Utils.Str.isEmpty(str)) {
            str = "Missing message";
        }
        i(simpleName, str);
    }

    public static void v(Object obj, String str) {
        String simpleName = obj.getClass().getSimpleName();
        if (Utils.Str.isEmpty(str)) {
            str = "Missing message";
        }
        v(simpleName, str);
    }

    public static void w(Object obj, String str) {
        String simpleName = obj.getClass().getSimpleName();
        if (Utils.Str.isEmpty(str)) {
            str = "Missing message";
        }
        w(simpleName, str);
    }

    public static void d(String str, String str2) {
        if (Constants.ENABLE_APP_LOGS) {
            if (Utils.Str.isEmpty(str2)) {
                str2 = "Missing message";
            }
            LogInstrumentation.d(str, str2);
        }
    }

    public static void e(String str, String str2) {
        if (Constants.ENABLE_APP_LOGS) {
            if (Utils.Str.isEmpty(str2)) {
                str2 = "Missing message";
            }
            LogInstrumentation.e(str, str2);
        }
    }

    public static void i(String str, String str2) {
        if (Constants.ENABLE_APP_LOGS) {
            if (Utils.Str.isEmpty(str2)) {
                str2 = "Missing message";
            }
            LogInstrumentation.i(str, str2);
        }
    }

    public static void v(String str, String str2) {
        if (Constants.ENABLE_APP_LOGS) {
            if (Utils.Str.isEmpty(str2)) {
                str2 = "Missing message";
            }
            LogInstrumentation.v(str, str2);
        }
    }

    public static void w(String str, String str2) {
        if (Constants.ENABLE_APP_LOGS) {
            if (Utils.Str.isEmpty(str2)) {
                str2 = "Missing message";
            }
            LogInstrumentation.w(str, str2);
        }
    }

    public static void e(String str, String str2, Exception exc) {
        if (Constants.ENABLE_APP_LOGS) {
            if (Utils.Str.isEmpty(str2)) {
                str2 = "Missing message";
            }
            LogInstrumentation.e(str, str2, exc);
        }
    }

    public static void e(Object obj, String str, Exception exc) {
        if (Constants.ENABLE_APP_LOGS) {
            String simpleName = obj.getClass().getSimpleName();
            if (Utils.Str.isEmpty(str)) {
                str = "Missing message";
            }
            LogInstrumentation.e(simpleName, str, exc);
        }
    }

    public static void e(Object obj, Exception exc) {
        String simpleName = obj.getClass().getSimpleName();
        if (exc != null) {
            if (exc.getMessage() != null) {
                e(simpleName, exc.getMessage());
            } else {
                e(simpleName, "Empty exception message...");
            }
        }
    }
}
