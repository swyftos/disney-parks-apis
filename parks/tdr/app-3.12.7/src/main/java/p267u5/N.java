package p267u5;

import java.util.Objects;
import p254t5.m;

/* JADX INFO: compiled from: RegularImmutableList.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class N<E> extends AbstractC5173t<E> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final AbstractC5173t<Object> f55106e = new N(new Object[0], 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final transient Object[] f55107c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient int f55108d;

    N(Object[] objArr, int i10) {
        this.f55107c = objArr;
        this.f55108d = i10;
    }

    @Override // p267u5.AbstractC5173t, p267u5.r
    int d(Object[] objArr, int i10) {
        System.arraycopy(this.f55107c, 0, objArr, i10, this.f55108d);
        return i10 + this.f55108d;
    }

    @Override // p267u5.r
    Object[] g() {
        return this.f55107c;
    }

    @Override // java.util.List
    public E get(int i10) {
        m.h(i10, this.f55108d);
        E e10 = (E) this.f55107c[i10];
        Objects.requireNonNull(e10);
        return e10;
    }

    @Override // p267u5.r
    int h() {
        return this.f55108d;
    }

    @Override // p267u5.r
    int i() {
        return 0;
    }

    @Override // p267u5.r
    boolean j() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f55108d;
    }
}
