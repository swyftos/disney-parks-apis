package com.snap.camerakit.internal;

import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hw2 implements yd1 {
    public final yd1 a;
    public final pm0 b;
    public final nl1 c;

    public hw2(nl1 nl1Var, pm0 pm0Var, yd1 yd1Var) {
        this.a = yd1Var;
        this.b = pm0Var;
        this.c = nl1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        return vh1.b((Map) this.a.get(), ((Long) this.b.a).longValue(), (yq5) this.c.get());
    }
}
