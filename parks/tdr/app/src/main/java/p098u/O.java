package p098u;

import android.util.Log;

/* JADX INFO: compiled from: Logger.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f19943a = 3;

    public static void a(String str, String str2) {
        String strK = k(str);
        if (g(strK, 3)) {
            Log.d(strK, str2);
        }
    }

    public static void b(String str, String str2, Throwable th) {
        String strK = k(str);
        if (g(strK, 3)) {
            Log.d(strK, str2, th);
        }
    }

    public static void c(String str, String str2) {
        String strK = k(str);
        if (g(strK, 6)) {
            Log.e(strK, str2);
        }
    }

    public static void d(String str, String str2, Throwable th) {
        String strK = k(str);
        if (g(strK, 6)) {
            Log.e(strK, str2, th);
        }
    }

    public static void e(String str, String str2) {
        String strK = k(str);
        if (g(strK, 4)) {
            Log.i(strK, str2);
        }
    }

    public static boolean f(String str) {
        return g(k(str), 3);
    }

    private static boolean g(String str, int i5) {
        return f19943a <= i5 || Log.isLoggable(str, i5);
    }

    public static boolean h(String str) {
        return g(k(str), 2);
    }

    static void i() {
        f19943a = 3;
    }

    static void j(int i5) {
        f19943a = i5;
    }

    public static void l(String str, String str2) {
        String strK = k(str);
        if (g(strK, 5)) {
            Log.w(strK, str2);
        }
    }

    public static void m(String str, String str2, Throwable th) {
        String strK = k(str);
        if (g(strK, 5)) {
            Log.w(strK, str2, th);
        }
    }

    private static String k(String str) {
        return str;
    }
}
