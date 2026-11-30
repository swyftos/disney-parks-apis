package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class a56 implements mx3 {
    public final AtomicReference a;
    public final f72 b;

    public a56(AtomicReference atomicReference, f72 f72Var) {
        this.a = atomicReference;
        this.b = f72Var;
    }

    @Override // com.snap.camerakit.internal.mx3
    public final void b(pi0 pi0Var) {
        u1 u1Var;
        d15[] d15VarArr;
        d15[] d15VarArr2;
        while (true) {
            u1Var = (u1) this.a.get();
            if (u1Var != null) {
                break;
            }
            try {
                u1 u1Var2 = new u1((cl5) this.b.get(), this.a);
                if (a0.d1.a(this.a, (Object) null, u1Var2)) {
                    u1Var = u1Var2;
                    break;
                }
            } catch (Throwable th) {
                lc4.a(th);
                pi0Var.d(bd0.INSTANCE);
                pi0Var.a(th);
                return;
            }
        }
        d15 d15Var = new d15(u1Var, pi0Var);
        pi0Var.d(d15Var);
        do {
            d15VarArr = (d15[]) u1Var.c.get();
            if (d15VarArr == u1.i) {
                break;
            }
            int length = d15VarArr.length;
            d15VarArr2 = new d15[length + 1];
            System.arraycopy(d15VarArr, 0, d15VarArr2, 0, length);
            d15VarArr2[length] = d15Var;
        } while (!a0.d1.a(u1Var.c, d15VarArr, d15VarArr2));
        if (d15Var.o()) {
            u1Var.b(d15Var);
        } else {
            u1Var.k();
            u1Var.a.b(d15Var);
        }
    }
}
