package p267u5;

import java.util.Iterator;
import p254t5.m;

/* JADX INFO: compiled from: TransformedIterator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
abstract class W<F, T> implements Iterator<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Iterator<? extends F> f55137a;

    W(Iterator<? extends F> it) {
        this.f55137a = (Iterator) m.j(it);
    }

    abstract T a(F f10);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f55137a.hasNext();
    }

    @Override // java.util.Iterator
    public final T next() {
        return a(this.f55137a.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f55137a.remove();
    }
}
