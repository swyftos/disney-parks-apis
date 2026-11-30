package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class d95 extends AtomicReference implements j73, gc0 {
    public final j73 a;
    public final ep4 b;

    public d95(j73 j73Var, ep4 ep4Var) {
        this.a = j73Var;
        this.b = ep4Var;
    }

    @Override // com.snap.camerakit.internal.j73
    public final void a(Throwable th) {
        this.a.a(th);
    }

    @Override // com.snap.camerakit.internal.j73
    public final void c(gc0 gc0Var) {
        if (d04.c(this, gc0Var)) {
            this.a.c(this);
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return d04.a((gc0) get());
    }

    @Override // com.snap.camerakit.internal.j73
    public final void a() {
        this.b.m(new dz4(this, this.a));
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        d04.a((AtomicReference) this);
    }
}
