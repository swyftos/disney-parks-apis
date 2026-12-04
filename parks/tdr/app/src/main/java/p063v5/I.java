package p063v5;

import java.io.Serializable;
import p059u5.m;

/* JADX INFO: compiled from: NaturalOrdering.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class I extends L<Comparable<?>> implements Serializable {
    static final I a = new I();

    private I() {
    }

    @Override // p063v5.L
    public <S extends Comparable<?>> L<S> e() {
        return Q.a;
    }

    @Override // p063v5.L, java.util.Comparator
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public int compare(Comparable<?> comparable, Comparable<?> comparable2) {
        m.j(comparable);
        m.j(comparable2);
        return comparable.compareTo(comparable2);
    }

    public String toString() {
        return "Ordering.natural()";
    }
}
