package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class jj3 extends ae2 {
    public final ArrayList b;
    public final pq2 c;
    public final int d;

    public jj3(ArrayList arrayList, pq2 pq2Var, int i) {
        this.b = arrayList;
        this.c = pq2Var;
        this.d = i;
    }

    @Override // com.snap.camerakit.internal.ae2
    public final void B(ku3 ku3Var) {
        mx3[] mx3VarArr = new mx3[8];
        try {
            int i = 0;
            for (mx3 mx3Var : this.b) {
                if (i == mx3VarArr.length) {
                    mx3[] mx3VarArr2 = new mx3[(i >> 2) + i];
                    System.arraycopy(mx3VarArr, 0, mx3VarArr2, 0, i);
                    mx3VarArr = mx3VarArr2;
                }
                int i2 = i + 1;
                Objects.requireNonNull(mx3Var, "The Iterator returned a null Publisher");
                mx3VarArr[i] = mx3Var;
                i = i2;
            }
            if (i == 0) {
                ku3Var.d(bd0.INSTANCE);
                ku3Var.a();
                return;
            }
            if (i == 1) {
                mx3VarArr[0].b(new xq4(ku3Var, new i83(this)));
                return;
            }
            ho2 ho2Var = new ho2(ku3Var, this.c, i, this.d);
            ku3Var.d(ho2Var);
            py2[] py2VarArr = ho2Var.c;
            for (int i3 = 0; i3 < i && !ho2Var.k && !ho2Var.i; i3++) {
                mx3VarArr[i3].b(py2VarArr[i3]);
            }
        } catch (Throwable th) {
            lc4.a(th);
            ku3Var.d(bd0.INSTANCE);
            ku3Var.a(th);
        }
    }
}
