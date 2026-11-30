package x9;

import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class a {
    public static void a(String str, int i) {
        c.a(g(str), i);
    }

    public static void b(String str) {
        b.a(g(str));
    }

    public static void c(String str, int i) {
        c.b(g(str), i);
    }

    public static void d() {
        b.b();
    }

    public static boolean e() {
        return c.c();
    }

    public static void f(String str, int i) {
        c.d(g(str), i);
    }

    private static String g(String str) {
        return str.length() <= 127 ? str : str.substring(0, SignalFilter.MAX_RSSI);
    }
}
