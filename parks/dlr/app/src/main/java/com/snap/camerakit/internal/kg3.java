package com.snap.camerakit.internal;

import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class kg3 implements yd1 {
    public final pm0 a;
    public final yd1 b;
    public final nl1 c;

    public kg3(nl1 nl1Var, pm0 pm0Var, yd1 yd1Var) {
        this.a = pm0Var;
        this.b = yd1Var;
        this.c = nl1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        return vh1.c((Map) this.a.a, (Map) this.b.get(), (yq5) this.c.get());
    }
}
