package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class bc2 implements ir3 {
    public final p30 a;
    public lg2 b;
    public final /* synthetic */ em2 c;

    public bc2(em2 em2Var, p30 p30Var) {
        this.c = em2Var;
        this.a = p30Var;
    }

    @Override // com.snap.camerakit.internal.ir3
    public final void a(lg2 lg2Var, ug3 ug3Var, jg1 jg1Var) {
        l25.a.getClass();
        try {
            yn ynVar = this.c.b;
            d(lg2Var, jg1Var);
        } catch (Throwable th) {
            try {
                l25.a.getClass();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // com.snap.camerakit.internal.ir3
    public final void b(jg1 jg1Var) {
        l25.a.getClass();
        try {
            em2 em2Var = this.c;
            yn ynVar = em2Var.b;
            em2Var.c.execute(new x71(this, jg1Var));
        } catch (Throwable th) {
            try {
                l25.a.getClass();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // com.snap.camerakit.internal.ir3
    public final void c(fq1 fq1Var) {
        l25.a.getClass();
        try {
            em2 em2Var = this.c;
            yn ynVar = em2Var.b;
            em2Var.c.execute(new zh1(this, fq1Var));
        } catch (Throwable th) {
            try {
                l25.a.getClass();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final void d(lg2 lg2Var, jg1 jg1Var) {
        em2 em2Var = this.c;
        c66 c66Var = em2Var.i.a;
        em2Var.f.getClass();
        if (c66Var == null) {
            c66Var = null;
        }
        if (lg2Var.a == om1.CANCELLED && c66Var != null) {
            if (c66Var.c) {
                lg2Var = this.c.g.a();
                jg1Var = new jg1();
            } else {
                long j = c66Var.b;
                c66Var.a.getClass();
                if (j - System.nanoTime() <= 0) {
                    c66Var.c = true;
                    lg2Var = this.c.g.a();
                    jg1Var = new jg1();
                }
            }
        }
        l25.a.getClass();
        this.c.c.execute(new as1(this, lg2Var, jg1Var));
    }

    @Override // com.snap.camerakit.internal.ir3
    public final void a() {
        xe3 xe3Var = this.c.a.a;
        xe3Var.getClass();
        if (xe3Var == xe3.UNARY || xe3Var == xe3.SERVER_STREAMING) {
            return;
        }
        l25.a.getClass();
        try {
            em2 em2Var = this.c;
            yn ynVar = em2Var.b;
            em2Var.c.execute(new b22(this));
        } catch (Throwable th) {
            try {
                l25.a.getClass();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
