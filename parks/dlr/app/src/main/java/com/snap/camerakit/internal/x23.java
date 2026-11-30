package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class x23 extends AtomicReference implements k41, gc0 {
    public final lu a = new lu();
    public final k41 b;

    public x23(k41 k41Var) {
        this.b = k41Var;
    }

    @Override // com.snap.camerakit.internal.k41
    public final void a(Throwable th) {
        this.b.a(th);
    }

    @Override // com.snap.camerakit.internal.k41
    public final void b(Object obj) {
        this.b.b(obj);
    }

    @Override // com.snap.camerakit.internal.k41
    public final void c(gc0 gc0Var) {
        d04.c(this, gc0Var);
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return d04.a((gc0) get());
    }

    @Override // com.snap.camerakit.internal.k41
    public final void a() {
        this.b.a();
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        d04.a((AtomicReference) this);
        lu luVar = this.a;
        luVar.getClass();
        d04.a((AtomicReference) luVar);
    }
}
