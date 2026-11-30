package org.slf4j.helpers;

import java.io.ObjectStreamException;
import java.io.Serializable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public abstract class a implements Logger, Serializable {
    private static final long serialVersionUID = -2529255052481744503L;
    protected String a;

    private void g(hq0.b bVar, gq0.d dVar, String str, Object obj, Object obj2) {
        if (obj2 instanceof Throwable) {
            i(bVar, dVar, str, new Object[]{obj}, (Throwable) obj2);
        } else {
            i(bVar, dVar, str, new Object[]{obj, obj2}, null);
        }
    }

    private void h(hq0.b bVar, gq0.d dVar, String str, Object[] objArr) {
        Throwable thA = e.a(objArr);
        if (thA != null) {
            i(bVar, dVar, str, e.b(objArr), thA);
        } else {
            i(bVar, dVar, str, objArr, null);
        }
    }

    private void j(hq0.b bVar, gq0.d dVar, String str, Throwable th) {
        i(bVar, dVar, str, null, th);
    }

    private void k(hq0.b bVar, gq0.d dVar, String str, Object obj) {
        i(bVar, dVar, str, new Object[]{obj}, null);
    }

    @Override // org.slf4j.Logger
    public void debug(String str) {
        if (a()) {
            j(hq0.b.DEBUG, null, str, null);
        }
    }

    @Override // org.slf4j.Logger
    public void error(String str, Object obj) {
        if (d()) {
            k(hq0.b.ERROR, null, str, obj);
        }
    }

    @Override // org.slf4j.Logger
    public String getName() {
        return this.a;
    }

    protected abstract void i(hq0.b bVar, gq0.d dVar, String str, Object[] objArr, Throwable th);

    @Override // org.slf4j.Logger
    public void info(String str) {
        if (b()) {
            j(hq0.b.INFO, null, str, null);
        }
    }

    protected Object readResolve() throws ObjectStreamException {
        return LoggerFactory.getLogger(getName());
    }

    @Override // org.slf4j.Logger
    public void trace(String str) {
        if (f()) {
            j(hq0.b.TRACE, null, str, null);
        }
    }

    @Override // org.slf4j.Logger
    public void warn(String str) {
        if (e()) {
            j(hq0.b.WARN, null, str, null);
        }
    }

    @Override // org.slf4j.Logger
    public void debug(String str, Object obj) {
        if (a()) {
            k(hq0.b.DEBUG, null, str, obj);
        }
    }

    @Override // org.slf4j.Logger
    public void error(String str, Object obj, Object obj2) {
        if (d()) {
            g(hq0.b.ERROR, null, str, obj, obj2);
        }
    }

    @Override // org.slf4j.Logger
    public void info(String str, Object obj) {
        if (b()) {
            k(hq0.b.INFO, null, str, obj);
        }
    }

    @Override // org.slf4j.Logger
    public void trace(String str, Object obj) {
        if (f()) {
            k(hq0.b.TRACE, null, str, obj);
        }
    }

    @Override // org.slf4j.Logger
    public void warn(String str, Object obj) {
        if (e()) {
            k(hq0.b.WARN, null, str, obj);
        }
    }

    @Override // org.slf4j.Logger
    public void debug(String str, Object obj, Object obj2) {
        if (a()) {
            g(hq0.b.DEBUG, null, str, obj, obj2);
        }
    }

    @Override // org.slf4j.Logger
    public void error(String str, Object... objArr) {
        if (d()) {
            h(hq0.b.ERROR, null, str, objArr);
        }
    }

    @Override // org.slf4j.Logger
    public void info(String str, Object obj, Object obj2) {
        if (b()) {
            g(hq0.b.INFO, null, str, obj, obj2);
        }
    }

    @Override // org.slf4j.Logger
    public void trace(String str, Object obj, Object obj2) {
        if (f()) {
            g(hq0.b.TRACE, null, str, obj, obj2);
        }
    }

    @Override // org.slf4j.Logger
    public void warn(String str, Object obj, Object obj2) {
        if (e()) {
            g(hq0.b.WARN, null, str, obj, obj2);
        }
    }

    @Override // org.slf4j.Logger
    public void debug(String str, Object... objArr) {
        if (a()) {
            h(hq0.b.DEBUG, null, str, objArr);
        }
    }

    @Override // org.slf4j.Logger
    public void error(String str, Throwable th) {
        if (d()) {
            j(hq0.b.ERROR, null, str, th);
        }
    }

    @Override // org.slf4j.Logger
    public void warn(String str, Object... objArr) {
        if (e()) {
            h(hq0.b.WARN, null, str, objArr);
        }
    }

    @Override // org.slf4j.Logger
    public void debug(String str, Throwable th) {
        if (a()) {
            j(hq0.b.DEBUG, null, str, th);
        }
    }

    @Override // org.slf4j.Logger
    public void warn(String str, Throwable th) {
        if (e()) {
            j(hq0.b.WARN, null, str, th);
        }
    }
}
