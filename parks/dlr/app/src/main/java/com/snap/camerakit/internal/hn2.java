package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hn2 extends AtomicReference implements ik3 {
    public final jz0 a;
    public final nx2 b;

    public hn2(jz0 jz0Var, nx2 nx2Var) {
        this.a = jz0Var;
        this.b = nx2Var;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        this.a.a(obj);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void c(gc0 gc0Var) {
        d04.a(this, gc0Var);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Throwable th) {
        this.b.c();
        this.a.a(th);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a() {
        nx2 nx2Var = this.b;
        nx2Var.g = false;
        nx2Var.b();
    }
}
