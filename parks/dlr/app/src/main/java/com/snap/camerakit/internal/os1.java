package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class os1 implements lk {
    public final cu0 a;

    public os1(cu0 cu0Var) {
        this.a = cu0Var;
    }

    @Override // com.snap.camerakit.internal.lk
    public final q0 a(v36 v36Var) {
        vc0.j(v36Var, "fallbackPolicy");
        return new m81(this, v36Var);
    }

    @Override // com.snap.camerakit.internal.lk
    public final ha read() {
        return new ri1(new m81(this, yj5.a));
    }
}
