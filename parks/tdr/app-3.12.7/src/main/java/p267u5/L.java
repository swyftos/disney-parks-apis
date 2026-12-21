package p267u5;

import java.util.Comparator;
import p254t5.g;
import p254t5.m;

/* JADX INFO: compiled from: Ordering.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class L<T> implements Comparator<T> {
    protected L() {
    }

    public static <T> L<T> b(Comparator<T> comparator) {
        return comparator instanceof L ? (L) comparator : new C5166l(comparator);
    }

    public static <C extends Comparable> L<C> c() {
        return I.f55105a;
    }

    public <U extends T> L<U> a(Comparator<? super U> comparator) {
        return new C5168n(this, (Comparator) m.j(comparator));
    }

    @Override // java.util.Comparator
    public abstract int compare(T t10, T t11);

    public <F> L<F> d(g<F, ? extends T> gVar) {
        return new C5161g(gVar, this);
    }

    public <S extends T> L<S> e() {
        return new S(this);
    }
}
