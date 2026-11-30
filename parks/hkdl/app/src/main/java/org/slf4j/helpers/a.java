package org.slf4j.helpers;

import java.io.ObjectStreamException;
import java.io.Serializable;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public abstract class a implements dq0.c, Serializable {
    private static final long serialVersionUID = -2529255052481744503L;
    protected String a;

    private void A(eq0.b bVar, dq0.g gVar, String str, Object obj) {
        y(bVar, gVar, str, new Object[]{obj}, null);
    }

    private void w(eq0.b bVar, dq0.g gVar, String str, Object obj, Object obj2) {
        if (obj2 instanceof Throwable) {
            y(bVar, gVar, str, new Object[]{obj}, (Throwable) obj2);
        } else {
            y(bVar, gVar, str, new Object[]{obj, obj2}, null);
        }
    }

    private void x(eq0.b bVar, dq0.g gVar, String str, Object[] objArr) {
        Throwable thA = e.a(objArr);
        if (thA != null) {
            y(bVar, gVar, str, e.b(objArr), thA);
        } else {
            y(bVar, gVar, str, objArr, null);
        }
    }

    private void z(eq0.b bVar, dq0.g gVar, String str, Throwable th) {
        y(bVar, gVar, str, null, th);
    }

    @Override // dq0.c
    public void a(String str, Object obj, Object obj2) {
        if (r()) {
            w(eq0.b.DEBUG, null, str, obj, obj2);
        }
    }

    @Override // dq0.c
    public void b(String str, Object obj, Object obj2) {
        if (t()) {
            w(eq0.b.TRACE, null, str, obj, obj2);
        }
    }

    @Override // dq0.c
    public void d(String str, Object obj, Object obj2) {
        if (q()) {
            w(eq0.b.WARN, null, str, obj, obj2);
        }
    }

    @Override // dq0.c
    public void debug(String str) {
        if (r()) {
            z(eq0.b.DEBUG, null, str, null);
        }
    }

    @Override // dq0.c
    public void e(String str, Object... objArr) {
        if (j()) {
            x(eq0.b.ERROR, null, str, objArr);
        }
    }

    @Override // dq0.c
    public void error(String str, Throwable th) {
        if (j()) {
            z(eq0.b.ERROR, null, str, th);
        }
    }

    @Override // dq0.c
    public void f(String str, Throwable th) {
        if (q()) {
            z(eq0.b.WARN, null, str, th);
        }
    }

    @Override // dq0.c
    public void g(String str, Object obj, Object obj2) {
        if (c()) {
            w(eq0.b.INFO, null, str, obj, obj2);
        }
    }

    @Override // dq0.c
    public String getName() {
        return this.a;
    }

    @Override // dq0.c
    public void h(String str, Object obj) {
        if (c()) {
            A(eq0.b.INFO, null, str, obj);
        }
    }

    @Override // dq0.c
    public void i(String str, Object obj) {
        if (q()) {
            A(eq0.b.WARN, null, str, obj);
        }
    }

    @Override // dq0.c
    public void info(String str) {
        if (c()) {
            z(eq0.b.INFO, null, str, null);
        }
    }

    @Override // dq0.c
    public void l(String str, Object obj, Object obj2) {
        if (j()) {
            w(eq0.b.ERROR, null, str, obj, obj2);
        }
    }

    @Override // dq0.c
    public void m(String str, Object obj) {
        if (r()) {
            A(eq0.b.DEBUG, null, str, obj);
        }
    }

    @Override // dq0.c
    public void n(String str, Object obj) {
        if (j()) {
            A(eq0.b.ERROR, null, str, obj);
        }
    }

    @Override // dq0.c
    public void o(String str, Throwable th) {
        if (r()) {
            z(eq0.b.DEBUG, null, str, th);
        }
    }

    @Override // dq0.c
    public void p(String str) {
        if (t()) {
            z(eq0.b.TRACE, null, str, null);
        }
    }

    protected Object readResolve() throws ObjectStreamException {
        return dq0.e.m(getName());
    }

    @Override // dq0.c
    public void s(String str, Object... objArr) {
        if (q()) {
            x(eq0.b.WARN, null, str, objArr);
        }
    }

    @Override // dq0.c
    public void u(String str, Object... objArr) {
        if (r()) {
            x(eq0.b.DEBUG, null, str, objArr);
        }
    }

    @Override // dq0.c
    public void v(String str, Object obj) {
        if (t()) {
            A(eq0.b.TRACE, null, str, obj);
        }
    }

    @Override // dq0.c
    public void warn(String str) {
        if (q()) {
            z(eq0.b.WARN, null, str, null);
        }
    }

    protected abstract void y(eq0.b bVar, dq0.g gVar, String str, Object[] objArr, Throwable th);
}
