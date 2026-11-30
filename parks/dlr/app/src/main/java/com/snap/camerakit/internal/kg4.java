package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class kg4 extends AtomicReference implements ik3, gc0 {
    public static final k83[] f = new k83[0];
    public static final k83[] g = new k83[0];
    public final gt3 a;
    public boolean b;
    public final AtomicReference c = new AtomicReference(f);
    public final AtomicBoolean d = new AtomicBoolean();
    public final AtomicReference e;

    public kg4(gt3 gt3Var, AtomicReference atomicReference) {
        this.a = gt3Var;
        this.e = atomicReference;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        if (this.b) {
            return;
        }
        this.a.a(obj);
        for (k83 k83Var : (k83[]) this.c.get()) {
            this.a.b(k83Var);
        }
    }

    public final void b(k83 k83Var) {
        k83[] k83VarArr;
        k83[] k83VarArr2;
        do {
            k83VarArr = (k83[]) this.c.get();
            int length = k83VarArr.length;
            if (length == 0) {
                return;
            }
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (k83VarArr[i].equals(k83Var)) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                k83VarArr2 = f;
            } else {
                k83[] k83VarArr3 = new k83[length - 1];
                System.arraycopy(k83VarArr, 0, k83VarArr3, 0, i);
                System.arraycopy(k83VarArr, i + 1, k83VarArr3, i, (length - i) - 1);
                k83VarArr2 = k83VarArr3;
            }
        } while (!a0.d1.a(this.c, k83VarArr, k83VarArr2));
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        this.c.set(g);
        a0.d1.a(this.e, this, (Object) null);
        d04.a((AtomicReference) this);
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.c.get() == g;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void c(gc0 gc0Var) {
        if (d04.c(this, gc0Var)) {
            for (k83 k83Var : (k83[]) this.c.get()) {
                this.a.b(k83Var);
            }
        }
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Throwable th) {
        if (!this.b) {
            this.b = true;
            this.a.a(th);
            for (k83 k83Var : (k83[]) this.c.getAndSet(g)) {
                this.a.b(k83Var);
            }
            return;
        }
        ud0.g(th);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a() {
        if (this.b) {
            return;
        }
        this.b = true;
        this.a.a();
        for (k83 k83Var : (k83[]) this.c.getAndSet(g)) {
            this.a.b(k83Var);
        }
    }
}
