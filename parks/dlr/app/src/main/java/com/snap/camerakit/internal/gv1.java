package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class gv1 extends wj3 {
    public final ArrayList a;
    public final qs2 b;

    public gv1(ArrayList arrayList, qs2 qs2Var) {
        this.a = arrayList;
        this.b = qs2Var;
    }

    @Override // com.snap.camerakit.internal.wj3
    public final void v(p1 p1Var) {
        dl1[] dl1VarArr = new dl1[8];
        try {
            int i = 0;
            for (dl1 dl1Var : this.a) {
                if (dl1Var == null) {
                    Throwable nullPointerException = new NullPointerException("One of the sources is null");
                    p1Var.c(m16.INSTANCE);
                    p1Var.a(nullPointerException);
                    return;
                } else {
                    if (i == dl1VarArr.length) {
                        dl1VarArr = (dl1[]) Arrays.copyOf(dl1VarArr, (i >> 2) + i);
                    }
                    int i2 = i + 1;
                    dl1VarArr[i] = dl1Var;
                    i = i2;
                }
            }
            if (i == 0) {
                Throwable noSuchElementException = new NoSuchElementException();
                p1Var.c(m16.INSTANCE);
                p1Var.a(noSuchElementException);
            } else {
                if (i == 1) {
                    dl1VarArr[0].d(new z05(p1Var, new ll1(this)));
                    return;
                }
                hr0 hr0Var = new hr0(p1Var, i, this.b);
                p1Var.c(hr0Var);
                for (int i3 = 0; i3 < i && !hr0Var.o(); i3++) {
                    dl1VarArr[i3].d(hr0Var.c[i3]);
                }
            }
        } catch (Throwable th) {
            lc4.a(th);
            p1Var.c(m16.INSTANCE);
            p1Var.a(th);
        }
    }
}
