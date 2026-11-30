package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class gk3 extends AtomicBoolean implements ku3, at0 {
    public final ku3 a;
    public final bu3 b;
    public final f93 c;
    public at0 d;

    public gk3(ku3 ku3Var, bu3 bu3Var, f93 f93Var) {
        this.a = ku3Var;
        this.b = bu3Var;
        this.c = f93Var;
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Object obj) {
        this.a.a(obj);
    }

    @Override // com.snap.camerakit.internal.at0
    public final void b() {
        this.d.b();
        if (compareAndSet(false, true)) {
            bu3 bu3Var = this.b;
            f93 f93Var = this.c;
            synchronized (bu3Var) {
                try {
                    f93 f93Var2 = bu3Var.f;
                    if (f93Var2 != null && f93Var2 == f93Var) {
                        long j = f93Var.c - 1;
                        f93Var.c = j;
                        if (j == 0 && f93Var.d) {
                            if (bu3Var.c == 0) {
                                bu3Var.J(f93Var);
                                return;
                            }
                            lu luVar = new lu();
                            f93Var.b = luVar;
                            d04.a((AtomicReference) luVar, bu3Var.e.b(f93Var, bu3Var.c, bu3Var.d));
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void d(at0 at0Var) {
        if (xc1.a(this.d, at0Var)) {
            this.d = at0Var;
            this.a.d(this);
        }
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Throwable th) {
        if (!compareAndSet(false, true)) {
            ud0.g(th);
        } else {
            this.b.I(this.c);
            this.a.a(th);
        }
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a() {
        if (compareAndSet(false, true)) {
            this.b.I(this.c);
            this.a.a();
        }
    }

    @Override // com.snap.camerakit.internal.at0
    public final void a(long j) {
        this.d.a(j);
    }
}
