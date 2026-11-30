package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class sp0 extends ms1 {
    public final ec2 a;
    public final ms1 b;
    public final hd3 c;
    public final nj1 d;

    /* JADX WARN: Multi-variable type inference failed */
    public sp0(hc hcVar, ms1 ms1Var, hd3 hd3Var) {
        this.a = (ec2) hcVar;
        this.b = ms1Var;
        this.c = hd3Var;
        this.d = new nj1(ms1Var, hd3Var);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.snap.camerakit.internal.ec2, com.snap.camerakit.internal.hc] */
    @Override // com.snap.camerakit.internal.ms1
    public final gc0 b(Runnable runnable, long j, TimeUnit timeUnit) {
        vc0.j(timeUnit, "unit");
        gc0 gc0VarB = (((Boolean) this.a.a()).booleanValue() ? this.b : this.c).b(runnable, j, timeUnit);
        vc0.i(gc0VarB, "worker.schedule(run, delay, unit)");
        return gc0VarB;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.snap.camerakit.internal.ec2, com.snap.camerakit.internal.hc] */
    @Override // com.snap.camerakit.internal.ms1
    public final gc0 c(Runnable runnable) {
        gc0 gc0VarC = (((Boolean) this.a.a()).booleanValue() ? this.b : this.c).c(runnable);
        vc0.i(gc0VarC, "worker.schedule(run)");
        return gc0VarC;
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.d.b;
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        this.d.c();
    }
}
