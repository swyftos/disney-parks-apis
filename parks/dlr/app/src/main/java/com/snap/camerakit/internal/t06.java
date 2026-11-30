package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class t06 implements pq2 {
    public final /* synthetic */ wk2 a;
    public final /* synthetic */ tb0 b;
    public final /* synthetic */ long c;

    public t06(wk2 wk2Var, tb0 tb0Var, long j) {
        this.a = wk2Var;
        this.b = tb0Var;
        this.c = j;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        qy2 qy2Var = (qy2) obj;
        vc0.j(qy2Var, "lensCore");
        return qy2Var.h().c().e(new uw4(this.b)).q0(v65.a).e0(this.a.h.e(vg5.a)).a0(Boolean.FALSE).q0(new tq5(this.a, this.c));
    }
}
