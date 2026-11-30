package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class db4 implements z04 {
    public final /* synthetic */ et4 a;

    public db4(et4 et4Var) {
        this.a = et4Var;
    }

    @Override // com.snap.camerakit.internal.z04
    public final bd4 a(xm0 xm0Var) {
        vc0.j(xm0Var, "payload");
        return ((z04) this.a.getValue()).a(xm0Var);
    }

    @Override // com.snap.camerakit.internal.z04
    public final gr b(xm0 xm0Var) {
        return ((z04) this.a.getValue()).b(xm0Var);
    }

    @Override // com.snap.camerakit.internal.z04
    public final wj0 c(fl2 fl2Var) {
        vc0.j(fl2Var, "request");
        return ((z04) this.a.getValue()).c(fl2Var);
    }
}
