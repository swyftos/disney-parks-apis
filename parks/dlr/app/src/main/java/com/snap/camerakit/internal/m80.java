package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class m80 implements yd1 {
    public final pm0 a;
    public final yd1 b;
    public final yd1 c;

    public m80(pm0 pm0Var, yd1 yd1Var, yd1 yd1Var2) {
        this.a = pm0Var;
        this.b = yd1Var;
        this.c = yd1Var2;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        return tc.g((AtomicReference) this.a.a, (hx) this.b.get(), (bd4) this.c.get());
    }
}
