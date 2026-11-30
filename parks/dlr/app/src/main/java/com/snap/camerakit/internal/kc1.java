package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class kc1 implements yd1 {
    public final pm0 a;
    public final pm0 b;
    public final yd1 c;
    public final yd1 d;

    public kc1(pm0 pm0Var, pm0 pm0Var2, yd1 yd1Var, yd1 yd1Var2) {
        this.a = pm0Var;
        this.b = pm0Var2;
        this.c = yd1Var;
        this.d = yd1Var2;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        return (Consumer) vi0.c(tc.b((AtomicReference) this.a.a, (wh0) this.b.a, (cs1) this.c.get(), (cs1) this.d.get()));
    }
}
