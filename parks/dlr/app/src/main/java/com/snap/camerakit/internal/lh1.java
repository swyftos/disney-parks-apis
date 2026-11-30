package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class lh1 implements Runnable {
    public final /* synthetic */ zh5 a;
    public final /* synthetic */ sr1 b;

    public lh1(sr1 sr1Var, zh5 zh5Var) {
        this.b = sr1Var;
        this.a = zh5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p71 p71Var;
        boolean z;
        ur5 ur5Var;
        synchronized (this.b.b.i) {
            try {
                sr1 sr1Var = this.b;
                p71Var = null;
                if (sr1Var.a.c) {
                    z = true;
                } else {
                    mt0 mt0Var = sr1Var.b;
                    mt0Var.o = mt0Var.o.a(this.a);
                    mt0 mt0Var2 = this.b.b;
                    if (!mt0Var2.p(mt0Var2.o) || ((ur5Var = this.b.b.m) != null && ur5Var.d.get() <= ur5Var.b)) {
                        mt0 mt0Var3 = this.b.b;
                        dw2 dw2Var = mt0Var3.o;
                        if (!dw2Var.h) {
                            dw2Var = new dw2(dw2Var.b, dw2Var.c, dw2Var.d, dw2Var.f, dw2Var.g, dw2Var.a, true, dw2Var.e);
                        }
                        mt0Var3.o = dw2Var;
                        this.b.b.w = null;
                    } else {
                        mt0 mt0Var4 = this.b.b;
                        p71Var = new p71(mt0Var4.i);
                        mt0Var4.w = p71Var;
                    }
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            zh5 zh5Var = this.a;
            zh5Var.a.g(new z75(this.b.b, zh5Var));
            this.a.a.d(lg2.f.e("Unneeded hedging"));
        } else {
            if (p71Var != null) {
                mt0 mt0Var5 = this.b.b;
                p71Var.a(mt0Var5.d.schedule(new sr1(mt0Var5, p71Var), mt0Var5.g.b, TimeUnit.NANOSECONDS));
            }
            this.b.b.q(this.a);
        }
    }
}
