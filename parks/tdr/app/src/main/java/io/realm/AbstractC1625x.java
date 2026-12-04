package io.realm;

import io.realm.internal.OsList;

/* JADX INFO: renamed from: io.realm.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ManagedListOperator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
abstract class AbstractC1625x<T> {
    final AbstractC1477a a;
    final OsList b;
    final Class<T> c;

    AbstractC1625x(AbstractC1477a abstractC1477a, OsList osList, Class<T> cls) {
        this.a = abstractC1477a;
        this.c = cls;
        this.b = osList;
    }

    private void b() {
        this.b.h();
    }

    public final void a(Object obj) {
        e(obj);
        if (obj == null) {
            b();
        } else {
            c(obj);
        }
    }

    protected abstract void c(Object obj);

    protected void d(int i) {
        int iT = t();
        if (i < 0 || iT < i) {
            throw new IndexOutOfBoundsException("Invalid index " + i + ", size is " + this.b.Y());
        }
    }

    protected abstract void e(Object obj);

    final void f() {
        this.b.q();
    }

    public abstract boolean g();

    public abstract T h(int i);

    public final OsList i() {
        return this.b;
    }

    public final void j(int i, T t) {
        e(t);
        if (t == null) {
            k(i);
        } else {
            l(i, t);
        }
    }

    protected void k(int i) {
        this.b.B(i);
    }

    protected abstract void l(int i, Object obj);

    public final boolean m() {
        return this.b.H();
    }

    public final boolean n() {
        return this.b.I();
    }

    final void o(int i) {
        this.b.J(i);
    }

    final void p() {
        this.b.K();
    }

    public final T q(int i, Object obj) {
        e(obj);
        T tH = h(i);
        if (obj == null) {
            r(i);
            return tH;
        }
        s(i, obj);
        return tH;
    }

    protected void r(int i) {
        this.b.S(i);
    }

    protected abstract void s(int i, Object obj);

    public final int t() {
        long jY = this.b.Y();
        if (jY < 2147483647L) {
            return (int) jY;
        }
        return Integer.MAX_VALUE;
    }
}
