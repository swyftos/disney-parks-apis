package dq0;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public interface c {
    void a(String str, Object obj, Object obj2);

    void b(String str, Object obj, Object obj2);

    boolean c();

    void d(String str, Object obj, Object obj2);

    void debug(String str);

    void e(String str, Object... objArr);

    void error(String str, Throwable th);

    void f(String str, Throwable th);

    void g(String str, Object obj, Object obj2);

    String getName();

    void h(String str, Object obj);

    void i(String str, Object obj);

    void info(String str);

    boolean j();

    default boolean k(eq0.b bVar) {
        int i = bVar.toInt();
        if (i == 0) {
            return t();
        }
        if (i == 10) {
            return r();
        }
        if (i == 20) {
            return c();
        }
        if (i == 30) {
            return q();
        }
        if (i == 40) {
            return j();
        }
        throw new IllegalArgumentException("Level [" + bVar + "] not recognized.");
    }

    void l(String str, Object obj, Object obj2);

    void m(String str, Object obj);

    void n(String str, Object obj);

    void o(String str, Throwable th);

    void p(String str);

    boolean q();

    boolean r();

    void s(String str, Object... objArr);

    boolean t();

    void u(String str, Object... objArr);

    void v(String str, Object obj);

    void warn(String str);
}
