package p063v5;

import java.io.Serializable;
import p059u5.m;

/* JADX INFO: compiled from: ReverseNaturalOrdering.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class Q extends L<Comparable<?>> implements Serializable {
    static final Q a = new Q();

    private Q() {
    }

    @Override // p063v5.L
    public <S extends Comparable<?>> L<S> e() {
        return L.c();
    }

    @Override // p063v5.L, java.util.Comparator
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public int compare(Comparable<?> comparable, Comparable<?> comparable2) {
        m.j(comparable);
        if (comparable == comparable2) {
            return 0;
        }
        return comparable2.compareTo(comparable);
    }

    public String toString() {
        return "Ordering.natural().reverse()";
    }
}
