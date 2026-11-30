package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class f50 extends AtomicReference implements j73, gc0 {
    public final /* synthetic */ cf0 a;

    public f50(cf0 cf0Var) {
        this.a = cf0Var;
    }

    @Override // com.snap.camerakit.internal.j73
    public final void a() {
        cf0 cf0Var = this.a;
        cf0Var.d.b(this);
        cf0Var.a();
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
        cf0 cf0Var = this.a;
        cf0Var.d.b(this);
        cf0Var.a(th);
    }
}
