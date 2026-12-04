package p063v5;

import java.util.Comparator;
import p059u5.g;
import p059u5.m;

/* JADX INFO: compiled from: Ordering.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class L<T> implements Comparator<T> {
    protected L() {
    }

    public static <T> L<T> b(Comparator<T> comparator) {
        return comparator instanceof L ? (L) comparator : new C1918l(comparator);
    }

    public static <C extends Comparable> L<C> c() {
        return I.a;
    }

    public <U extends T> L<U> a(Comparator<? super U> comparator) {
        return new C1920n(this, (Comparator) m.j(comparator));
    }

    @Override // java.util.Comparator
    public abstract int compare(T t, T t2);

    public <F> L<F> d(g<F, ? extends T> gVar) {
        return new C1913g(gVar, this);
    }

    public <S extends T> L<S> e() {
        return new S(this);
    }
}
