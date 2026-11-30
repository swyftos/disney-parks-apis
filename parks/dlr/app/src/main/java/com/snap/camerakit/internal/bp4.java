package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class bp4 extends bd4 {
    public final xz0 a;
    public final mo2 b;
    public final AtomicInteger c = new AtomicInteger();

    public bp4(xz0 xz0Var, mo2 mo2Var) {
        this.a = xz0Var;
        this.b = mo2Var;
    }

    @Override // com.snap.camerakit.internal.bd4
    public final void d0(ik3 ik3Var) {
        this.a.d(ik3Var);
        if (this.c.incrementAndGet() == 1) {
            this.a.y0(this.b);
        }
    }
}
