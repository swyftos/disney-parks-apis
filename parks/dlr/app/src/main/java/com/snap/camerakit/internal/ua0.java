package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ua0 extends y22 implements gc0 {
    public final y22 c;
    public final g91 d;
    public final kr5 e;
    public final y22 f;

    public ua0(int i, y22 y22Var, y22 y22Var2) {
        vc0.j(y22Var, "actualScheduler");
        this.c = y22Var;
        int i2 = ae2.a;
        g91 g91Var = new g91(new qf1(i2));
        this.d = g91Var;
        ae2 ae2VarO = ae2.p(g91Var).o(oi4.a, i2, i2);
        s81.a(i, "maxConcurrency");
        dd2 dd2Var = new dd2(ae2VarO, i);
        kr5 kr5Var = new kr5();
        dd2Var.m(kr5Var);
        this.e = kr5Var;
        this.f = y22Var2;
    }

    public static final void m(nj1 nj1Var, ua0 ua0Var, Runnable runnable) {
        vc0.j(nj1Var, "$allDisposables");
        vc0.j(ua0Var, "this$0");
        vc0.j(runnable, "$run");
        nj1Var.a(ua0Var.b(runnable, 0L, TimeUnit.NANOSECONDS));
    }

    public static final void n(nj1 nj1Var, ua0 ua0Var, Runnable runnable) {
        vc0.j(nj1Var, "$allDisposables");
        vc0.j(ua0Var, "this$0");
        vc0.j(runnable, "$run");
        nj1Var.a(ua0Var.b(runnable, 0L, TimeUnit.NANOSECONDS));
    }

    @Override // com.snap.camerakit.internal.y22
    public final gc0 a(final Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        vc0.j(runnable, "run");
        vc0.j(timeUnit, "unit");
        if (j <= 0 && j2 <= 0) {
            gc0 gc0VarA = super.a(runnable, j, j2, timeUnit);
            vc0.i(gc0VarA, "{\n            super.sche…, period, unit)\n        }");
            return gc0VarA;
        }
        final nj1 nj1Var = new nj1();
        y22 y22Var = this.f;
        Runnable runnable2 = new Runnable() { // from class: com.snap.camerakit.internal.sa0
            @Override // java.lang.Runnable
            public final void run() {
                ua0.n(nj1Var, this, runnable);
            }
        };
        vc0.j(y22Var, "<this>");
        vc0.j(runnable2, "runnable");
        vc0.j(timeUnit, "unit");
        z40 z40Var = new z40();
        nj1Var.a(z40Var);
        d04.a(z40Var.a, y22Var.a(e81.d(runnable2, nj1Var, z40Var), j, j2, timeUnit));
        nj1Var.a(e81.a(nj1Var, z40Var));
        return nj1Var;
    }

    @Override // com.snap.camerakit.internal.y22
    public final gc0 b(final Runnable runnable, long j, TimeUnit timeUnit) {
        vc0.j(runnable, "run");
        vc0.j(timeUnit, "unit");
        if (j <= 0) {
            return super.b(runnable, j, timeUnit);
        }
        final nj1 nj1Var = new nj1();
        y22 y22Var = this.f;
        Runnable runnable2 = new Runnable() { // from class: com.snap.camerakit.internal.ta0
            @Override // java.lang.Runnable
            public final void run() {
                ua0.m(nj1Var, this, runnable);
            }
        };
        vc0.j(y22Var, "<this>");
        vc0.j(runnable2, "runnable");
        z40 z40Var = new z40();
        nj1Var.a(z40Var);
        d04.a(z40Var.a, y22Var.b(e81.d(runnable2, nj1Var, z40Var), j, timeUnit));
        nj1Var.a(e81.a(nj1Var, z40Var));
        return nj1Var;
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        kr5 kr5Var = this.e;
        kr5Var.getClass();
        d04.a((AtomicReference) kr5Var);
    }

    @Override // com.snap.camerakit.internal.y22
    public final ms1 k() {
        ms1 ms1VarK = this.c.k();
        vc0.i(ms1VarK, "actualScheduler.createWorker()");
        g91 g91Var = new g91(new qf1(ae2.a));
        t63 t63Var = new t63(ms1VarK);
        v05 v05VarA = g91Var.A(t63Var);
        vc4 vc4Var = new vc4(g91Var, ms1VarK, t63Var);
        this.d.a(v05VarA);
        return vc4Var;
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.e.o();
    }
}
