package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class k74 implements pq2 {
    public final /* synthetic */ hi1 a;

    public k74(hi1 hi1Var) {
        this.a = hi1Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        tt4 tt4Var = (tt4) obj;
        vc0.j(tt4Var, "previewStateChanged");
        if (!tt4Var.b) {
            return bd4.j0(o00.g);
        }
        hi1 hi1Var = this.a;
        vc0.k(hi1Var, "$this$layoutChanges");
        return new br5(hi1Var).q0(new rw3(this.a));
    }
}
