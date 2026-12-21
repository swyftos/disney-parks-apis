package p267u5;

import java.io.Serializable;
import p254t5.m;

/* JADX INFO: compiled from: ReverseOrdering.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class S<T> extends L<T> implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final L<? super T> f55131a;

    S(L<? super T> l10) {
        this.f55131a = (L) m.j(l10);
    }

    @Override // p267u5.L, java.util.Comparator
    public int compare(T t10, T t11) {
        return this.f55131a.compare(t11, t10);
    }

    @Override // p267u5.L
    public <S extends T> L<S> e() {
        return this.f55131a;
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof S) {
            return this.f55131a.equals(((S) obj).f55131a);
        }
        return false;
    }

    public int hashCode() {
        return -this.f55131a.hashCode();
    }

    public String toString() {
        return this.f55131a + ".reverse()";
    }
}
