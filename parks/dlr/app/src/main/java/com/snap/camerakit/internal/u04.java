package com.snap.camerakit.internal;

import android.os.Handler;
import android.os.SystemClock;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class u04 {
    public final Handler a;
    public final ya4 b;

    public u04(Handler handler, ya4 ya4Var) {
        if (ya4Var != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.a = handler;
        this.b = ya4Var;
    }

    public final void a(final int i, final long j) {
        Handler handler = this.a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.snap.camerakit.internal.o04
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.k(i, j);
                }
            });
        }
    }

    public final void b(long j, int i) {
        ya4 ya4Var = this.b;
        int i2 = up3.a;
        ya4Var.d(i, j);
    }

    public final void c(final xm xmVar) {
        synchronized (xmVar) {
        }
        Handler handler = this.a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.snap.camerakit.internal.k04
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.s(xmVar);
                }
            });
        }
    }

    public final void d(final th4 th4Var, final cc1 cc1Var) {
        Handler handler = this.a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.snap.camerakit.internal.n04
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.m(th4Var, cc1Var);
                }
            });
        }
    }

    public final void e(in4 in4Var) {
        ya4 ya4Var = this.b;
        int i = up3.a;
        ya4Var.i(in4Var);
    }

    public final void f(Exception exc) {
        ya4 ya4Var = this.b;
        int i = up3.a;
        ya4Var.x(exc);
    }

    public final void g(final Object obj) {
        if (this.a != null) {
            final long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.a.post(new Runnable() { // from class: com.snap.camerakit.internal.l04
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.h(obj, jElapsedRealtime);
                }
            });
        }
    }

    public final void h(Object obj, long j) {
        ya4 ya4Var = this.b;
        int i = up3.a;
        ya4Var.L(obj, j);
    }

    public final void i(final String str) {
        Handler handler = this.a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.snap.camerakit.internal.q04
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.p(str);
                }
            });
        }
    }

    public final void j(final String str, final long j, final long j2) {
        Handler handler = this.a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.snap.camerakit.internal.p04
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.q(str, j, j2);
                }
            });
        }
    }

    public final void k(int i, long j) {
        ya4 ya4Var = this.b;
        int i2 = up3.a;
        ya4Var.J(i, j);
    }

    public final void l(final xm xmVar) {
        Handler handler = this.a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.snap.camerakit.internal.s04
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.t(xmVar);
                }
            });
        }
    }

    public final void m(th4 th4Var, cc1 cc1Var) {
        ya4 ya4Var = this.b;
        int i = up3.a;
        ya4Var.getClass();
        this.b.B(th4Var, cc1Var);
    }

    public final void n(final in4 in4Var) {
        Handler handler = this.a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.snap.camerakit.internal.t04
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.e(in4Var);
                }
            });
        }
    }

    public final void o(final Exception exc) {
        Handler handler = this.a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.snap.camerakit.internal.r04
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.f(exc);
                }
            });
        }
    }

    public final void p(String str) {
        ya4 ya4Var = this.b;
        int i = up3.a;
        ya4Var.a(str);
    }

    public final void q(String str, long j, long j2) {
        ya4 ya4Var = this.b;
        int i = up3.a;
        ya4Var.H(str, j, j2);
    }

    public final void r(final int i, final long j) {
        Handler handler = this.a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.snap.camerakit.internal.m04
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.b(j, i);
                }
            });
        }
    }

    public final void s(xm xmVar) {
        synchronized (xmVar) {
        }
        ya4 ya4Var = this.b;
        int i = up3.a;
        ya4Var.u(xmVar);
    }

    public final void t(xm xmVar) {
        ya4 ya4Var = this.b;
        int i = up3.a;
        ya4Var.v(xmVar);
    }
}
