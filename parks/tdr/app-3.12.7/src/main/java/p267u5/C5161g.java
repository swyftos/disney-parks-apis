package p267u5;

import java.io.Serializable;
import p254t5.g;
import p254t5.k;
import p254t5.m;

/* JADX INFO: renamed from: u5.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ByFunctionOrdering.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C5161g<F, T> extends L<F> implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final g<F, ? extends T> f55186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final L<T> f55187b;

    C5161g(g<F, ? extends T> gVar, L<T> l10) {
        this.f55186a = (g) m.j(gVar);
        this.f55187b = (L) m.j(l10);
    }

    @Override // p267u5.L, java.util.Comparator
    public int compare(F f10, F f11) {
        return this.f55187b.compare(this.f55186a.apply(f10), this.f55186a.apply(f11));
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C5161g) {
            C5161g c5161g = (C5161g) obj;
            if (this.f55186a.equals(c5161g.f55186a) && this.f55187b.equals(c5161g.f55187b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return k.b(this.f55186a, this.f55187b);
    }

    public String toString() {
        return this.f55187b + ".onResultOf(" + this.f55186a + ")";
    }
}
