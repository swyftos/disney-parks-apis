package net.zetetic.database;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class Logger {
    private static LogTarget a;

    static {
        g(new LogcatTarget());
    }

    public static void a(String str, String str2) {
        d().b(3, str, str2, null);
    }

    public static void b(String str, String str2) {
        d().b(6, str, str2, null);
    }

    public static void c(String str, String str2, Throwable th) {
        d().b(6, str, str2, th);
    }

    private static LogTarget d() {
        if (a == null) {
            g(new NoopTarget());
        }
        return a;
    }

    public static void e(String str, String str2) {
        d().b(4, str, str2, null);
    }

    public static boolean f(String str, int i) {
        return d().a(str, i);
    }

    public static void g(LogTarget logTarget) {
        a = logTarget;
    }

    public static void h(String str, String str2) {
        d().b(5, str, str2, null);
    }

    public static void i(String str, String str2, Throwable th) {
        d().b(5, str, str2, th);
    }
}
