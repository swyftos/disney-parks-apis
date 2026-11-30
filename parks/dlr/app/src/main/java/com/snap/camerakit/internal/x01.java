package com.snap.camerakit.internal;

import java.util.concurrent.Callable;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class x01 extends ms1 {
    public final ScheduledExecutorService a;
    public final nj1 b = new nj1();
    public volatile boolean c;

    public x01(ScheduledExecutorService scheduledExecutorService) {
        this.a = scheduledExecutorService;
    }

    @Override // com.snap.camerakit.internal.ms1
    public final gc0 b(Runnable runnable, long j, TimeUnit timeUnit) {
        if (this.c) {
            return m16.INSTANCE;
        }
        no0 no0Var = new no0(ud0.c(runnable), this.b);
        this.b.a((gc0) no0Var);
        try {
            no0Var.a(j <= 0 ? this.a.submit((Callable) no0Var) : this.a.schedule((Callable) no0Var, j, timeUnit));
            return no0Var;
        } catch (RejectedExecutionException e) {
            c();
            ud0.g(e);
            return m16.INSTANCE;
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        if (this.c) {
            return;
        }
        this.c = true;
        this.b.c();
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.c;
    }
}
