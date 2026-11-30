package com.snap.camerakit.internal;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class za6 implements Runnable {
    public final /* synthetic */ lg2 a;
    public final /* synthetic */ vh b;

    public za6(vh vhVar, lg2 lg2Var) {
        this.b = vhVar;
        this.a = lg2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.b.c.x.a == bt3.SHUTDOWN) {
            return;
        }
        hh5 hh5Var = this.b.c.w;
        vh vhVar = this.b;
        hh5 hh5Var2 = vhVar.a;
        if (hh5Var == hh5Var2) {
            vhVar.c.w = null;
            x20 x20Var = this.b.c;
            fr5 fr5Var = x20Var.m;
            fr5Var.b = 0;
            fr5Var.c = 0;
            bt3 bt3Var = bt3.IDLE;
            x20Var.l.c();
            x20Var.g(e44.a(bt3Var));
            return;
        }
        x20 x20Var2 = vhVar.c;
        if (x20Var2.v == hh5Var2) {
            gt0.h(this.b.c.x.a, "Expected state is CONNECTING, actual state is %s", x20Var2.x.a == bt3.CONNECTING);
            fr5 fr5Var2 = this.b.c.m;
            q12 q12Var = (q12) fr5Var2.a.get(fr5Var2.b);
            int i = fr5Var2.c + 1;
            fr5Var2.c = i;
            if (i >= q12Var.a.size()) {
                fr5Var2.b++;
                fr5Var2.c = 0;
            }
            fr5 fr5Var3 = this.b.c.m;
            if (fr5Var3.b < fr5Var3.a.size()) {
                x20.e(this.b.c);
                return;
            }
            x20 x20Var3 = this.b.c;
            x20Var3.v = null;
            fr5 fr5Var4 = x20Var3.m;
            fr5Var4.b = 0;
            fr5Var4.c = 0;
            lg2 lg2Var = this.a;
            x20Var3.l.c();
            if (lg2Var.f()) {
                throw new IllegalArgumentException("The error status must not be OK");
            }
            x20Var3.g(new e44(bt3.TRANSIENT_FAILURE, lg2Var));
            if (x20Var3.o == null) {
                x20Var3.d.getClass();
                x20Var3.o = new xm2();
            }
            xm2 xm2Var = x20Var3.o;
            long j = xm2Var.e;
            double d = j;
            xm2Var.e = Math.min((long) (xm2Var.c * d), xm2Var.b);
            double d2 = xm2Var.d;
            double d3 = (-d2) * d;
            double d4 = d2 * d;
            if (d4 < d3) {
                throw new IllegalArgumentException();
            }
            double dNextDouble = xm2Var.a.nextDouble();
            si4 si4Var = x20Var3.p;
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            long jConvert = (j + ((long) ((dNextDouble * (d4 - d3)) + d3))) - timeUnit.convert(si4Var.a(), timeUnit);
            x20Var3.j.b(uf3.INFO, "TRANSIENT_FAILURE ({0}). Will reconnect after {1} ns", x20.h(lg2Var), Long.valueOf(jConvert));
            gt0.f("previous reconnectTask is not done", x20Var3.q == null);
            hj4 hj4Var = x20Var3.l;
            mv2 mv2Var = new mv2(x20Var3);
            ScheduledExecutorService scheduledExecutorService = x20Var3.g;
            hj4Var.getClass();
            gw3 gw3Var = new gw3(mv2Var);
            x20Var3.q = new d74(gw3Var, scheduledExecutorService.schedule(new hm3(hj4Var, gw3Var, mv2Var), jConvert, timeUnit));
        }
    }
}
