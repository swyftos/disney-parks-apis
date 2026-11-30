package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class w01 extends bd4 {
    public final qo2[] a;
    public final pq2 b;
    public final int c;

    public w01(qo2[] qo2VarArr, pq2 pq2Var, int i) {
        this.a = qo2VarArr;
        this.b = pq2Var;
        this.c = i;
    }

    @Override // com.snap.camerakit.internal.bd4
    public final void d0(ik3 ik3Var) {
        qo2[] qo2VarArr = this.a;
        int length = qo2VarArr.length;
        if (length != 0) {
            new lg0(ik3Var, this.b, length).b(qo2VarArr, this.c);
        } else {
            ik3Var.c(m16.INSTANCE);
            ik3Var.a();
        }
    }
}
