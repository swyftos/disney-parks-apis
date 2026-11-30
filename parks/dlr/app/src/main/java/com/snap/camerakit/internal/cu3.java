package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class cu3 implements b56 {
    public final /* synthetic */ b56 a;
    public final /* synthetic */ bd4 b;

    public cu3(b56 b56Var, bd4 bd4Var) {
        this.a = b56Var;
        this.b = bd4Var;
    }

    @Override // com.snap.camerakit.internal.b56
    public final ae2 a(fv5 fv5Var) {
        vc0.j(fv5Var, "queryCriteria");
        return this.a.a(fv5Var).D(new hk3(this.b));
    }
}
