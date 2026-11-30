package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class gf extends wj0 {
    public final ArrayList a;

    public gf(ArrayList arrayList) {
        this.a = arrayList;
    }

    @Override // com.snap.camerakit.internal.wj0
    public final void l(k41 k41Var) {
        at2[] at2VarArr = new at2[8];
        try {
            int i = 0;
            for (at2 at2Var : this.a) {
                if (at2Var == null) {
                    Throwable nullPointerException = new NullPointerException("One of the sources is null");
                    k41Var.c(m16.INSTANCE);
                    k41Var.a(nullPointerException);
                    return;
                } else {
                    if (i == at2VarArr.length) {
                        at2VarArr = (at2[]) Arrays.copyOf(at2VarArr, (i >> 2) + i);
                    }
                    int i2 = i + 1;
                    at2VarArr[i] = at2Var;
                    i = i2;
                }
            }
            if (i == 0) {
                k41Var.c(m16.INSTANCE);
                k41Var.a();
                return;
            }
            if (i == 1) {
                ((wj0) at2VarArr[0]).i(new dk0(k41Var, new g5(this)));
                return;
            }
            wy5 wy5Var = new wy5(k41Var, i);
            k41Var.c(wy5Var);
            for (int i3 = 0; i3 < i && !wy5Var.o(); i3++) {
                ((wj0) at2VarArr[i3]).i(wy5Var.c[i3]);
            }
        } catch (Throwable th) {
            lc4.a(th);
            k41Var.c(m16.INSTANCE);
            k41Var.a(th);
        }
    }
}
