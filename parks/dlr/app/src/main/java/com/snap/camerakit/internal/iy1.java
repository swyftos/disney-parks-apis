package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class iy1 implements k41 {
    public final k82 a;
    public final k41 b;

    public iy1(k82 k82Var, k41 k41Var) {
        this.a = k82Var;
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
        d04.a((AtomicReference) this.a, gc0Var);
    }

    @Override // com.snap.camerakit.internal.k41
    public final void a() {
        this.b.a();
    }
}
