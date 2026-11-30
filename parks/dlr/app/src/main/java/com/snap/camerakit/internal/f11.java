package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class f11 extends AtomicReference implements p1 {
    public final hr0 a;
    public final int b;

    public f11(hr0 hr0Var, int i) {
        this.a = hr0Var;
        this.b = i;
    }

    @Override // com.snap.camerakit.internal.p1
    public final void a(Throwable th) {
        this.a.b(th, this.b);
    }

    @Override // com.snap.camerakit.internal.p1
    public final void b(Object obj) {
        this.a.a(this.b, obj);
    }

    @Override // com.snap.camerakit.internal.p1
    public final void c(gc0 gc0Var) {
        d04.c(this, gc0Var);
    }
}
