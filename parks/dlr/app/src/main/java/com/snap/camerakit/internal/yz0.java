package com.snap.camerakit.internal;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class yz0 implements yd1 {
    public final yd1 a;
    public final yd1 b;
    public final yd1 c;
    public final yd1 d;
    public final ip2 e;
    public final z1 f;
    public final pm0 g;
    public final mk3 h;

    public yz0(yd1 yd1Var, yd1 yd1Var2, yd1 yd1Var3, yd1 yd1Var4, ip2 ip2Var, z1 z1Var, pm0 pm0Var, mk3 mk3Var) {
        this.a = yd1Var;
        this.b = yd1Var2;
        this.c = yd1Var3;
        this.d = yd1Var4;
        this.e = ip2Var;
        this.f = z1Var;
        this.g = pm0Var;
        this.h = mk3Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        bd4 bd4Var = (bd4) this.a.get();
        b56 b56Var = (b56) this.b.get();
        bd4 bd4Var2 = (bd4) this.c.get();
        bd4 bd4Var3 = (bd4) this.d.get();
        cs1 cs1Var = (cs1) this.e.get();
        yq5 yq5Var = (yq5) this.f.get();
        bd4 bd4Var4 = (bd4) this.g.a;
        Context context = (Context) this.h.get();
        vc0.j(bd4Var, "lensCore");
        vc0.j(b56Var, "mainLensRepository");
        vc0.j(bd4Var2, "cameraLifecycle");
        vc0.j(bd4Var3, "lensLoadingLatency");
        vc0.j(bd4Var4, "appInBackground");
        a5 a5Var = new a5(new l2("DefaultLensesComponent.Module#reportLensSwipes"), yq5Var.a);
        SharedPreferences sharedPreferences = context.getSharedPreferences("lens_usage_metrics", 0);
        vc0.i(sharedPreferences, "context.getSharedPrefere…PE, Context.MODE_PRIVATE)");
        return new un0(new l61(bd4Var, b56Var, bd4Var2, bd4Var3, cs1Var, a5Var, bd4Var4, sharedPreferences));
    }
}
