package com.snap.camerakit.internal;

import java.util.concurrent.Callable;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class s63 extends ms1 {
    public final ScheduledThreadPoolExecutor a;
    public volatile boolean b;

    public s63(hy0 hy0Var) {
        this.a = nc2.a(hy0Var);
    }

    @Override // com.snap.camerakit.internal.ms1
    public final gc0 b(Runnable runnable, long j, TimeUnit timeUnit) {
        return this.b ? m16.INSTANCE : d(runnable, j, timeUnit, null);
    }

    @Override // com.snap.camerakit.internal.ms1
    public final gc0 c(Runnable runnable) {
        return b(runnable, 0L, null);
    }

    public final no0 d(Runnable runnable, long j, TimeUnit timeUnit, og1 og1Var) {
        no0 no0Var = new no0(ud0.c(runnable), og1Var);
        if (og1Var != null && !og1Var.a(no0Var)) {
            return no0Var;
        }
        try {
            no0Var.a(j <= 0 ? this.a.submit((Callable) no0Var) : this.a.schedule((Callable) no0Var, j, timeUnit));
            return no0Var;
        } catch (RejectedExecutionException e) {
            if (og1Var != null) {
                og1Var.c(no0Var);
            }
            ud0.g(e);
            return no0Var;
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.b;
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        if (this.b) {
            return;
        }
        this.b = true;
        this.a.shutdownNow();
    }
}
