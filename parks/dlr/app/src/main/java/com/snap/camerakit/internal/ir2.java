package com.snap.camerakit.internal;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ir2 implements yd1 {
    public final pm0 a;
    public final yd1 b;
    public final yd1 c;
    public final yd1 d;

    public ir2(pm0 pm0Var, yd1 yd1Var, yd1 yd1Var2, yd1 yd1Var3) {
        this.a = pm0Var;
        this.b = yd1Var;
        this.c = yd1Var2;
        this.d = yd1Var3;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        Context context = (Context) this.a.a;
        ou4 ou4Var = (ou4) this.b.get();
        cs1 cs1Var = (cs1) this.c.get();
        yq5 yq5Var = (yq5) this.d.get();
        vc0.j(context, "context");
        vc0.j(ou4Var, "jsonSerializer");
        vc0.j(cs1Var, "businessMetricEventReporter");
        vc0.j(yq5Var, "schedulersProvider");
        return new km1(new jw5(context), new d66(cs1Var), new em5(), ou4Var, new a5(new l2("DefaultSession.Module#sessionTracker"), yq5Var.a));
    }
}
