package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class j52 extends wj3 implements p1 {
    public static final xu1[] e = new xu1[0];
    public static final xu1[] f = new xu1[0];
    public Object c;
    public Throwable d;
    public final AtomicBoolean b = new AtomicBoolean();
    public final AtomicReference a = new AtomicReference(e);

    public final void E(xu1 xu1Var) {
        xu1[] xu1VarArr;
        xu1[] xu1VarArr2;
        do {
            xu1VarArr = (xu1[]) this.a.get();
            int length = xu1VarArr.length;
            if (length == 0) {
                return;
            }
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (xu1VarArr[i] == xu1Var) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                xu1VarArr2 = e;
            } else {
                xu1[] xu1VarArr3 = new xu1[length - 1];
                System.arraycopy(xu1VarArr, 0, xu1VarArr3, 0, i);
                System.arraycopy(xu1VarArr, i + 1, xu1VarArr3, i, (length - i) - 1);
                xu1VarArr2 = xu1VarArr3;
            }
        } while (!a0.d1.a(this.a, xu1VarArr, xu1VarArr2));
    }

    @Override // com.snap.camerakit.internal.p1
    public final void a(Throwable th) {
        if (th == null) {
            throw z14.a("onError called with a null Throwable.");
        }
        er3 er3Var = z14.a;
        if (!this.b.compareAndSet(false, true)) {
            ud0.g(th);
            return;
        }
        this.d = th;
        for (xu1 xu1Var : (xu1[]) this.a.getAndSet(f)) {
            xu1Var.a.a(th);
        }
    }

    @Override // com.snap.camerakit.internal.p1
    public final void b(Object obj) {
        if (obj == null) {
            throw z14.a("onSuccess called with a null value.");
        }
        er3 er3Var = z14.a;
        if (this.b.compareAndSet(false, true)) {
            this.c = obj;
            for (xu1 xu1Var : (xu1[]) this.a.getAndSet(f)) {
                xu1Var.a.b(obj);
            }
        }
    }

    @Override // com.snap.camerakit.internal.p1
    public final void c(gc0 gc0Var) {
        if (this.a.get() == f) {
            gc0Var.c();
        }
    }

    @Override // com.snap.camerakit.internal.wj3
    public final void v(p1 p1Var) {
        xu1[] xu1VarArr;
        xu1[] xu1VarArr2;
        xu1 xu1Var = new xu1(p1Var, this);
        p1Var.c(xu1Var);
        do {
            xu1VarArr = (xu1[]) this.a.get();
            if (xu1VarArr == f) {
                Throwable th = this.d;
                if (th != null) {
                    p1Var.a(th);
                    return;
                } else {
                    p1Var.b(this.c);
                    return;
                }
            }
            int length = xu1VarArr.length;
            xu1VarArr2 = new xu1[length + 1];
            System.arraycopy(xu1VarArr, 0, xu1VarArr2, 0, length);
            xu1VarArr2[length] = xu1Var;
        } while (!a0.d1.a(this.a, xu1VarArr, xu1VarArr2));
        if (xu1Var.o()) {
            E(xu1Var);
        }
    }
}
