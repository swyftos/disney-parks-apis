package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class y81 extends AtomicReference implements ik3 {
    public final dj1 a;
    public final int b;

    public y81(dj1 dj1Var, int i) {
        this.a = dj1Var;
        this.b = i;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        boolean z;
        dj1 dj1Var = this.a;
        int i = this.b;
        synchronized (dj1Var) {
            try {
                Object[] objArr = dj1Var.d;
                if (objArr == null) {
                    return;
                }
                Object obj2 = objArr[i];
                int i2 = dj1Var.i;
                if (obj2 == null) {
                    i2++;
                    dj1Var.i = i2;
                }
                objArr[i] = obj;
                if (i2 == objArr.length) {
                    dj1Var.e.offer(objArr.clone());
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    dj1Var.k();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void c(gc0 gc0Var) {
        d04.c(this, gc0Var);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Throwable th) {
        dj1 dj1Var = this.a;
        if (dj1Var.h.e(th)) {
            dj1Var.a();
            dj1Var.k();
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x001f A[Catch: all -> 0x000b, TryCatch #0 {all -> 0x000b, blocks: (B:4:0x0005, B:6:0x0009, B:10:0x000d, B:15:0x0017, B:18:0x0021, B:17:0x001f), top: B:25:0x0005 }] */
    @Override // com.snap.camerakit.internal.ik3
    public final void a() {
        dj1 dj1Var = this.a;
        int i = this.b;
        synchronized (dj1Var) {
            try {
                Object[] objArr = dj1Var.d;
                if (objArr == null) {
                    return;
                }
                boolean z = objArr[i] == null;
                if (!z) {
                    int i2 = dj1Var.j + 1;
                    dj1Var.j = i2;
                    if (i2 == objArr.length) {
                        dj1Var.g = true;
                    }
                } else {
                    dj1Var.g = true;
                }
                if (z) {
                    dj1Var.a();
                }
                dj1Var.k();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
