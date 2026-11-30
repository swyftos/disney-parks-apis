package jr;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Instrumented
public final class e {
    private static final g PRINTER;

    static {
        if (d()) {
            PRINTER = new c();
        } else {
            PRINTER = new f();
        }
    }

    public static int a(String str, Object... objArr) {
        return PRINTER.c(str, objArr);
    }

    public static int b(int i, Throwable th, String str, Object... objArr) {
        return PRINTER.f(i, th, str, objArr);
    }

    public static int c(String str, Object... objArr) {
        return PRINTER.d(str, objArr);
    }

    private static boolean d() {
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

    public static boolean e(String str, String str2, Map<String, Object> map) {
        return PRINTER.h(str, str2, map);
    }

    public static String f(int i) {
        return PRINTER.a(i);
    }

    public static void g(int i) {
        PRINTER.e(i);
    }

    public static int h(String str) {
        return PRINTER.b(str);
    }

    public static int i(String str, Object... objArr) {
        return PRINTER.g(str, objArr);
    }
}
