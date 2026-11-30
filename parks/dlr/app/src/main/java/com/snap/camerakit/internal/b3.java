package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class b3 implements yd1 {
    public final yd1 a;
    public final yd1 b;

    public b3(yd1 yd1Var, yd1 yd1Var2) {
        this.a = yd1Var;
        this.b = yd1Var2;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        rd0 rd0Var = (rd0) this.a.get();
        fk1 fk1VarB0 = rd0Var != null ? bd4.T(rd0Var).q0(zh4.a).O(new yr4(this.b)).r0().B0() : null;
        return fk1VarB0 == null ? lt5.a : fk1VarB0;
    }
}
