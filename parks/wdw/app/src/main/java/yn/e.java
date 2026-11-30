package yn;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Map;

/* JADX INFO: loaded from: classes36.dex */
@Instrumented
public final class e {
    private static final g PRINTER;

    static {
        if (e()) {
            PRINTER = new c();
        } else {
            PRINTER = new f();
        }
    }

    public static int a(String str, Object... objArr) {
        return PRINTER.d(str, objArr);
    }

    public static int b(Throwable th, String str, Object... objArr) {
        return PRINTER.g(th, str, objArr);
    }

    public static int c(int i, Throwable th, String str, Object... objArr) {
        return PRINTER.h(i, th, str, objArr);
    }

    public static int d(String str, Object... objArr) {
        return PRINTER.e(str, objArr);
    }

    private static boolean e() {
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

    public static boolean f() {
        return PRINTER.isDebugEnabled();
    }

    public static boolean g() {
        return PRINTER.b();
    }

    public static boolean h(String str, String str2, Map<String, Object> map) {
        return PRINTER.j(str, str2, map);
    }

    public static String i(int i) {
        return PRINTER.a(i);
    }

    public static void j(int i) {
        PRINTER.f(i);
    }

    public static int k(String str) {
        return PRINTER.c(str);
    }

    public static int l(String str, Object... objArr) {
        return PRINTER.i(str, objArr);
    }
}
