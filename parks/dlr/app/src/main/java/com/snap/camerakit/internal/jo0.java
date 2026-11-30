package com.snap.camerakit.internal;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class jo0 extends y22 {
    public static final y22 d = l40.a;
    public final ExecutorService c;

    public jo0(ExecutorService executorService) {
        this.c = executorService;
    }

    @Override // com.snap.camerakit.internal.y22
    public final gc0 a(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        if (!(this.c instanceof ScheduledExecutorService)) {
            return super.a(runnable, j, j2, timeUnit);
        }
        try {
            e40 e40Var = new e40(ud0.c(runnable), false);
            e40Var.a(((ScheduledExecutorService) this.c).scheduleAtFixedRate(e40Var, j, j2, timeUnit));
            return e40Var;
        } catch (RejectedExecutionException e) {
            ud0.g(e);
            return m16.INSTANCE;
        }
    }

    @Override // com.snap.camerakit.internal.y22
    public final gc0 b(Runnable runnable, long j, TimeUnit timeUnit) {
        Runnable runnableC = ud0.c(runnable);
        if (this.c instanceof ScheduledExecutorService) {
            try {
                be0 be0Var = new be0(runnableC, false);
                be0Var.a(((ScheduledExecutorService) this.c).schedule(be0Var, j, timeUnit));
                return be0Var;
            } catch (RejectedExecutionException e) {
                ud0.g(e);
                return m16.INSTANCE;
            }
        }
        xi xiVar = new xi(runnableC);
        gc0 gc0VarB = d.b(new t8(this, xiVar), j, timeUnit);
        lu luVar = xiVar.a;
        luVar.getClass();
        d04.a((AtomicReference) luVar, gc0VarB);
        return xiVar;
    }

    @Override // com.snap.camerakit.internal.y22
    public final ms1 k() {
        return new yd0(this.c);
    }

    @Override // com.snap.camerakit.internal.y22
    public final gc0 l(Runnable runnable) {
        Runnable runnableC = ud0.c(runnable);
        try {
            if (this.c != null) {
                be0 be0Var = new be0(runnableC, false);
                be0Var.a(this.c.submit(be0Var));
                return be0Var;
            }
            kt ktVar = new kt(runnableC);
            this.c.execute(ktVar);
            return ktVar;
        } catch (RejectedExecutionException e) {
            ud0.g(e);
            return m16.INSTANCE;
        }
    }
}
