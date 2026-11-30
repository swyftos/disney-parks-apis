package com.snap.camerakit.internal;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class mc5 implements yd1 {
    public final pm0 a;
    public final po3 b;
    public final pm0 c;
    public final pm0 d;
    public final yd1 e;
    public final yd1 f;
    public final pm0 g;

    public mc5(pm0 pm0Var, po3 po3Var, pm0 pm0Var2, pm0 pm0Var3, yd1 yd1Var, yd1 yd1Var2, pm0 pm0Var4) {
        this.a = pm0Var;
        this.b = po3Var;
        this.c = pm0Var2;
        this.d = pm0Var3;
        this.e = yd1Var;
        this.f = yd1Var2;
        this.g = pm0Var4;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        cu0 cu0Var = (cu0) this.a.a;
        po3 po3Var = this.b;
        sl3 sl3Var = (sl3) this.c.a;
        i42 i42Var = (i42) this.d.a;
        gs5 gs5Var = (gs5) this.e.get();
        yq5 yq5Var = (yq5) this.f.get();
        Context context = (Context) this.g.a;
        vc0.j(po3Var, "channel");
        vc0.j(sl3Var, "libraryInfo");
        vc0.j(i42Var, "applicationInfo");
        vc0.j(gs5Var, "noNetworkTransformerProvider");
        vc0.j(yq5Var, "schedulersProvider");
        vc0.j(context, "context");
        if (cu0Var != null) {
            return cu0Var;
        }
        a5 a5Var = new a5(new l2("DefaultSession.Module#cofConfigurationMapProvider"), yq5Var.a);
        return new cu0(new yu3(po3Var), sl3Var, i42Var, a5Var, gs5Var, ec6.a, a.a, new y54(context));
    }
}
