package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class rb3 implements pq2 {
    public final /* synthetic */ l76 a;

    public rb3(l76 l76Var) {
        this.a = l76Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        mm2 mm2Var = (mm2) obj;
        vc0.j(mm2Var, "request");
        return mm2Var.a() instanceof q8 ? this.a.d.q0(new t13(mm2Var)) : bd4.j0(mm2Var);
    }
}
