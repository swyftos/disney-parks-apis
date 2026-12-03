package W1;

/* JADX INFO: compiled from: Trace.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a {
    public static void a(String str) {
        b.a(e(str));
    }

    public static void b() {
        b.b();
    }

    public static boolean c() {
        return c.a();
    }

    public static void d(String str, int i5) {
        c.b(e(str), i5);
    }

    private static String e(String str) {
        return str.length() <= 127 ? str : str.substring(0, 127);
    }
}
