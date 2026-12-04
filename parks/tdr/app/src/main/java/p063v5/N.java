package p063v5;

import java.util.Objects;
import p059u5.m;

/* JADX INFO: compiled from: RegularImmutableList.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
class N<E> extends AbstractC1925t<E> {
    static final AbstractC1925t<Object> e = new N(new Object[0], 0);
    final transient Object[] c;
    private final transient int d;

    N(Object[] objArr, int i) {
        this.c = objArr;
        this.d = i;
    }

    @Override // p063v5.AbstractC1925t, p063v5.r
    int d(Object[] objArr, int i) {
        System.arraycopy(this.c, 0, objArr, i, this.d);
        return i + this.d;
    }

    @Override // p063v5.r
    Object[] g() {
        return this.c;
    }

    @Override // java.util.List
    public E get(int i) {
        m.h(i, this.d);
        E e2 = (E) this.c[i];
        Objects.requireNonNull(e2);
        return e2;
    }

    @Override // p063v5.r
    int h() {
        return this.d;
    }

    @Override // p063v5.r
    int i() {
        return 0;
    }

    @Override // p063v5.r
    boolean j() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.d;
    }
}
