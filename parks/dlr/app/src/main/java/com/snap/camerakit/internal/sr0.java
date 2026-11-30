package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class sr0 extends m35 {
    public final wn1 a;

    public sr0(wn1 wn1Var) {
        this.a = wn1Var;
    }

    @Override // com.snap.camerakit.internal.m53
    public final nd0 e(rp3 rp3Var, v41 v41Var) {
        return this.a.v.e(rp3Var, v41Var);
    }

    @Override // com.snap.camerakit.internal.m53
    public final String f() {
        return this.a.v.f();
    }

    public final String toString() {
        return new lx0(getClass().getSimpleName()).a(this.a, "delegate").toString();
    }
}
