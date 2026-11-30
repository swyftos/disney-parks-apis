package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class f44 implements yd1 {
    public final pm0 a;
    public final yd1 b;
    public final pm0 c;

    public f44(pm0 pm0Var, pm0 pm0Var2, yd1 yd1Var) {
        this.a = pm0Var;
        this.b = yd1Var;
        this.c = pm0Var2;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        return u24.h((u26) this.a.a, (bd4) this.b.get(), (AtomicReference) this.c.a);
    }
}
