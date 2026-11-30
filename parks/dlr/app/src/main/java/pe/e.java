package pe;

import be.c0;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
public class e {
    private static c0 a = new d();

    public static void a(String str) {
        a.debug(str);
    }

    public static void b(String str, Throwable th) {
        a.error(str, th);
    }

    public static void c(String str) {
        a.a(str);
    }

    public static void d(String str, Throwable th) {
        a.b(str, th);
    }
}
