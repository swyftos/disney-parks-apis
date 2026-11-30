package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class z91 extends AtomicBoolean implements ik3, gc0 {
    public final ik3 a;
    public final fk1 b;
    public final b01 c;
    public gc0 d;

    public z91(ik3 ik3Var, fk1 fk1Var, b01 b01Var) {
        this.a = ik3Var;
        this.b = fk1Var;
        this.c = b01Var;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        this.a.a(obj);
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        this.d.c();
        if (compareAndSet(false, true)) {
            fk1 fk1Var = this.b;
            b01 b01Var = this.c;
            synchronized (fk1Var) {
                try {
                    b01 b01Var2 = fk1Var.e;
                    if (b01Var2 != null && b01Var2 == b01Var) {
                        long j = b01Var.c - 1;
                        b01Var.c = j;
                        if (j == 0 && b01Var.d) {
                            if (fk1Var.b == 0) {
                                fk1Var.z0(b01Var);
                                return;
                            }
                            lu luVar = new lu();
                            b01Var.b = luVar;
                            d04.a((AtomicReference) luVar, fk1Var.d.b(b01Var, fk1Var.b, fk1Var.c));
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.d.o();
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Throwable th) {
        if (!compareAndSet(false, true)) {
            ud0.g(th);
        } else {
            this.b.y0(this.c);
            this.a.a(th);
        }
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a() {
        if (compareAndSet(false, true)) {
            this.b.y0(this.c);
            this.a.a();
        }
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void c(gc0 gc0Var) {
        if (d04.a(this.d, gc0Var)) {
            this.d = gc0Var;
            this.a.c(this);
        }
    }
}
