package com.snap.camerakit.internal;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class g13 implements yd1 {
    public final pm0 a;
    public final yd1 b;

    public g13(pm0 pm0Var, yd1 yd1Var) {
        this.a = pm0Var;
        this.b = yd1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        Context context = (Context) this.a.a;
        zb3 zb3Var = (zb3) this.b.get();
        vc0.j(context, "context");
        vc0.j(zb3Var, "gles20Wrapper");
        return new d35(context, zb3Var);
    }
}
