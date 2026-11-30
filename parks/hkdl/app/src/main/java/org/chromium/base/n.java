package org.chromium.base;

import android.util.Log;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Locale;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Instrumented
public class n {
    public static void a(String str, String str2, Object... objArr) {
        if (l(str, 3)) {
            Throwable thH = h(objArr);
            String strF = f(str2, thH, objArr);
            String strM = m(str);
            if (thH != null) {
                LogInstrumentation.d(strM, strF, thH);
            } else {
                LogInstrumentation.d(strM, strF);
            }
        }
    }

    public static void b(String str, String str2) {
        LogInstrumentation.e(m(str), str2);
    }

    public static void c(String str, String str2, Object obj) {
        LogInstrumentation.e(m(str), String.format(Locale.US, str2, obj));
    }

    public static void d(String str, String str2, Object obj, Throwable th) {
        LogInstrumentation.e(m(str), String.format(Locale.US, str2, obj), th);
    }

    public static void e(String str, String str2, Throwable th) {
        LogInstrumentation.e(m(str), str2, th);
    }

    private static String f(String str, Throwable th, Object[] objArr) {
        if (objArr != null) {
            return ((th != null || objArr.length <= 0) && objArr.length <= 1) ? str : String.format(Locale.US, str, objArr);
        }
        return str;
    }

    public static String g(Throwable th) {
        return Log.getStackTraceString(th);
    }

    private static Throwable h(Object[] objArr) {
        if (objArr == null || objArr.length == 0) {
            return null;
        }
        Object obj = objArr[objArr.length - 1];
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        return null;
    }

    public static void i(String str, String str2) {
        LogInstrumentation.i(m(str), str2);
    }

    public static void j(String str, String str2, Object obj, Object obj2) {
        LogInstrumentation.i(m(str), String.format(Locale.US, str2, obj, obj2));
    }

    public static void k(String str, String str2, Throwable th) {
        LogInstrumentation.i(m(str), str2, th);
    }

    public static boolean l(String str, int i) {
        return ll0.a.f || Log.isLoggable(str, i);
    }

    public static String m(String str) {
        return "cn_" + str;
    }

    public static void n(String str, String str2, Object... objArr) {
        if (l(str, 2)) {
            Throwable thH = h(objArr);
            String strF = f(str2, thH, objArr);
            String strM = m(str);
            if (thH != null) {
                LogInstrumentation.v(strM, strF, thH);
            } else {
                LogInstrumentation.v(strM, strF);
            }
        }
    }

    public static void o(String str, String str2) {
        LogInstrumentation.w(m(str), str2);
    }

    public static void p(String str, String str2, Object obj) {
        LogInstrumentation.w(m(str), String.format(Locale.US, str2, obj));
    }

    public static void q(String str, String str2, Object obj, Object obj2) {
        LogInstrumentation.w(m(str), String.format(Locale.US, str2, obj, obj2));
    }

    public static void r(String str, String str2, Object obj, Object obj2, Object obj3) {
        LogInstrumentation.w(m(str), String.format(Locale.US, str2, obj, obj2, obj3));
    }

    public static void s(String str, String str2, Throwable th) {
        LogInstrumentation.w(m(str), str2, th);
    }
}
