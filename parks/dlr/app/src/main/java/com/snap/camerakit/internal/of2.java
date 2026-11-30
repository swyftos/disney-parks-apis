package com.snap.camerakit.internal;

import java.net.URI;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class of2 implements yd1 {
    public final yd1 a;
    public final yb b;
    public final yd1 c;
    public final yd1 d;
    public final jm e;
    public final r15 f;
    public final n56 g;
    public final f2 h;
    public final yw i;

    public of2(yd1 yd1Var, yb ybVar, yd1 yd1Var2, yd1 yd1Var3, jm jmVar, r15 r15Var, n56 n56Var, f2 f2Var, yw ywVar) {
        this.a = yd1Var;
        this.b = ybVar;
        this.c = yd1Var2;
        this.d = yd1Var3;
        this.e = jmVar;
        this.f = r15Var;
        this.g = n56Var;
        this.h = f2Var;
        this.i = ywVar;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        URI uri = (URI) this.a.get();
        e11 e11Var = (e11) this.b.get();
        tg5 tg5Var = (tg5) this.c.get();
        nj1 nj1Var = (nj1) this.d.get();
        cs1 cs1Var = (cs1) this.e.get();
        cs1 cs1Var2 = (cs1) this.f.get();
        hc hcVar = (hc) this.g.get();
        gs5 gs5Var = (gs5) this.h.get();
        yq5 yq5Var = (yq5) this.i.get();
        vc0.j(uri, "baseContentUri");
        vc0.j(tg5Var, "diskLruCacheLeaser");
        vc0.j(nj1Var, "disposeOnClose");
        wz1 wz1Var = new wz1(e11Var, new sw4(tg5Var), new cb1(uri), new a5(new l2("LensesContentComponent.Module#lensUserGeneratedRemoteAssetResourceResolver"), yq5Var.a), hcVar, gs5Var, 1, 3904);
        gv2 gv2Var = new gv2(a03.USER_GENERATED_ASSET, cs1Var, cs1Var2);
        st5 st5VarT = bd4.T(wz1Var);
        ei1 ei1Var = new ei1(gv2Var);
        st5VarT.d(ei1Var);
        nj1Var.a(ei1Var);
        return wz1Var;
    }
}
