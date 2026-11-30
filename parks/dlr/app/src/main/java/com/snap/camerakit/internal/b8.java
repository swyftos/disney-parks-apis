package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class b8 implements ed0 {
    public final /* synthetic */ Object a;
    public final /* synthetic */ mt0 b;

    public b8(mt0 mt0Var, Object obj) {
        this.b = mt0Var;
        this.a = obj;
    }

    @Override // com.snap.camerakit.internal.ed0
    public final void a(zh5 zh5Var) {
        n63 n63Var = zh5Var.a;
        rp3 rp3Var = this.b.a;
        n63Var.e(rp3Var.d.a(this.a));
        zh5Var.a.flush();
    }
}
