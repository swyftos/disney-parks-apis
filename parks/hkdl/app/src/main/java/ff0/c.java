package ff0;

import com.coroutines.MMEConstants;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class c {
    private final String a;
    final a b;
    private final a.InterfaceC0064a c;

    c(String str, a aVar, a.InterfaceC0064a interfaceC0064a) {
        this.a = str;
        this.b = aVar;
        this.c = interfaceC0064a;
    }

    public static c m() {
        return r(f.b(), MMEConstants.EMPTY);
    }

    public static c r(a aVar, String str) {
        return new c(str, aVar, aVar.a(str));
    }

    public void a(Object obj) {
        this.c.b(b.DEBUG, obj);
    }

    public void b(String str, Object obj) {
        this.c.a(b.DEBUG, str, obj);
    }

    public void c(String str, Object obj, Object obj2) {
        this.c.d(b.DEBUG, str, obj, obj2);
    }

    public void d(String str, Object... objArr) {
        this.c.c(b.DEBUG, str, objArr);
    }

    public void e(Object obj) {
        this.c.b(b.ERROR, obj);
    }

    public void f(String str, Object obj) {
        this.c.a(b.ERROR, str, obj);
    }

    public void g(String str, Object obj, Object obj2) {
        this.c.d(b.ERROR, str, obj, obj2);
    }

    public void h(String str, Object... objArr) {
        this.c.c(b.ERROR, str, objArr);
    }

    public void i(Object obj) {
        this.c.b(b.INFO, obj);
    }

    public void j(String str, Object obj) {
        this.c.a(b.INFO, str, obj);
    }

    public void k(String str, Object obj, Object obj2) {
        this.c.d(b.INFO, str, obj, obj2);
    }

    public boolean l(b bVar) {
        return this.c.e(bVar);
    }

    public void n(Object obj) {
        this.c.b(b.WARN, obj);
    }

    public void o(String str, Object obj) {
        this.c.a(b.WARN, str, obj);
    }

    public void p(String str, Object obj, Object obj2) {
        this.c.d(b.WARN, str, obj, obj2);
    }

    public void q(String str, Object... objArr) {
        this.c.c(b.WARN, str, objArr);
    }
}
