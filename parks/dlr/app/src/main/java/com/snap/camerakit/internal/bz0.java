package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class bz0 extends dz0 implements ik3 {
    public static final oe0[] j = new oe0[0];
    public static final oe0[] k = new oe0[0];
    public final AtomicBoolean b;
    public final AtomicReference c;
    public volatile long d;
    public final ap0 e;
    public ap0 f;
    public int g;
    public Throwable h;
    public volatile boolean i;

    public bz0(bd4 bd4Var) {
        super(bd4Var);
        this.b = new AtomicBoolean();
        ap0 ap0Var = new ap0(16);
        this.e = ap0Var;
        this.f = ap0Var;
        this.c = new AtomicReference(j);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        int i = this.g;
        if (i == 16) {
            ap0 ap0Var = new ap0(i);
            ap0Var.a[0] = obj;
            this.g = 1;
            this.f.b = ap0Var;
            this.f = ap0Var;
        } else {
            this.f.a[i] = obj;
            this.g = i + 1;
        }
        this.d++;
        for (oe0 oe0Var : (oe0[]) this.c.get()) {
            y0(oe0Var);
        }
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void c(gc0 gc0Var) {
    }

    @Override // com.snap.camerakit.internal.bd4
    public final void d0(ik3 ik3Var) {
        oe0[] oe0VarArr;
        oe0[] oe0VarArr2;
        oe0 oe0Var = new oe0(ik3Var, this);
        ik3Var.c(oe0Var);
        do {
            oe0VarArr = (oe0[]) this.c.get();
            if (oe0VarArr == k) {
                break;
            }
            int length = oe0VarArr.length;
            oe0VarArr2 = new oe0[length + 1];
            System.arraycopy(oe0VarArr, 0, oe0VarArr2, 0, length);
            oe0VarArr2[length] = oe0Var;
        } while (!a0.d1.a(this.c, oe0VarArr, oe0VarArr2));
        if (this.b.get() || !this.b.compareAndSet(false, true)) {
            y0(oe0Var);
        } else {
            this.a.d(this);
        }
    }

    public final void y0(oe0 oe0Var) {
        if (oe0Var.getAndIncrement() != 0) {
            return;
        }
        long j2 = oe0Var.e;
        int i = oe0Var.d;
        ap0 ap0Var = oe0Var.c;
        ik3 ik3Var = oe0Var.a;
        int iAddAndGet = 1;
        while (!oe0Var.f) {
            boolean z = this.i;
            boolean z2 = this.d == j2;
            if (z && z2) {
                oe0Var.c = null;
                Throwable th = this.h;
                if (th != null) {
                    ik3Var.a(th);
                    return;
                } else {
                    ik3Var.a();
                    return;
                }
            }
            if (z2) {
                oe0Var.e = j2;
                oe0Var.d = i;
                oe0Var.c = ap0Var;
                iAddAndGet = oe0Var.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            } else {
                if (i == 16) {
                    ap0Var = ap0Var.b;
                    i = 0;
                }
                ik3Var.a(ap0Var.a[i]);
                i++;
                j2++;
            }
        }
        oe0Var.c = null;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Throwable th) {
        this.h = th;
        this.i = true;
        for (oe0 oe0Var : (oe0[]) this.c.getAndSet(k)) {
            y0(oe0Var);
        }
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a() {
        this.i = true;
        for (oe0 oe0Var : (oe0[]) this.c.getAndSet(k)) {
            y0(oe0Var);
        }
    }
}
