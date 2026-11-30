package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class va3 {
    public static final Logger e = Logger.getLogger(va3.class.getName());
    public final i90 a;
    public final hj4 b;
    public xm2 c;
    public d74 d;

    public va3(rc2 rc2Var, i90 i90Var, hj4 hj4Var) {
        this.a = i90Var;
        this.b = hj4Var;
    }

    public final void a() {
        d74 d74Var = this.d;
        if (d74Var != null) {
            gw3 gw3Var = d74Var.a;
            if (!gw3Var.c && !gw3Var.b) {
                d74Var.a();
            }
        }
        this.c = null;
    }

    public final void b(n30 n30Var) {
        this.b.c();
        if (this.c == null) {
            this.c = new xm2();
        }
        d74 d74Var = this.d;
        if (d74Var != null) {
            gw3 gw3Var = d74Var.a;
            if (!gw3Var.c && !gw3Var.b) {
                return;
            }
        }
        xm2 xm2Var = this.c;
        long j = xm2Var.e;
        double d = j;
        xm2Var.e = Math.min((long) (xm2Var.c * d), xm2Var.b);
        double d2 = xm2Var.d;
        double d3 = (-d2) * d;
        double d4 = d2 * d;
        if (d4 < d3) {
            throw new IllegalArgumentException();
        }
        long jNextDouble = j + ((long) ((xm2Var.a.nextDouble() * (d4 - d3)) + d3));
        hj4 hj4Var = this.b;
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        i90 i90Var = this.a;
        hj4Var.getClass();
        gw3 gw3Var2 = new gw3(n30Var);
        this.d = new d74(gw3Var2, i90Var.schedule(new hm3(hj4Var, gw3Var2, n30Var), jNextDouble, timeUnit));
        e.log(Level.FINE, "Scheduling DNS resolution backoff for {0}ns", Long.valueOf(jNextDouble));
    }

    public final void c() {
        this.b.c();
        hj4 hj4Var = this.b;
        hj4Var.b(new Runnable() { // from class: com.snap.camerakit.internal.oa3
            @Override // java.lang.Runnable
            public final void run() {
                this.a.a();
            }
        });
        hj4Var.a();
    }
}
