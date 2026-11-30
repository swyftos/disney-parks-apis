package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wj2 implements b31 {
    public final /* synthetic */ ca a;

    public wj2(ca caVar) {
        this.a = caVar;
    }

    @Override // com.snap.camerakit.internal.b31
    public final boolean b(Object obj) {
        c55 c55Var = (c55) obj;
        vc0.j(c55Var, "request");
        return vc0.f(c55Var.a(), this.a.a);
    }
}
