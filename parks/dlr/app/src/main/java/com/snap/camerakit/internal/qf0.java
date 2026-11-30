package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qf0 extends AtomicReference implements ik3, gc0 {
    public final ik3 a;
    public gc0 b;

    public qf0(ik3 ik3Var) {
        this.a = ik3Var;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        this.a.a(obj);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void c(gc0 gc0Var) {
        if (d04.a(this.b, gc0Var)) {
            this.b = gc0Var;
            this.a.c(this);
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.b.o();
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Throwable th) {
        d04.a((AtomicReference) this);
        this.a.a(th);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a() {
        d04.a((AtomicReference) this);
        this.a.a();
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        this.b.c();
        d04.a((AtomicReference) this);
    }
}
