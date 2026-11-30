package com.snap.camerakit.internal;

import com.snap.camerakit.extension.Extension;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class vg2 implements yd1 {
    public final pm0 a;
    public final yd1 b;

    public vg2(pm0 pm0Var, yd1 yd1Var) {
        this.a = pm0Var;
        this.b = yd1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        return tc.l((i42) this.a.a, (Extension.Registry) this.b.get());
    }
}
