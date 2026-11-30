package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class j00 extends fh0 {
    public final v91 a;
    public volatile lg2 c;
    public lg2 d;
    public lg2 e;
    public final /* synthetic */ na0 g;
    public final AtomicInteger b = new AtomicInteger(-2147483647);
    public final kf f = new kf(this);

    public j00(na0 na0Var, v91 v91Var, String str) {
        this.g = na0Var;
        this.a = (v91) gt0.a(v91Var, "delegate");
    }

    @Override // com.snap.camerakit.internal.fh0, com.snap.camerakit.internal.b45
    public final void b(lg2 lg2Var) {
        gt0.a(lg2Var, "status");
        synchronized (this) {
            try {
                if (this.b.get() < 0) {
                    this.c = lg2Var;
                    this.b.addAndGet(IntCompanionObject.MAX_VALUE);
                } else if (this.e != null) {
                    return;
                }
                if (this.b.get() != 0) {
                    this.e = lg2Var;
                } else {
                    e().b(lg2Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.snap.camerakit.internal.oy4
    public final n63 c(rp3 rp3Var, jg1 jg1Var, v41 v41Var, d24[] d24VarArr) {
        n63 n63Var;
        i5 i5Var = v41Var.c;
        if (i5Var == null) {
            this.g.getClass();
            i5Var = null;
        } else {
            this.g.getClass();
        }
        if (i5Var == null) {
            return this.b.get() >= 0 ? new d91(this.c, ug3.PROCESSED, d24VarArr) : this.a.c(rp3Var, jg1Var, v41Var, d24VarArr);
        }
        m02 m02Var = new m02(this.a, rp3Var, jg1Var, v41Var, this.f, d24VarArr);
        if (this.b.incrementAndGet() > 0) {
            this.f.a();
            return new d91(this.c, ug3.PROCESSED, d24VarArr);
        }
        try {
            i5Var.a(new up(), this.g.b, m02Var);
        } catch (Throwable th) {
            lg2 lg2VarB = lg2.k.e("Credentials should use fail() instead of throwing exceptions").b(th);
            if (lg2VarB.f()) {
                throw new IllegalArgumentException("Cannot fail with OK status");
            }
            gt0.f("apply() or fail() already called", !m02Var.j);
            m02Var.b(new d91(hi2.b(lg2VarB), ug3.PROCESSED, m02Var.g));
        }
        synchronized (m02Var.h) {
            try {
                n63 n63Var2 = m02Var.i;
                n63Var = n63Var2;
                if (n63Var2 == null) {
                    rd3 rd3Var = new rd3();
                    m02Var.k = rd3Var;
                    m02Var.i = rd3Var;
                    n63Var = rd3Var;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return n63Var;
    }

    @Override // com.snap.camerakit.internal.fh0, com.snap.camerakit.internal.b45
    public final void d(lg2 lg2Var) {
        gt0.a(lg2Var, "status");
        synchronized (this) {
            try {
                if (this.b.get() < 0) {
                    this.c = lg2Var;
                    this.b.addAndGet(IntCompanionObject.MAX_VALUE);
                    if (this.b.get() != 0) {
                        this.d = lg2Var;
                    } else {
                        e().d(lg2Var);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.snap.camerakit.internal.fh0
    public final v91 e() {
        return this.a;
    }
}
