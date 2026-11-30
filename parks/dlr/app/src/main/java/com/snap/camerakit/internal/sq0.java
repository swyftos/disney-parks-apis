package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class sq0 implements p1 {
    public final q01 a;
    public final p1 b;

    public sq0(q01 q01Var, p1 p1Var) {
        this.a = q01Var;
        this.b = p1Var;
    }

    @Override // com.snap.camerakit.internal.p1
    public final void a(Throwable th) {
        this.b.a(th);
    }

    @Override // com.snap.camerakit.internal.p1
    public final void b(Object obj) {
        this.b.b(obj);
    }

    @Override // com.snap.camerakit.internal.p1
    public final void c(gc0 gc0Var) {
        d04.a((AtomicReference) this.a, gc0Var);
    }
}
