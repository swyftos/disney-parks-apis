package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class f83 implements pq2 {
    public final /* synthetic */ at3 a;

    public f83(at3 at3Var) {
        this.a = at3Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        wb0 wb0Var = (wb0) obj;
        vc0.j(wb0Var, "request");
        kw0 kw0Var = wb0Var.b;
        if (kw0Var instanceof tb0) {
            return yl.a(this.a.a, (tb0) kw0Var).A(new my2(this.a, wb0Var));
        }
        int i = ae2.a;
        return p44.b;
    }
}
