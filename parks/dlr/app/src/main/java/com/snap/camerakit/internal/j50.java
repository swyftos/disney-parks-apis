package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class j50 implements yd1 {
    public final pm0 a;
    public final yd1 b;
    public final yd1 c;
    public final pm0 d;

    public j50(pm0 pm0Var, pm0 pm0Var2, yd1 yd1Var, yd1 yd1Var2) {
        this.a = pm0Var;
        this.b = yd1Var;
        this.c = yd1Var2;
        this.d = pm0Var2;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        u26 u26Var = (u26) this.a.a;
        LensesComponent.Cache.Configuration configuration = (LensesComponent.Cache.Configuration) this.b.get();
        nj1 nj1Var = (nj1) this.c.get();
        z04 z04Var = (z04) this.d.a;
        vc0.j(u26Var, "lensesComponent");
        vc0.j(configuration, "cacheConfiguration");
        vc0.j(nj1Var, "disposeOnClose");
        j12 j12Var = i70.z;
        Set setSingleton = d30.a;
        Long lValueOf = Long.valueOf(configuration.getLensContentMaxSize());
        if (z04Var != null) {
            setSingleton = Collections.singleton(z04Var);
            vc0.i(setSingleton, "singleton(element)");
        }
        i70 i70Var = new i70(u26Var, lValueOf, setSingleton);
        nj1Var.a(ki1.b(i70Var));
        return i70Var;
    }
}
