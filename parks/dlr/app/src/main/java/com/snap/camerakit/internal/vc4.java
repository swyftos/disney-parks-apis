package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class vc4 extends ms1 {
    public final g91 a;
    public final ms1 b;
    public final t63 c;
    public final AtomicBoolean d = new AtomicBoolean();

    public vc4(g91 g91Var, ms1 ms1Var, t63 t63Var) {
        this.a = g91Var;
        this.b = ms1Var;
        this.c = t63Var;
    }

    @Override // com.snap.camerakit.internal.ms1
    public final gc0 b(Runnable runnable, long j, TimeUnit timeUnit) {
        vc0.j(timeUnit, "unit");
        wh3 wh3Var = new wh3(runnable, j, timeUnit);
        this.a.a(wh3Var);
        return wh3Var;
    }

    @Override // com.snap.camerakit.internal.ms1
    public final gc0 c(Runnable runnable) {
        or3 or3Var = new or3(runnable);
        this.a.a(or3Var);
        return or3Var;
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.d.get();
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        if (this.d.compareAndSet(false, true)) {
            this.a.a();
            this.c.b.c();
            this.b.c();
        }
    }
}
