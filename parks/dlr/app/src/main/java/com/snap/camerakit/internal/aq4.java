package com.snap.camerakit.internal;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class aq4 implements yd1 {
    public final pm0 a;
    public final mk3 b;
    public final z1 c;

    public aq4(pm0 pm0Var, mk3 mk3Var, z1 z1Var) {
        this.a = pm0Var;
        this.b = mk3Var;
        this.c = z1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        zh0 zh0Var = (zh0) this.a.a;
        Context context = (Context) this.b.get();
        yq5 yq5Var = (yq5) this.c.get();
        if (zh0Var != null) {
            return zh0Var;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("lens_persistence", 0);
        vc0.i(sharedPreferences, "context.getSharedPrefere…CE, Context.MODE_PRIVATE)");
        return new lv(sharedPreferences, new a5(new l2("DefaultLensesComponent.Module#persistenceRepository"), yq5Var.a));
    }
}
