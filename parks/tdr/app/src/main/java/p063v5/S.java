package p063v5;

import java.io.Serializable;
import p059u5.m;

/* JADX INFO: compiled from: ReverseOrdering.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class S<T> extends L<T> implements Serializable {
    final L<? super T> a;

    S(L<? super T> l) {
        this.a = (L) m.j(l);
    }

    @Override // p063v5.L, java.util.Comparator
    public int compare(T t, T t2) {
        return this.a.compare(t2, t);
    }

    @Override // p063v5.L
    public <S extends T> L<S> e() {
        return this.a;
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof S) {
            return this.a.equals(((S) obj).a);
        }
        return false;
    }

    public int hashCode() {
        return -this.a.hashCode();
    }

    public String toString() {
        return this.a + ".reverse()";
    }
}
