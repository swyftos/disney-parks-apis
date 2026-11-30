package com.snap.camerakit.internal;

import android.content.Context;
import android.content.res.Resources;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qw5 implements yd1 {
    public final yd1 a;
    public final yd1 b;
    public final yd1 c;
    public final pm0 d;
    public final yd1 e;
    public final yd1 f;

    public qw5(yd1 yd1Var, yd1 yd1Var2, yd1 yd1Var3, pm0 pm0Var, yd1 yd1Var4, yd1 yd1Var5) {
        this.a = yd1Var;
        this.b = yd1Var2;
        this.c = yd1Var3;
        this.d = pm0Var;
        this.e = yd1Var4;
        this.f = yd1Var5;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        dk0.t tVar = (dk0.t) this.a.get();
        cu0 cu0Var = (cu0) this.b.get();
        wj3 wj3Var = (wj3) this.c.get();
        Context context = (Context) this.d.a;
        nj1 nj1Var = (nj1) this.e.get();
        yq5 yq5Var = (yq5) this.f.get();
        vc0.j(tVar, "legalProcessorSource");
        vc0.j(cu0Var, "cofConfigurationMapProvider");
        vc0.j(wj3Var, "childrenProtectionActRestricted");
        vc0.j(context, "context");
        vc0.j(nj1Var, "disposeOnClose");
        vc0.j(yq5Var, "schedulersProvider");
        Resources resources = context.getResources();
        vc0.i(resources, "context.resources");
        em0 em0Var = new em0(tVar, cu0Var, wj3Var, resources, new a5(new l2("DefaultSession.Module#defaultLegalProcessor"), yq5Var.a));
        nj1Var.a(em0Var);
        return em0Var;
    }
}
