package p063v5;

import p059u5.m;

/* JADX INFO: compiled from: SingletonImmutableSet.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class V<E> extends AbstractC1927v<E> {
    final transient E c;

    V(E e) {
        this.c = (E) m.j(e);
    }

    @Override // p063v5.AbstractC1927v, p063v5.r
    public AbstractC1925t<E> a() {
        return AbstractC1925t.C(this.c);
    }

    @Override // p063v5.r, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return this.c.equals(obj);
    }

    @Override // p063v5.r
    int d(Object[] objArr, int i) {
        objArr[i] = this.c;
        return i + 1;
    }

    @Override // p063v5.AbstractC1927v, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.c.hashCode();
    }

    @Override // p063v5.r
    boolean j() {
        return false;
    }

    @Override // p063v5.AbstractC1927v, p063v5.r, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: k */
    public Y<E> iterator() {
        return C1929x.p(this.c);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return '[' + this.c.toString() + ']';
    }
}
