package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class jo4 extends m53 {
    public final m53 a;
    public final cc4 b;

    public jo4(m53 m53Var, cc4 cc4Var) {
        this.a = m53Var;
        this.b = (cc4) gt0.a(cc4Var, "interceptor");
    }

    @Override // com.snap.camerakit.internal.m53
    public final nd0 e(rp3 rp3Var, v41 v41Var) {
        return this.b.a(rp3Var, v41Var, this.a);
    }

    @Override // com.snap.camerakit.internal.m53
    public final String f() {
        return this.a.f();
    }
}
