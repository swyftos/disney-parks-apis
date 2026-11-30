package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class jy0 implements gc0 {
    public final /* synthetic */ jm2 a;
    public final /* synthetic */ z30 b;

    public jy0(jm2 jm2Var, z30 z30Var) {
        this.a = jm2Var;
        this.b = z30Var;
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        d04.a((AtomicReference) this.a);
        this.b.d = null;
    }

    public final void finalize() {
        this.b.c();
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.a.o();
    }
}
