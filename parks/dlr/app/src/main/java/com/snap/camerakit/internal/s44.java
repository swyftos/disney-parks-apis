package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class s44 extends wj3 implements p1 {
    public static final pt3[] f = new pt3[0];
    public static final pt3[] g = new pt3[0];
    public final wj3 a;
    public final AtomicInteger b = new AtomicInteger();
    public final AtomicReference c = new AtomicReference(f);
    public Object d;
    public Throwable e;

    public s44(wj3 wj3Var) {
        this.a = wj3Var;
    }

    public final void E(pt3 pt3Var) {
        pt3[] pt3VarArr;
        pt3[] pt3VarArr2;
        do {
            pt3VarArr = (pt3[]) this.c.get();
            int length = pt3VarArr.length;
            if (length == 0) {
                return;
            }
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (pt3VarArr[i] == pt3Var) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                pt3VarArr2 = f;
            } else {
                pt3[] pt3VarArr3 = new pt3[length - 1];
                System.arraycopy(pt3VarArr, 0, pt3VarArr3, 0, i);
                System.arraycopy(pt3VarArr, i + 1, pt3VarArr3, i, (length - i) - 1);
                pt3VarArr2 = pt3VarArr3;
            }
        } while (!a0.d1.a(this.c, pt3VarArr, pt3VarArr2));
    }

    @Override // com.snap.camerakit.internal.p1
    public final void a(Throwable th) {
        this.e = th;
        for (pt3 pt3Var : (pt3[]) this.c.getAndSet(g)) {
            if (!pt3Var.get()) {
                pt3Var.a.a(th);
            }
        }
    }

    @Override // com.snap.camerakit.internal.p1
    public final void b(Object obj) {
        this.d = obj;
        for (pt3 pt3Var : (pt3[]) this.c.getAndSet(g)) {
            if (!pt3Var.get()) {
                pt3Var.a.b(obj);
            }
        }
    }

    @Override // com.snap.camerakit.internal.p1
    public final void c(gc0 gc0Var) {
    }

    @Override // com.snap.camerakit.internal.wj3
    public final void v(p1 p1Var) {
        pt3[] pt3VarArr;
        pt3[] pt3VarArr2;
        pt3 pt3Var = new pt3(p1Var, this);
        p1Var.c(pt3Var);
        do {
            pt3VarArr = (pt3[]) this.c.get();
            if (pt3VarArr == g) {
                Throwable th = this.e;
                if (th != null) {
                    p1Var.a(th);
                    return;
                } else {
                    p1Var.b(this.d);
                    return;
                }
            }
            int length = pt3VarArr.length;
            pt3VarArr2 = new pt3[length + 1];
            System.arraycopy(pt3VarArr, 0, pt3VarArr2, 0, length);
            pt3VarArr2[length] = pt3Var;
        } while (!a0.d1.a(this.c, pt3VarArr, pt3VarArr2));
        if (pt3Var.get()) {
            E(pt3Var);
        }
        if (this.b.getAndIncrement() == 0) {
            this.a.d(this);
        }
    }
}
