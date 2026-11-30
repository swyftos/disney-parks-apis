package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class eb1 extends wj3 {
    public final dl1[] a;
    public final pq2 b;

    public eb1(dl1[] dl1VarArr, pq2 pq2Var) {
        this.a = dl1VarArr;
        this.b = pq2Var;
    }

    @Override // com.snap.camerakit.internal.wj3
    public final void v(p1 p1Var) {
        dl1[] dl1VarArr = this.a;
        int length = dl1VarArr.length;
        if (length == 1) {
            dl1VarArr[0].d(new z05(p1Var, new ug0(this)));
            return;
        }
        hr0 hr0Var = new hr0(p1Var, length, this.b);
        p1Var.c(hr0Var);
        for (int i = 0; i < length && !hr0Var.o(); i++) {
            dl1 dl1Var = dl1VarArr[i];
            if (dl1Var == null) {
                hr0Var.b(new NullPointerException("One of the sources is null"), i);
                return;
            }
            dl1Var.d(hr0Var.c[i]);
        }
    }
}
