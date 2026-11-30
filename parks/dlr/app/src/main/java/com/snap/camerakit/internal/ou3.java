package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ou3 implements mo2 {
    public final /* synthetic */ qy2 a;

    public ou3(qy2 qy2Var) {
        this.a = qy2Var;
    }

    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) {
        qz1 qz1Var = (qz1) obj;
        vc0.j(qz1Var, "descriptor");
        this.a.v().b().accept(qz1Var);
    }
}
