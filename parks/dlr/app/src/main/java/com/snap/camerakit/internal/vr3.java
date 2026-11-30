package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class vr3 implements yd1 {
    public final bw5 a;
    public final pm0 b;
    public final pm0 c;

    public vr3(bw5 bw5Var, pm0 pm0Var, pm0 pm0Var2) {
        this.a = bw5Var;
        this.b = pm0Var;
        this.c = pm0Var2;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        bd4 bd4Var = (bd4) this.a.get();
        bd4 bd4Var2 = (bd4) this.b.a;
        bd4 bd4Var3 = (bd4) this.c.a;
        vc0.j(bd4Var2, "cameraSizeProperties");
        vc0.j(bd4Var3, "cameraScreenZones");
        return new j70(bd4Var, bd4Var2, bd4Var3);
    }
}
