package p267u5;

import java.io.Serializable;
import p254t5.m;

/* JADX INFO: compiled from: NaturalOrdering.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class I extends L<Comparable<?>> implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final I f55105a = new I();

    private I() {
    }

    @Override // p267u5.L
    public <S extends Comparable<?>> L<S> e() {
        return Q.f55130a;
    }

    @Override // p267u5.L, java.util.Comparator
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
