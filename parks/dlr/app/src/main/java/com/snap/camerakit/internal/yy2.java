package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class yy2 extends AtomicReference implements ik3, gc0 {
    public final ik3 a;
    public final AtomicReference b = new AtomicReference();

    public yy2(ik3 ik3Var) {
        this.a = ik3Var;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        this.a.a(obj);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void c(gc0 gc0Var) {
        d04.c(this.b, gc0Var);
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return d04.a((gc0) get());
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Throwable th) {
        this.a.a(th);
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        d04.a(this.b);
        d04.a((AtomicReference) this);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a() {
        this.a.a();
    }
}
