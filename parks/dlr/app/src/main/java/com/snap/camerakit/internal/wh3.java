package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wh3 extends vo4 {
    public final Runnable a;
    public final long b;
    public final TimeUnit c;

    public wh3(Runnable runnable, long j, TimeUnit timeUnit) {
        vc0.j(timeUnit, "unit");
        this.a = runnable;
        this.b = j;
        this.c = timeUnit;
    }

    @Override // com.snap.camerakit.internal.vo4
    public final gc0 a(ms1 ms1Var, tm2 tm2Var) {
        gc0 gc0VarB = ms1Var.b(new j24(this.a, tm2Var), this.b, this.c);
        vc0.i(gc0VarB, "actualWorker.schedule(On…etable), delayTime, unit)");
        return gc0VarB;
    }
}
