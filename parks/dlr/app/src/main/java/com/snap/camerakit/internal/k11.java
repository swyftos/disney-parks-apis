package com.snap.camerakit.internal;

import java.net.URI;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class k11 implements yd1 {
    public final yd1 a;
    public final yb b;
    public final yd1 c;
    public final qb5 d;
    public final tv5 e;
    public final yd1 f;
    public final jm g;
    public final r15 h;
    public final n56 i;
    public final f2 j;
    public final yw k;

    public k11(yd1 yd1Var, yb ybVar, yd1 yd1Var2, qb5 qb5Var, tv5 tv5Var, yd1 yd1Var3, jm jmVar, r15 r15Var, n56 n56Var, f2 f2Var, yw ywVar) {
        this.a = yd1Var;
        this.b = ybVar;
        this.c = yd1Var2;
        this.d = qb5Var;
        this.e = tv5Var;
        this.f = yd1Var3;
        this.g = jmVar;
        this.h = r15Var;
        this.i = n56Var;
        this.j = f2Var;
        this.k = ywVar;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        URI uri = (URI) this.a.get();
        e11 e11Var = (e11) this.b.get();
        tg5 tg5Var = (tg5) this.c.get();
        lk lkVar = (lk) this.d.get();
        ou4 ou4Var = (ou4) this.e.get();
        nj1 nj1Var = (nj1) this.f.get();
        cs1 cs1Var = (cs1) this.g.get();
        cs1 cs1Var2 = (cs1) this.h.get();
        hc hcVar = (hc) this.i.get();
        gs5 gs5Var = (gs5) this.j.get();
        yq5 yq5Var = (yq5) this.k.get();
        vc0.j(uri, "baseContentUri");
        vc0.j(tg5Var, "diskLruCacheLeaser");
        vc0.j(nj1Var, "disposeOnClose");
        a5 a5Var = new a5(new l2("LensesContentComponent.Module#lensDeviceDependentRemoteAssetResourceResolver"), yq5Var.a);
        wz1 wz1Var = new wz1(e11Var, new sw4(tg5Var), new r83(uri, lkVar, ou4Var, a5Var), a5Var, hcVar, gs5Var, 1, 3904);
        gv2 gv2Var = new gv2(a03.DEVICE_DEPENDENT_ASSET, cs1Var, cs1Var2);
        st5 st5VarT = bd4.T(wz1Var);
        ei1 ei1Var = new ei1(gv2Var);
        st5VarT.d(ei1Var);
        nj1Var.a(ei1Var);
        return wz1Var;
    }
}
