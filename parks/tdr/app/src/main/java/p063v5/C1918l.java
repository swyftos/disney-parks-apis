package p063v5;

import java.io.Serializable;
import java.util.Comparator;
import p059u5.m;

/* JADX INFO: renamed from: v5.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ComparatorOrdering.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C1918l<T> extends L<T> implements Serializable {
    final Comparator<T> a;

    C1918l(Comparator<T> comparator) {
        this.a = (Comparator) m.j(comparator);
    }

    @Override // p063v5.L, java.util.Comparator
    public int compare(T t, T t2) {
        return this.a.compare(t, t2);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1918l) {
            return this.a.equals(((C1918l) obj).a);
        }
        return false;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return this.a.toString();
    }
}
