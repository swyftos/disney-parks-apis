package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fk1 extends bd4 {
    public final xz0 a;
    public final long b;
    public final TimeUnit c;
    public final y22 d;
    public b01 e;

    public fk1(xz0 xz0Var, long j, TimeUnit timeUnit, y22 y22Var) {
        this.a = xz0Var;
        this.b = j;
        this.c = timeUnit;
        this.d = y22Var;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0030  */
    @Override // com.snap.camerakit.internal.bd4
    public final void d0(ik3 ik3Var) {
        b01 b01Var;
        boolean z;
        lu luVar;
        synchronized (this) {
            try {
                b01Var = this.e;
                if (b01Var == null) {
                    b01Var = new b01(this);
                    this.e = b01Var;
                }
                long j = b01Var.c;
                if (j == 0 && (luVar = b01Var.b) != null) {
                    d04.a((AtomicReference) luVar);
                }
                long j2 = j + 1;
                b01Var.c = j2;
                if (b01Var.d) {
                    z = false;
                } else {
                    z = true;
                    if (j2 == 1) {
                        b01Var.d = true;
                    } else {
                        z = false;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.a.d(new z91(ik3Var, this, b01Var));
        if (z) {
            this.a.y0(b01Var);
        }
    }

    public final void y0(b01 b01Var) {
        synchronized (this) {
            try {
                if (this.e == b01Var) {
                    lu luVar = b01Var.b;
                    if (luVar != null) {
                        d04.a((AtomicReference) luVar);
                        b01Var.b = null;
                    }
                    long j = b01Var.c - 1;
                    b01Var.c = j;
                    if (j == 0) {
                        this.e = null;
                        this.a.C0();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void z0(b01 b01Var) {
        synchronized (this) {
            try {
                if (b01Var.c == 0 && b01Var == this.e) {
                    this.e = null;
                    gc0 gc0Var = (gc0) b01Var.get();
                    d04.a((AtomicReference) b01Var);
                    if (gc0Var == null) {
                        b01Var.e = true;
                    } else {
                        this.a.C0();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
