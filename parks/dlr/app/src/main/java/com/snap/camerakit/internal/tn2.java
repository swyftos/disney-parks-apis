package com.snap.camerakit.internal;

import java.io.IOException;
import java.util.Iterator;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class tn2 implements Iterator {
    public final su0 a;
    public final /* synthetic */ zx2 b;

    public tn2(zx2 zx2Var, su0 su0Var) {
        this.b = zx2Var;
        this.a = su0Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return this.b.c.a((byte[]) this.a.next());
    }

    @Override // java.util.Iterator
    public final void remove() throws IOException {
        this.a.remove();
    }
}
