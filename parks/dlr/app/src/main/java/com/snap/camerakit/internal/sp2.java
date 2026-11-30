package com.snap.camerakit.internal;

import android.content.Context;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class sp2 implements yd1 {
    public final pl5 a;
    public final pm0 b;
    public final yd1 c;
    public final jm d;

    public sp2(pl5 pl5Var, pm0 pm0Var, yd1 yd1Var, jm jmVar) {
        this.a = pl5Var;
        this.b = pm0Var;
        this.c = yd1Var;
        this.d = jmVar;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        Context context = (Context) this.a.get();
        long jLongValue = ((Long) this.b.a).longValue();
        hc hcVar = (hc) this.c.get();
        cs1 cs1Var = (cs1) this.d.get();
        vc0.j(hcVar, "lensContentCacheSizeRatio");
        return new tg5(new lu3(w24.a(zy4.NONE, new mr4(jLongValue, hcVar))), new m54(context), new nh4(new AtomicBoolean(false), cs1Var));
    }
}
