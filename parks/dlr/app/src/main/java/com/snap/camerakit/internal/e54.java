package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class e54 implements b56 {
    public final /* synthetic */ b56 a;
    public final /* synthetic */ m42 b;

    public e54(b56 b56Var, m42 m42Var) {
        this.a = b56Var;
        this.b = m42Var;
    }

    @Override // com.snap.camerakit.internal.b56
    public final ae2 a(fv5 fv5Var) {
        vc0.j(fv5Var, "queryCriteria");
        ae2 ae2VarN = this.a.a(fv5Var).n(this.b);
        vc0.i(ae2VarN, "repository.query(queryCr…ria).compose(transformer)");
        return ae2VarN;
    }
}
