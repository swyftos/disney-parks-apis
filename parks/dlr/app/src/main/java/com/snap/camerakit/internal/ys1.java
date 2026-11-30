package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ys1 extends bd4 {
    public final qo2[] a;
    public final ArrayList b;
    public final pq2 c;
    public final int d;

    public ys1(qo2[] qo2VarArr, ArrayList arrayList, pq2 pq2Var, int i) {
        this.a = qo2VarArr;
        this.b = arrayList;
        this.c = pq2Var;
        this.d = i;
    }

    @Override // com.snap.camerakit.internal.bd4
    public final void d0(ik3 ik3Var) {
        int length;
        qo2[] qo2VarArr = this.a;
        if (qo2VarArr == null) {
            qo2VarArr = new qo2[8];
            try {
                length = 0;
                for (qo2 qo2Var : this.b) {
                    if (length == qo2VarArr.length) {
                        qo2[] qo2VarArr2 = new qo2[(length >> 2) + length];
                        System.arraycopy(qo2VarArr, 0, qo2VarArr2, 0, length);
                        qo2VarArr = qo2VarArr2;
                    }
                    int i = length + 1;
                    Objects.requireNonNull(qo2Var, "The Iterator returned a null ObservableSource");
                    qo2VarArr[length] = qo2Var;
                    length = i;
                }
            } catch (Throwable th) {
                lc4.a(th);
                ik3Var.c(m16.INSTANCE);
                ik3Var.a(th);
                return;
            }
        } else {
            length = qo2VarArr.length;
        }
        if (length == 0) {
            ik3Var.c(m16.INSTANCE);
            ik3Var.a();
            return;
        }
        dj1 dj1Var = new dj1(ik3Var, this.c, length, this.d);
        y81[] y81VarArr = dj1Var.c;
        int length2 = y81VarArr.length;
        dj1Var.a.c(dj1Var);
        for (int i2 = 0; i2 < length2 && !dj1Var.g && !dj1Var.f; i2++) {
            qo2VarArr[i2].d(y81VarArr[i2]);
        }
    }
}
