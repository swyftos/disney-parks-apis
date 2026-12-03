package p063v5;

import java.io.Serializable;
import p059u5.g;
import p059u5.k;
import p059u5.m;

/* JADX INFO: renamed from: v5.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ByFunctionOrdering.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C1913g<F, T> extends L<F> implements Serializable {
    final g<F, ? extends T> a;
    final L<T> b;

    C1913g(g<F, ? extends T> gVar, L<T> l) {
        this.a = (g) m.j(gVar);
        this.b = (L) m.j(l);
    }

    @Override // p063v5.L, java.util.Comparator
    public int compare(F f, F f2) {
        return this.b.compare(this.a.apply(f), this.a.apply(f2));
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1913g) {
            C1913g c1913g = (C1913g) obj;
            if (this.a.equals(c1913g.a) && this.b.equals(c1913g.b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return k.b(this.a, this.b);
    }

    public String toString() {
        return this.b + ".onResultOf(" + this.a + ")";
    }
}
