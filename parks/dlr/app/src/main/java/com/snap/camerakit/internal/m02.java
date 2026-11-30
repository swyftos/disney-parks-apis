package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class m02 {
    public final oy4 a;
    public final rp3 b;
    public final jg1 c;
    public final v41 d;
    public final kf f;
    public final d24[] g;
    public n63 i;
    public boolean j;
    public rd3 k;
    public final Object h = new Object();
    public final x42 e = x42.c();

    public m02(oy4 oy4Var, rp3 rp3Var, jg1 jg1Var, v41 v41Var, kf kfVar, d24[] d24VarArr) {
        this.a = oy4Var;
        this.b = rp3Var;
        this.c = jg1Var;
        this.d = v41Var;
        this.f = kfVar;
        this.g = d24VarArr;
    }

    public final void a(jg1 jg1Var) {
        gt0.f("apply() or fail() already called", !this.j);
        this.c.c(jg1Var);
        x42 x42VarA = this.e.a();
        try {
            n63 n63VarC = this.a.c(this.b, this.c, this.d, this.g);
            this.e.b(x42VarA);
            b(n63VarC);
        } catch (Throwable th) {
            this.e.b(x42VarA);
            throw th;
        }
    }

    public final void b(n63 n63Var) {
        boolean z;
        gt0.f("already finalized", !this.j);
        this.j = true;
        synchronized (this.h) {
            try {
                if (this.i == null) {
                    this.i = n63Var;
                    z = true;
                } else {
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            this.f.a();
            return;
        }
        gt0.f("delayedStream is null", this.k != null);
        wk0 wk0VarA = this.k.a(n63Var);
        if (wk0VarA != null) {
            wk0VarA.a.m();
        }
        this.f.a();
    }
}
