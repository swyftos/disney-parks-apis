package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class mj4 implements pq2 {
    public final /* synthetic */ yj4 a;

    public mj4(yj4 yj4Var) {
        this.a = yj4Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        yw3 yw3Var = (yw3) this.a;
        String str = yw3Var.a;
        int i = yw3Var.b;
        int i2 = yw3Var.c;
        n8 n8Var = yw3Var.d;
        zr1 zr1Var = yw3Var.e;
        vc0.j(str, "text");
        vc0.j(n8Var, "keyboardType");
        vc0.j(zr1Var, "returnKeyType");
        return new yw3(str, i, i2, n8Var, zr1Var, zBooleanValue);
    }
}
