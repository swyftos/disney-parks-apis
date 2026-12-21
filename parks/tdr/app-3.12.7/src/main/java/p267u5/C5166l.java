package p267u5;

import java.io.Serializable;
import java.util.Comparator;
import p254t5.m;

/* JADX INFO: renamed from: u5.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ComparatorOrdering.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C5166l<T> extends L<T> implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Comparator<T> f55213a;

    C5166l(Comparator<T> comparator) {
        this.f55213a = (Comparator) m.j(comparator);
    }

    @Override // p267u5.L, java.util.Comparator
    public int compare(T t10, T t11) {
        return this.f55213a.compare(t10, t11);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C5166l) {
            return this.f55213a.equals(((C5166l) obj).f55213a);
        }
        return false;
    }

    public int hashCode() {
        return this.f55213a.hashCode();
    }

    public String toString() {
        return this.f55213a.toString();
    }
}
