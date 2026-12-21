package com.google.android.gms.internal.identity;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
abstract class S extends a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f26923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f26924b;

    protected S(int i10, int i11) {
        P.d(i11, i10, "index");
        this.f26923a = i10;
        this.f26924b = i11;
    }

    protected abstract Object a(int i10);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f26924b < this.f26923a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f26924b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f26924b;
        this.f26924b = i10 + 1;
        return a(i10);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f26924b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f26924b - 1;
        this.f26924b = i10;
        return a(i10);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f26924b - 1;
    }
}
