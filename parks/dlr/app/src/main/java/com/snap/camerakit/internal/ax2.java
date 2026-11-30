package com.snap.camerakit.internal;

import java.io.EOFException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class ax2 {
    public gk2 a;
    public final Object b = new Object();
    public final fz5 c;
    public final gk2 d;
    public int e;
    public boolean f;
    public boolean g;
    public final int h;
    public final hc1 i;
    public boolean j;
    public ir3 k;
    public hw1 l;
    public boolean m;
    public um2 n;
    public volatile boolean o;
    public boolean p;
    public boolean q;

    public ax2(int i, hc1 hc1Var, fz5 fz5Var, v41 v41Var) {
        this.c = (fz5) gt0.a(fz5Var, "transportTracer");
        gk2 gk2Var = new gk2(this, i, hc1Var, fz5Var);
        this.d = gk2Var;
        this.a = gk2Var;
        this.h = 32768;
        this.l = hw1.d;
        this.m = false;
        this.i = hc1Var;
        v41Var.getClass();
    }

    public abstract void a(int i);

    public final void b(jg1 jg1Var) throws EOFException {
        gt0.f("Received headers on closed stream", !this.p);
        for (d24 d24Var : this.i.a) {
            d24Var.getClass();
        }
        String str = (String) jg1Var.d(hi2.d);
        if (str != null) {
            im1 im1Var = (im1) this.l.a.get(str);
            ic2 ic2Var = im1Var != null ? im1Var.a : null;
            if (ic2Var == null) {
                ((kl1) this).l(lg2.n.e("Can't find decompressor for ".concat(str)).d());
                return;
            } else if (ic2Var != k22.a) {
                gk2 gk2Var = this.a;
                gk2Var.getClass();
                gt0.f("Already set full stream decompressor", true);
                gk2Var.e = ic2Var;
            }
        }
        this.k.b(jg1Var);
    }

    public final void c(lg2 lg2Var, ug3 ug3Var, jg1 jg1Var) {
        if (this.j) {
            return;
        }
        this.j = true;
        hc1 hc1Var = this.i;
        if (hc1Var.b.compareAndSet(false, true)) {
            for (d24 d24Var : hc1Var.a) {
                d24Var.getClass();
            }
        }
        if (this.c != null) {
            lg2Var.f();
        }
        this.k.a(lg2Var, ug3Var, jg1Var);
    }

    public final void d(lg2 lg2Var, ug3 ug3Var, boolean z, jg1 jg1Var) {
        gt0.a(lg2Var, "status");
        if (!this.p || z) {
            this.p = true;
            this.q = lg2Var.f();
            synchronized (this.b) {
                this.g = true;
            }
            if (this.m) {
                this.n = null;
                c(lg2Var, ug3Var, jg1Var);
                return;
            }
            this.n = new um2(this, lg2Var, ug3Var, jg1Var);
            if (z) {
                this.a.close();
                return;
            }
            gk2 gk2Var = this.a;
            if (gk2Var.n()) {
                return;
            }
            if (gk2Var.j.c == 0) {
                gk2Var.close();
            } else {
                gk2Var.m = true;
            }
        }
    }

    public abstract void e(boolean z);

    public final boolean f() {
        boolean z;
        synchronized (this.b) {
            try {
                z = this.f && this.e < this.h && !this.g;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public final void g() {
        boolean zF;
        synchronized (this.b) {
            zF = f();
        }
        if (zF) {
            this.k.a();
        }
    }
}
