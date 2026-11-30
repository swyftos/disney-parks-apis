package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class z64 implements yd1 {
    public final pm0 a;
    public final pm0 b;
    public final pm0 c;

    public z64(pm0 pm0Var, pm0 pm0Var2, pm0 pm0Var3) {
        this.a = pm0Var;
        this.b = pm0Var2;
        this.c = pm0Var3;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        a7 a7Var = (a7) this.a.a;
        sl3 sl3Var = (sl3) this.b.a;
        i42 i42Var = (i42) this.c.a;
        vc0.j(sl3Var, "libraryInfo");
        vc0.j(i42Var, "applicationInfo");
        return a7Var == null ? new a7(sl3Var, i42Var) : a7Var;
    }
}
