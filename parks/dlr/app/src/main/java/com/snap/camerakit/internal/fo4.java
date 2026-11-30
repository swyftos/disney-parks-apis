package com.snap.camerakit.internal;

import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fo4 implements yd1 {
    public final yd1 a;
    public final pm0 b;
    public final pm0 c;
    public final yd1 d;

    public fo4(pm0 pm0Var, pm0 pm0Var2, yd1 yd1Var, yd1 yd1Var2) {
        this.a = yd1Var;
        this.b = pm0Var;
        this.c = pm0Var2;
        this.d = yd1Var2;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        return vh1.a((gy) this.a.get(), (bd4) this.b.a, (fv3) this.c.a, (Map) this.d.get());
    }
}
