package io.realm;

import io.realm.internal.OsList;

/* JADX INFO: renamed from: io.realm.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ManagedListOperator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
abstract class AbstractC3606x<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final AbstractC3452a f37508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final OsList f37509b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Class<T> f37510c;

    AbstractC3606x(AbstractC3452a abstractC3452a, OsList osList, Class<T> cls) {
        this.f37508a = abstractC3452a;
        this.f37510c = cls;
        this.f37509b = osList;
    }

    private void b() {
        this.f37509b.h();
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

    protected void d(int i10) {
        int iT = t();
        if (i10 < 0 || iT < i10) {
            throw new IndexOutOfBoundsException("Invalid index " + i10 + ", size is " + this.f37509b.Y());
        }
    }

    protected abstract void e(Object obj);

    final void f() {
        this.f37509b.q();
    }

    public abstract boolean g();

    public abstract T h(int i10);

    public final OsList i() {
        return this.f37509b;
    }

    public final void j(int i10, T t10) {
        e(t10);
        if (t10 == null) {
            k(i10);
        } else {
            l(i10, t10);
        }
    }

    protected void k(int i10) {
        this.f37509b.B(i10);
    }

    protected abstract void l(int i10, Object obj);

    public final boolean m() {
        return this.f37509b.H();
    }

    public final boolean n() {
        return this.f37509b.I();
    }

    final void o(int i10) {
        this.f37509b.J(i10);
    }

    final void p() {
        this.f37509b.K();
    }

    public final T q(int i10, Object obj) {
        e(obj);
        T tH = h(i10);
        if (obj == null) {
            r(i10);
            return tH;
        }
        s(i10, obj);
        return tH;
    }

    protected void r(int i10) {
        this.f37509b.S(i10);
    }

    protected abstract void s(int i10, Object obj);

    public final int t() {
        long jY = this.f37509b.Y();
        if (jY < 2147483647L) {
            return (int) jY;
        }
        return Integer.MAX_VALUE;
    }
}
