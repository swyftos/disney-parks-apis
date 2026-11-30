package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class in3 extends gy {
    public static final lc3[] c = new lc3[0];
    public static final lc3[] d = new lc3[0];
    public final AtomicReference a = new AtomicReference(d);
    public Throwable b;

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        if (obj == null) {
            throw z14.a("onNext called with a null value.");
        }
        er3 er3Var = z14.a;
        for (lc3 lc3Var : (lc3[]) this.a.get()) {
            if (!lc3Var.get()) {
                lc3Var.a.a(obj);
            }
        }
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void c(gc0 gc0Var) {
        if (this.a.get() == c) {
            gc0Var.c();
        }
    }

    @Override // com.snap.camerakit.internal.bd4
    public final void d0(ik3 ik3Var) {
        lc3[] lc3VarArr;
        lc3[] lc3VarArr2;
        lc3 lc3Var = new lc3(ik3Var, this);
        ik3Var.c(lc3Var);
        do {
            lc3VarArr = (lc3[]) this.a.get();
            if (lc3VarArr == c) {
                Throwable th = this.b;
                if (th != null) {
                    ik3Var.a(th);
                    return;
                } else {
                    ik3Var.a();
                    return;
                }
            }
            int length = lc3VarArr.length;
            lc3VarArr2 = new lc3[length + 1];
            System.arraycopy(lc3VarArr, 0, lc3VarArr2, 0, length);
            lc3VarArr2[length] = lc3Var;
        } while (!a0.d1.a(this.a, lc3VarArr, lc3VarArr2));
        if (lc3Var.get()) {
            z0(lc3Var);
        }
    }

    public final void z0(lc3 lc3Var) {
        lc3[] lc3VarArr;
        lc3[] lc3VarArr2;
        do {
            lc3VarArr = (lc3[]) this.a.get();
            if (lc3VarArr == c || lc3VarArr == d) {
                return;
            }
            int length = lc3VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (lc3VarArr[i] == lc3Var) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                lc3VarArr2 = d;
            } else {
                lc3[] lc3VarArr3 = new lc3[length - 1];
                System.arraycopy(lc3VarArr, 0, lc3VarArr3, 0, i);
                System.arraycopy(lc3VarArr, i + 1, lc3VarArr3, i, (length - i) - 1);
                lc3VarArr2 = lc3VarArr3;
            }
        } while (!a0.d1.a(this.a, lc3VarArr, lc3VarArr2));
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Throwable th) {
        if (th != null) {
            er3 er3Var = z14.a;
            Object obj = this.a.get();
            Object obj2 = c;
            if (obj == obj2) {
                ud0.g(th);
                return;
            }
            this.b = th;
            lc3[] lc3VarArr = (lc3[]) this.a.getAndSet(obj2);
            for (lc3 lc3Var : lc3VarArr) {
                if (lc3Var.get()) {
                    ud0.g(th);
                } else {
                    lc3Var.a.a(th);
                }
            }
            return;
        }
        throw z14.a("onError called with a null Throwable.");
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a() {
        Object obj = this.a.get();
        Object obj2 = c;
        if (obj == obj2) {
            return;
        }
        lc3[] lc3VarArr = (lc3[]) this.a.getAndSet(obj2);
        for (lc3 lc3Var : lc3VarArr) {
            if (!lc3Var.get()) {
                lc3Var.a.a();
            }
        }
    }
}
