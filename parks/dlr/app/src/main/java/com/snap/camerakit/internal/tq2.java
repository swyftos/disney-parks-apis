package com.snap.camerakit.internal;

import android.os.Handler;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class tq2 {
    public final Handler a;
    public final r03 b;

    public tq2(Handler handler, r03 r03Var) {
        if (r03Var != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.a = handler;
        this.b = r03Var;
    }

    public final void a(int i, long j, long j2) {
        r03 r03Var = this.b;
        int i2 = up3.a;
        r03Var.C(i, j, j2);
    }

    public final void b(long j) {
        r03 r03Var = this.b;
        int i = up3.a;
        r03Var.a(j);
    }

    public final void c(final xm xmVar) {
        synchronized (xmVar) {
        }
        Handler handler = this.a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.snap.camerakit.internal.fq2
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.q(xmVar);
                }
            });
        }
    }

    public final void d(final th4 th4Var, final cc1 cc1Var) {
        Handler handler = this.a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.snap.camerakit.internal.gq2
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.l(th4Var, cc1Var);
                }
            });
        }
    }

    public final void e(final Exception exc) {
        Handler handler = this.a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.snap.camerakit.internal.eq2
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.r(exc);
                }
            });
        }
    }

    public final void f(final String str) {
        Handler handler = this.a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.snap.camerakit.internal.hq2
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.n(str);
                }
            });
        }
    }

    public final void g(final String str, final long j, final long j2) {
        Handler handler = this.a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.snap.camerakit.internal.mq2
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.o(str, j, j2);
                }
            });
        }
    }

    public final void h(boolean z) {
        r03 r03Var = this.b;
        int i = up3.a;
        r03Var.l(z);
    }

    public final void i(final int i, final long j, final long j2) {
        Handler handler = this.a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.snap.camerakit.internal.iq2
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.a(i, j, j2);
                }
            });
        }
    }

    public final void j(final long j) {
        Handler handler = this.a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.snap.camerakit.internal.lq2
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.b(j);
                }
            });
        }
    }

    public final void k(final xm xmVar) {
        Handler handler = this.a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.snap.camerakit.internal.jq2
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.s(xmVar);
                }
            });
        }
    }

    public final void l(th4 th4Var, cc1 cc1Var) {
        r03 r03Var = this.b;
        int i = up3.a;
        r03Var.getClass();
        this.b.A(th4Var, cc1Var);
    }

    public final void m(final Exception exc) {
        Handler handler = this.a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.snap.camerakit.internal.kq2
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.t(exc);
                }
            });
        }
    }

    public final void n(String str) {
        r03 r03Var = this.b;
        int i = up3.a;
        r03Var.b(str);
    }

    public final void o(String str, long j, long j2) {
        r03 r03Var = this.b;
        int i = up3.a;
        r03Var.G(str, j, j2);
    }

    public final void p(final boolean z) {
        Handler handler = this.a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.snap.camerakit.internal.dq2
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.h(z);
                }
            });
        }
    }

    public final void q(xm xmVar) {
        synchronized (xmVar) {
        }
        r03 r03Var = this.b;
        int i = up3.a;
        r03Var.D(xmVar);
    }

    public final void r(Exception exc) {
        r03 r03Var = this.b;
        int i = up3.a;
        r03Var.z(exc);
    }

    public final void s(xm xmVar) {
        r03 r03Var = this.b;
        int i = up3.a;
        r03Var.t(xmVar);
    }

    public final void t(Exception exc) {
        r03 r03Var = this.b;
        int i = up3.a;
        r03Var.w(exc);
    }
}
