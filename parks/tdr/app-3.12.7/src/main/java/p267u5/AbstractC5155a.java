package p267u5;

import java.util.NoSuchElementException;
import p254t5.m;

/* JADX INFO: renamed from: u5.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractIndexedListIterator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
abstract class AbstractC5155a<E> extends Z<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f55138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f55139b;

    protected AbstractC5155a(int i10, int i11) {
        m.l(i11, i10);
        this.f55138a = i10;
        this.f55139b = i11;
    }

    protected abstract E a(int i10);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f55139b < this.f55138a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f55139b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final E next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f55139b;
        this.f55139b = i10 + 1;
        return a(i10);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f55139b;
    }

    @Override // java.util.ListIterator
    public final E previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f55139b - 1;
        this.f55139b = i10;
        return a(i10);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f55139b - 1;
    }
}
