package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class x93 extends ae2 {
    public final mx3[] b;
    public final px c;
    public final int d;

    public x93(mx3[] mx3VarArr, px pxVar, int i) {
        this.b = mx3VarArr;
        this.c = pxVar;
        this.d = i;
    }

    @Override // com.snap.camerakit.internal.ae2
    public final void B(ku3 ku3Var) {
        mx3[] mx3VarArr = this.b;
        int length = mx3VarArr.length;
        if (length == 0) {
            ku3Var.d(bd0.INSTANCE);
            ku3Var.a();
            return;
        }
        rp2 rp2Var = new rp2(ku3Var, this.c, length, this.d);
        ku3Var.d(rp2Var);
        zz2[] zz2VarArr = rp2Var.b;
        for (int i = 0; i < length && !rp2Var.f && rp2Var.e.get() == null; i++) {
            mx3VarArr[i].b(zz2VarArr[i]);
        }
    }
}
