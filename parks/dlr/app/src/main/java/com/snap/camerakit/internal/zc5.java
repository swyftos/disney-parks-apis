package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class zc5 implements pq2 {
    public final /* synthetic */ hr a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ pa1 c;

    public zc5(hr hrVar, boolean z, pa1 pa1Var) {
        this.a = hrVar;
        this.b = z;
        this.c = pa1Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        ((Boolean) obj).getClass();
        g42 g42VarJ0 = bd4.j0(new fg1(2, this.a.d));
        return this.b ? this.c.z(new c35(g42VarJ0)) : g42VarJ0;
    }
}
