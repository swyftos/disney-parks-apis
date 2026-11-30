package com.snap.camerakit.internal;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hr0 extends AtomicInteger implements gc0 {
    public final p1 a;
    public final pq2 b;
    public final f11[] c;
    public Object[] d;

    public hr0(p1 p1Var, int i, pq2 pq2Var) {
        super(i);
        this.a = p1Var;
        this.b = pq2Var;
        f11[] f11VarArr = new f11[i];
        for (int i2 = 0; i2 < i; i2++) {
            f11VarArr[i2] = new f11(this, i2);
        }
        this.c = f11VarArr;
        this.d = new Object[i];
    }

    public final void a(int i, Object obj) {
        Object[] objArr = this.d;
        if (objArr != null) {
            objArr[i] = obj;
        }
        if (decrementAndGet() == 0) {
            try {
                Object objA = this.b.a(objArr);
                Objects.requireNonNull(objA, "The zipper returned a null value");
                this.d = null;
                this.a.b(objA);
            } catch (Throwable th) {
                lc4.a(th);
                this.d = null;
                this.a.a(th);
            }
        }
    }

    public final void b(Throwable th, int i) {
        if (getAndSet(0) <= 0) {
            ud0.g(th);
            return;
        }
        f11[] f11VarArr = this.c;
        int length = f11VarArr.length;
        for (int i2 = 0; i2 < i; i2++) {
            f11 f11Var = f11VarArr[i2];
            f11Var.getClass();
            d04.a(f11Var);
        }
        while (true) {
            i++;
            if (i >= length) {
                this.d = null;
                this.a.a(th);
                return;
            } else {
                f11 f11Var2 = f11VarArr[i];
                f11Var2.getClass();
                d04.a(f11Var2);
            }
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        if (getAndSet(0) > 0) {
            for (f11 f11Var : this.c) {
                f11Var.getClass();
                d04.a(f11Var);
            }
            this.d = null;
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return get() <= 0;
    }
}
