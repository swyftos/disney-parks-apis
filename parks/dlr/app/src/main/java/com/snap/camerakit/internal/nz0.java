package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class nz0 extends AtomicReference implements j73, gc0 {
    public final /* synthetic */ l91 a;

    public nz0(l91 l91Var) {
        this.a = l91Var;
    }

    @Override // com.snap.camerakit.internal.j73
    public final void a() {
        l91 l91Var = this.a;
        l91Var.d.b(this);
        l91Var.a();
    }

    @Override // com.snap.camerakit.internal.j73
    public final void c(gc0 gc0Var) {
        d04.c(this, gc0Var);
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return d04.a((gc0) get());
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        d04.a((AtomicReference) this);
    }

    @Override // com.snap.camerakit.internal.j73
    public final void a(Throwable th) {
        l91 l91Var = this.a;
        l91Var.d.b(this);
        l91Var.a(th);
    }
}
