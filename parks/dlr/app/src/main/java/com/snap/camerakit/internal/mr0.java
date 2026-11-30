package com.snap.camerakit.internal;

import android.content.Context;
import java.net.URI;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class mr0 implements yd1 {
    public final pl5 a;
    public final yd1 b;
    public final yb c;
    public final pm0 d;
    public final yd1 e;
    public final yd1 f;
    public final jm g;
    public final r15 h;
    public final n56 i;
    public final f2 j;
    public final yw k;

    public mr0(pl5 pl5Var, yd1 yd1Var, yb ybVar, pm0 pm0Var, yd1 yd1Var2, yd1 yd1Var3, jm jmVar, r15 r15Var, n56 n56Var, f2 f2Var, yw ywVar) {
        this.a = pl5Var;
        this.b = yd1Var;
        this.c = ybVar;
        this.d = pm0Var;
        this.e = yd1Var2;
        this.f = yd1Var3;
        this.g = jmVar;
        this.h = r15Var;
        this.i = n56Var;
        this.j = f2Var;
        this.k = ywVar;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        Context context = (Context) this.a.get();
        URI uri = (URI) this.b.get();
        e11 e11Var = (e11) this.c.get();
        long jLongValue = ((Long) this.d.a).longValue();
        hc hcVar = (hc) this.e.get();
        nj1 nj1Var = (nj1) this.f.get();
        cs1 cs1Var = (cs1) this.g.get();
        cs1 cs1Var2 = (cs1) this.h.get();
        hc hcVar2 = (hc) this.i.get();
        gs5 gs5Var = (gs5) this.j.get();
        yq5 yq5Var = (yq5) this.k.get();
        vc0.j(uri, "baseContentUri");
        vc0.j(hcVar, "lensContentCacheSizeRatio");
        vc0.j(nj1Var, "disposeOnClose");
        wz1 wz1Var = new wz1(e11Var, new sw4(new tg5(new tz2(w24.a(zy4.NONE, new lp2(jLongValue, hcVar))), new r93(context), new pk3(new AtomicBoolean(false), cs1Var))), new a01(uri), new a5(new l2("LensesContentComponent.Module#lensContentResourceResolver"), yq5Var.a), hcVar2, gs5Var, 0, 4032);
        gv2 gv2Var = new gv2(a03.CONTENT, cs1Var, cs1Var2);
        st5 st5VarT = bd4.T(wz1Var);
        ei1 ei1Var = new ei1(gv2Var);
        st5VarT.d(ei1Var);
        nj1Var.a(ei1Var);
        return wz1Var;
    }
}
