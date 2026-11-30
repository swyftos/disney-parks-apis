package q9;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class a {
    public static void a(String str, int i) {
        c.a(f(str), i);
    }

    public static void b(String str) {
        b.a(f(str));
    }

    public static void c(String str, int i) {
        c.b(f(str), i);
    }

    public static void d() {
        b.b();
    }

    public static boolean e() {
        return c.c();
    }

    private static String f(String str) {
        return str.length() <= 127 ? str : str.substring(0, 127);
    }
}
