package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class at5 extends AtomicReference implements ik3, j73, gc0 {
    public final ik3 a;
    public bd4 b;

    public at5(ik3 ik3Var, bd4 bd4Var) {
        this.b = bd4Var;
        this.a = ik3Var;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        this.a.a(obj);
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        d04.a((AtomicReference) this);
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return d04.a((gc0) get());
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Throwable th) {
        this.a.a(th);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void c(gc0 gc0Var) {
        d04.a((AtomicReference) this, gc0Var);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a() {
        bd4 bd4Var = this.b;
        if (bd4Var == null) {
            this.a.a();
        } else {
            this.b = null;
            bd4Var.d(this);
        }
    }
}
