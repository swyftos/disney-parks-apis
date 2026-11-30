package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class k82 extends AtomicReference implements j73, gc0 {
    public final k41 a;
    public final ko1 b;

    public k82(k41 k41Var, ko1 ko1Var) {
        this.a = k41Var;
        this.b = ko1Var;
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
        this.b.i(new iy1(this, this.a));
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        d04.a((AtomicReference) this);
    }
}
