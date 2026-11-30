package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class lz2 implements b56 {
    public final /* synthetic */ b56 a;
    public final /* synthetic */ uh4 b;

    public lz2(b56 b56Var, uh4 uh4Var) {
        this.a = b56Var;
        this.b = uh4Var;
    }

    @Override // com.snap.camerakit.internal.b56
    public final ae2 a(fv5 fv5Var) {
        vc0.j(fv5Var, "queryCriteria");
        ae2 ae2VarA = this.a.a(fv5Var);
        final uh4 uh4Var = this.b;
        return ae2VarA.A(new pq2() { // from class: com.snap.camerakit.internal.er4
            @Override // com.snap.camerakit.internal.pq2
            public final /* synthetic */ Object a(Object obj) {
                return uh4Var.a(obj);
            }
        });
    }
}
