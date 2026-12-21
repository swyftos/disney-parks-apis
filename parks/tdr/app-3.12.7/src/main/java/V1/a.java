package V1;

/* JADX INFO: compiled from: Trace.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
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

    public static void d(String str, int i10) {
        c.b(e(str), i10);
    }

    private static String e(String str) {
        return str.length() <= 127 ? str : str.substring(0, 127);
    }
}
