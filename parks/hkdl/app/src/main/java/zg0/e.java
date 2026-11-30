package zg0;

import android.annotation.SuppressLint;
import android.util.Log;
import com.coroutines.MMEConstants;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@SuppressLint({"NewApi"})
@Instrumented
public class e {
    private static int a = a.LOG_WARNINGS_AND_ERRORS.ordinal();

    public enum a {
        LOG_QUIET,
        LOG_WARNINGS_AND_ERRORS,
        LOG_INFORMATION,
        LOG_DEBUG,
        LOG_VERBOSE
    }

    public static void a(Object obj, String str, Object... objArr) {
        if (a >= a.LOG_DEBUG.ordinal()) {
            String strH = h(obj);
            String strI = i(str, objArr);
            LogInstrumentation.d(strH, strI);
            j("[D]", strH, strI, null);
        }
    }

    public static void b(Object obj, String str, Object... objArr) {
        if (a >= a.LOG_WARNINGS_AND_ERRORS.ordinal()) {
            String strH = h(obj);
            String strI = i(str, objArr);
            LogInstrumentation.e(strH, strI);
            j("[E]", strH, strI, null);
        }
    }

    public static void c(Object obj, Throwable th, String str, Object... objArr) {
        if (a >= a.LOG_WARNINGS_AND_ERRORS.ordinal()) {
            String strH = h(obj);
            String strI = i(str, objArr);
            LogInstrumentation.e(strH, strI, th);
            j("[E]", strH, strI, th);
        }
    }

    public static a d() {
        return a.values()[a];
    }

    public static int e() {
        if (Thread.currentThread().getStackTrace().length > 5) {
            return Thread.currentThread().getStackTrace()[5].getLineNumber();
        }
        return -1;
    }

    public static String f() {
        return "@" + Thread.currentThread().getName();
    }

    public static void g(Object obj, String str, Object... objArr) {
        if (a >= a.LOG_INFORMATION.ordinal()) {
            String strH = h(obj);
            String strI = i(str, objArr);
            LogInstrumentation.i(strH, strI);
            j("[I]", strH, strI, null);
        }
    }

    private static String h(Object obj) {
        String strConcat;
        if (obj == null) {
            strConcat = MMEConstants.EMPTY;
        } else if (obj instanceof String) {
            strConcat = (String) obj;
        } else {
            strConcat = obj instanceof Class ? ((Class) obj).getSimpleName().concat(".java") : obj.getClass().getSimpleName().concat(".java");
        }
        return strConcat + ":" + e() + f();
    }

    private static String i(String str, Object[] objArr) {
        StringBuilder sb = new StringBuilder();
        String[] strArrSplit = str.split("(?<!\\\\)\\{\\}", -1);
        int i = 0;
        int i2 = 0;
        while (i < strArrSplit.length) {
            int i3 = i + 1;
            sb.append(strArrSplit[i]);
            if (i3 < strArrSplit.length) {
                if (i2 >= objArr.length) {
                    throw new RuntimeException("missing parameter for log message '" + str + "'");
                }
                sb.append(objArr[i2]);
                i2++;
            }
            i = i3;
        }
        return sb.toString();
    }

    private static void j(String str, String str2, String str3, Throwable th) {
    }

    public static void k(Object obj, String str, Object... objArr) {
        if (a >= a.LOG_VERBOSE.ordinal()) {
            String strH = h(obj);
            String strI = i(str, objArr);
            LogInstrumentation.v(strH, strI);
            j("[V]", strH, strI, null);
        }
    }

    public static void l(Object obj, String str, Object... objArr) {
        if (a >= a.LOG_WARNINGS_AND_ERRORS.ordinal()) {
            String strH = h(obj);
            String strI = i(str, objArr);
            LogInstrumentation.w(strH, strI);
            j("[W]", strH, strI, null);
        }
    }

    public static void m(Object obj, Throwable th, String str, Object... objArr) {
        if (a >= a.LOG_WARNINGS_AND_ERRORS.ordinal()) {
            String strH = h(obj);
            String strI = i(str, objArr);
            LogInstrumentation.w(strH, strI, th);
            j("[W]", strH, strI, th);
        }
    }

    @SuppressLint({"ObsoleteSdkInt"})
    public static void n(Object obj, String str, Object... objArr) {
        if (a >= a.LOG_WARNINGS_AND_ERRORS.ordinal()) {
            String strH = h(obj);
            String strI = i(str, objArr);
            Log.wtf(strH, strI);
            j("[WTF]", strH, strI, null);
        }
    }

    @SuppressLint({"ObsoleteSdkInt"})
    public static void o(Object obj, Throwable th, String str, Object... objArr) {
        if (a >= a.LOG_WARNINGS_AND_ERRORS.ordinal()) {
            String strH = h(obj);
            String strI = i(str, objArr);
            Log.wtf(strH, strI, th);
            j("[WTF]", strH, strI, th);
        }
    }
}
