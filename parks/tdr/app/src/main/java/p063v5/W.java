package p063v5;

import java.util.Iterator;
import p059u5.m;

/* JADX INFO: compiled from: TransformedIterator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
abstract class W<F, T> implements Iterator<T> {
    final Iterator<? extends F> a;

    W(Iterator<? extends F> it) {
        this.a = (Iterator) m.j(it);
    }

    abstract T a(F f);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a.hasNext();
    }

    @Override // java.util.Iterator
    public final T next() {
        return a(this.a.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.a.remove();
    }
}
