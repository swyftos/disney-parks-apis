package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class d52 implements cs1, gc0 {
    public final nj1 a;
    public final s44 b;

    public d52(wj3 wj3Var, nj1 nj1Var, f03 f03Var) {
        this.a = nj1Var;
        this.b = new s44(wj3Var.C(new xk1(f03Var)));
    }

    @Override // com.snap.camerakit.internal.cs1
    public final void a(Object obj) {
        sg4.a(this.b, this.a, new ru1(obj));
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        this.a.c();
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.a.b;
    }
}
