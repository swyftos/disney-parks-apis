package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class bu3 extends ae2 {
    public final zp0 b;
    public final long c;
    public final TimeUnit d;
    public final y22 e;
    public f93 f;

    public bu3(zp0 zp0Var, long j, TimeUnit timeUnit, y22 y22Var) {
        this.b = zp0Var;
        this.c = j;
        this.d = timeUnit;
        this.e = y22Var;
    }

    @Override // com.snap.camerakit.internal.ae2
    public final void B(ku3 ku3Var) {
        f93 f93Var;
        boolean z;
        u1 u1Var;
        lu luVar;
        synchronized (this) {
            try {
                f93Var = this.f;
                if (f93Var == null) {
                    f93Var = new f93(this);
                    this.f = f93Var;
                }
                long j = f93Var.c;
                if (j == 0 && (luVar = f93Var.b) != null) {
                    d04.a((AtomicReference) luVar);
                }
                long j2 = j + 1;
                f93Var.c = j2;
                if (f93Var.d || j2 != 1) {
                    z = false;
                } else {
                    f93Var.d = true;
                    z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.b.u(new gk3(ku3Var, this, f93Var));
        if (z) {
            mw mwVar = (mw) this.b;
            while (true) {
                u1Var = (u1) mwVar.c.get();
                if (u1Var != null && !u1Var.o()) {
                    break;
                }
                try {
                    u1 u1Var2 = new u1((cl5) mwVar.d.get(), mwVar.c);
                    if (a0.d1.a(mwVar.c, u1Var, u1Var2)) {
                        u1Var = u1Var2;
                        break;
                    }
                } catch (Throwable th2) {
                    lc4.a(th2);
                    throw z14.b(th2);
                }
            }
            boolean z2 = !u1Var.d.get() && u1Var.d.compareAndSet(false, true);
            try {
                f93Var.accept(u1Var);
                if (z2) {
                    mwVar.b.u(u1Var);
                }
            } catch (Throwable th3) {
                lc4.a(th3);
                if (z2) {
                    u1Var.d.compareAndSet(true, false);
                }
                lc4.a(th3);
                throw z14.b(th3);
            }
        }
    }

    public final void I(f93 f93Var) {
        synchronized (this) {
            try {
                if (this.f == f93Var) {
                    lu luVar = f93Var.b;
                    if (luVar != null) {
                        d04.a((AtomicReference) luVar);
                        f93Var.b = null;
                    }
                    long j = f93Var.c - 1;
                    f93Var.c = j;
                    if (j == 0) {
                        this.f = null;
                        mw mwVar = (mw) this.b;
                        u1 u1Var = (u1) mwVar.c.get();
                        if (u1Var != null && u1Var.o()) {
                            a0.d1.a(mwVar.c, u1Var, (Object) null);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void J(f93 f93Var) {
        synchronized (this) {
            try {
                if (f93Var.c == 0 && f93Var == this.f) {
                    this.f = null;
                    gc0 gc0Var = (gc0) f93Var.get();
                    d04.a((AtomicReference) f93Var);
                    if (gc0Var == null) {
                        f93Var.e = true;
                    } else {
                        mw mwVar = (mw) this.b;
                        u1 u1Var = (u1) mwVar.c.get();
                        if (u1Var != null && u1Var.o()) {
                            a0.d1.a(mwVar.c, u1Var, (Object) null);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
