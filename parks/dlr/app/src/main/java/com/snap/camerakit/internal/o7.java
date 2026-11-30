package com.snap.camerakit.internal;

import android.view.ViewStub;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class o7 implements pq2 {
    public final /* synthetic */ rh a;

    public o7(rh rhVar) {
        this.a = rhVar;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        ViewStub viewStub = (ViewStub) obj;
        vc0.j(viewStub, "viewStub");
        e34 e34VarB = this.a.b(viewStub);
        y22 y22Var = this.a.e;
        return y22Var != null ? e34VarB.W(new qz0(y22Var, rc0.b)) : e34VarB;
    }
}
