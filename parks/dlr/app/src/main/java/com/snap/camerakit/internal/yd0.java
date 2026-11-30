package com.snap.camerakit.internal;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class yd0 extends ms1 implements Runnable {
    public final ExecutorService a;
    public volatile boolean c;
    public final AtomicInteger d = new AtomicInteger();
    public final nj1 e = new nj1();
    public final yf3 b = new yf3();

    public yd0(ExecutorService executorService) {
        this.a = executorService;
    }

    @Override // com.snap.camerakit.internal.ms1
    public final gc0 b(Runnable runnable, long j, TimeUnit timeUnit) {
        if (j <= 0) {
            return c(runnable);
        }
        if (this.c) {
            return m16.INSTANCE;
        }
        lu luVar = new lu();
        lu luVar2 = new lu(luVar);
        no0 no0Var = new no0(new b40(this, luVar2, ud0.c(runnable)), this.e);
        this.e.a((gc0) no0Var);
        ExecutorService executorService = this.a;
        if (executorService instanceof ScheduledExecutorService) {
            try {
                no0Var.a(((ScheduledExecutorService) executorService).schedule((Callable) no0Var, j, timeUnit));
            } catch (RejectedExecutionException e) {
                this.c = true;
                ud0.g(e);
                return m16.INSTANCE;
            }
        } else {
            no0Var.a(new y06(jo0.d.b(no0Var, j, timeUnit)));
        }
        d04.a((AtomicReference) luVar, (gc0) no0Var);
        return luVar2;
    }

    @Override // com.snap.camerakit.internal.ms1
    public final gc0 c(Runnable runnable) {
        if (this.c) {
            return m16.INSTANCE;
        }
        kt ktVar = new kt(ud0.c(runnable));
        this.b.offer(ktVar);
        if (this.d.getAndIncrement() != 0) {
            return ktVar;
        }
        try {
            this.a.execute(this);
            return ktVar;
        } catch (RejectedExecutionException e) {
            this.c = true;
            this.b.clear();
            ud0.g(e);
            return m16.INSTANCE;
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.c;
    }

    @Override // java.lang.Runnable
    public final void run() {
        yf3 yf3Var = this.b;
        int iAddAndGet = 1;
        while (!this.c) {
            while (true) {
                Runnable runnable = (Runnable) yf3Var.poll();
                if (runnable == null) {
                    break;
                }
                runnable.run();
                if (this.c) {
                    yf3Var.clear();
                    return;
                }
            }
            if (this.c) {
                yf3Var.clear();
                return;
            } else {
                iAddAndGet = this.d.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }
        yf3Var.clear();
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        if (this.c) {
            return;
        }
        this.c = true;
        this.e.c();
        if (this.d.getAndIncrement() == 0) {
            this.b.clear();
        }
    }
}
