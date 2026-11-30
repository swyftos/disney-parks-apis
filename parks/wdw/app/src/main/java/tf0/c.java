package tf0;

/* JADX INFO: loaded from: classes3.dex */
public final class c {
    private final String a;
    final a b;
    private final a.InterfaceC0199a c;

    c(String str, a aVar, a.InterfaceC0199a interfaceC0199a) {
        this.a = str;
        this.b = aVar;
        this.c = interfaceC0199a;
    }

    public static c m() {
        return r(f.b(), "");
    }

    public static c r(a aVar, String str) {
        return new c(str, aVar, aVar.a(str));
    }

    public void a(Object obj) {
        this.c.a(b.DEBUG, obj);
    }

    public void b(String str, Object obj) {
        this.c.b(b.DEBUG, str, obj);
    }

    public void c(String str, Object obj, Object obj2) {
        this.c.d(b.DEBUG, str, obj, obj2);
    }

    public void d(String str, Object... objArr) {
        this.c.e(b.DEBUG, str, objArr);
    }

    public void e(Object obj) {
        this.c.a(b.ERROR, obj);
    }

    public void f(String str, Object obj) {
        this.c.b(b.ERROR, str, obj);
    }

    public void g(String str, Object obj, Object obj2) {
        this.c.d(b.ERROR, str, obj, obj2);
    }

    public void h(String str, Object... objArr) {
        this.c.e(b.ERROR, str, objArr);
    }

    public void i(Object obj) {
        this.c.a(b.INFO, obj);
    }

    public void j(String str, Object obj) {
        this.c.b(b.INFO, str, obj);
    }

    public void k(String str, Object obj, Object obj2) {
        this.c.d(b.INFO, str, obj, obj2);
    }

    public boolean l(b bVar) {
        return this.c.c(bVar);
    }

    public void n(Object obj) {
        this.c.a(b.WARN, obj);
    }

    public void o(String str, Object obj) {
        this.c.b(b.WARN, str, obj);
    }

    public void p(String str, Object obj, Object obj2) {
        this.c.d(b.WARN, str, obj, obj2);
    }

    public void q(String str, Object... objArr) {
        this.c.e(b.WARN, str, objArr);
    }
}
