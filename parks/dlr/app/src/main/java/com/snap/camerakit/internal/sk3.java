package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class sk3 implements pq2 {
    public final /* synthetic */ qh4 a;

    public sk3(qh4 qh4Var) {
        this.a = qh4Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        t92 t92Var = (t92) obj;
        vc0.j(t92Var, "remoteAssetRequest");
        gl0 gl0Var = t92Var.a;
        tb0 tb0Var = t92Var.b;
        kw0 kw0Var = t92Var.c;
        kw0 kw0Var2 = t92Var.d;
        wj0 wj0VarA = this.a.b.a(gl0Var, tb0Var, kw0Var2, kw0Var, t92Var.e, t92Var.f);
        wj0VarA.getClass();
        return new sx3(wj0VarA, wz2.a).m(new u93(gl0Var, tb0Var, kw0Var, kw0Var2)).h(new qz1(gl0Var, tb0Var, kw0Var, kw0Var2, ea4.a)).y();
    }
}
