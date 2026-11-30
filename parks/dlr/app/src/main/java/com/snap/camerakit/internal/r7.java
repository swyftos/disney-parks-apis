package com.snap.camerakit.internal;

import java.util.Iterator;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class r7 implements Iterator, y12 {
    public final Iterator a;
    public int b;

    public r7(uh uhVar) {
        this.a = uhVar.a.iterator();
        this.b = uhVar.b;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        while (this.b > 0 && this.a.hasNext()) {
            this.a.next();
            this.b--;
        }
        return this.a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        while (this.b > 0 && this.a.hasNext()) {
            this.a.next();
            this.b--;
        }
        return this.a.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
