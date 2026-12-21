package p267u5;

import p254t5.m;

/* JADX INFO: compiled from: SingletonImmutableSet.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class V<E> extends AbstractC5175v<E> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final transient E f55136c;

    V(E e10) {
        this.f55136c = (E) m.j(e10);
    }

    @Override // p267u5.AbstractC5175v, p267u5.r
    public AbstractC5173t<E> a() {
        return AbstractC5173t.C(this.f55136c);
    }

    @Override // p267u5.r, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return this.f55136c.equals(obj);
    }

    @Override // p267u5.r
    int d(Object[] objArr, int i10) {
        objArr[i10] = this.f55136c;
        return i10 + 1;
    }

    @Override // p267u5.AbstractC5175v, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f55136c.hashCode();
    }

    @Override // p267u5.r
    boolean j() {
        return false;
    }

    @Override // p267u5.AbstractC5175v, p267u5.r, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: k */
    public Y<E> iterator() {
        return C5177x.p(this.f55136c);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return '[' + this.f55136c.toString() + ']';
    }
}
