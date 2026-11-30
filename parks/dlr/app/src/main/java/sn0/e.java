package sn0;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class e {
    private static f a = g.b();
    private static boolean b = false;

    public static void a(String str, String str2, Object... objArr) {
        a.c(str, str2, objArr);
    }

    public static void b(String str, String str2, Object... objArr) {
        a.d(str, str2, objArr);
    }

    public static void c(Throwable th, String str, String str2, Object... objArr) {
        a.f(th, str, str2, objArr);
    }

    public static void d(String str, String str2, Object... objArr) {
        a.a(str, str2, objArr);
    }

    public static boolean e() {
        return b;
    }

    public static void f(f fVar) {
        if (fVar == null) {
            throw new NullPointerException("Logger may not be null.");
        }
        a = fVar;
    }

    public static void g(boolean z) {
        b = z;
    }

    public static void h(String str, String str2, Object... objArr) {
        a.e(str, str2, objArr);
    }

    public static void i(Throwable th, String str, String str2, Object... objArr) {
        a.b(th, str, str2, objArr);
    }
}
