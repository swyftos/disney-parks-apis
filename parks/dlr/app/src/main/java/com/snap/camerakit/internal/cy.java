package com.snap.camerakit.internal;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class cy implements yd1 {
    public final pm0 a;
    public final yd1 b;
    public final yd1 c;
    public final yd1 d;

    public cy(pm0 pm0Var, yd1 yd1Var, yd1 yd1Var2, yd1 yd1Var3) {
        this.a = pm0Var;
        this.b = yd1Var;
        this.c = yd1Var2;
        this.d = yd1Var3;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        Context context = (Context) this.a.a;
        yq5 yq5Var = (yq5) this.b.get();
        wj3 wj3Var = (wj3) this.c.get();
        cs1 cs1Var = (cs1) this.d.get();
        vc0.j(context, "context");
        vc0.j(yq5Var, "schedulersProvider");
        vc0.j(wj3Var, "sessionConfiguration");
        vc0.j(cs1Var, "operationalMetricEventReporter");
        return wj3Var.f(new h62(yp0.b(new bg2(context), new a5(new l2("DefaultSession.Module#optInAppVendorId"), yq5Var.a), av.b), cs1Var));
    }
}
