package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class aa extends ms1 {
    public final cd a;
    public final nj1 b;
    public final cd c;
    public final uu d;
    public volatile boolean e;

    public aa(uu uuVar) {
        this.d = uuVar;
        cd cdVar = new cd();
        this.a = cdVar;
        nj1 nj1Var = new nj1();
        this.b = nj1Var;
        cd cdVar2 = new cd();
        this.c = cdVar2;
        cdVar2.a(cdVar);
        cdVar2.a(nj1Var);
    }

    @Override // com.snap.camerakit.internal.ms1
    public final gc0 b(Runnable runnable, long j, TimeUnit timeUnit) {
        return this.e ? m16.INSTANCE : this.d.d(runnable, j, timeUnit, this.b);
    }

    @Override // com.snap.camerakit.internal.ms1
    public final gc0 c(Runnable runnable) {
        return this.e ? m16.INSTANCE : this.d.d(runnable, 0L, TimeUnit.MILLISECONDS, this.a);
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.e;
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        if (this.e) {
            return;
        }
        this.e = true;
        this.c.c();
    }
}
