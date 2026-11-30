package com.snap.camerakit.internal;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wr0 implements ScheduledExecutorService, AutoCloseable {
    public final ScheduledThreadPoolExecutor a;
    public final l2 b;
    public final AtomicBoolean c;

    public wr0(ScheduledThreadPoolExecutor scheduledThreadPoolExecutor, l2 l2Var) {
        vc0.j(scheduledThreadPoolExecutor, "delegate");
        this.a = scheduledThreadPoolExecutor;
        this.b = l2Var;
        this.c = new AtomicBoolean();
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean awaitTermination(long j, TimeUnit timeUnit) {
        vc0.j(timeUnit, "unit");
        return false;
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        androidx.activity.m0.a(this);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        vc0.j(runnable, "command");
        if (this.c.get()) {
            return;
        }
        l2 l2Var = this.b;
        if (!(runnable instanceof kh0)) {
            if (runnable instanceof j24) {
                Runnable runnable2 = ((j24) runnable).a;
                if (runnable2 instanceof kh0) {
                    l2Var = ((kh0) runnable2).b;
                }
            }
            runnable = new kh0(runnable, l2Var);
        }
        this.a.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public final List invokeAll(Collection collection) {
        return this.a.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public final Object invokeAny(Collection collection) {
        return this.a.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isShutdown() {
        return this.c.get();
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isTerminated() {
        return this.a.isTerminated();
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        vc0.j(runnable, "command");
        vc0.j(timeUnit, "unit");
        l2 l2Var = this.b;
        if (!(runnable instanceof kh0)) {
            if (runnable instanceof j24) {
                Runnable runnable2 = ((j24) runnable).a;
                if (runnable2 instanceof kh0) {
                    l2Var = ((kh0) runnable2).b;
                }
            }
            runnable = new kh0(runnable, l2Var);
        }
        ScheduledFuture<?> scheduledFutureSchedule = this.a.schedule(runnable, j, timeUnit);
        vc0.i(scheduledFutureSchedule, "delegate.schedule(wrapped, delay, unit)");
        return scheduledFutureSchedule;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        vc0.j(runnable, "command");
        vc0.j(timeUnit, "unit");
        l2 l2Var = this.b;
        if (!(runnable instanceof kh0)) {
            if (runnable instanceof j24) {
                Runnable runnable2 = ((j24) runnable).a;
                if (runnable2 instanceof kh0) {
                    l2Var = ((kh0) runnable2).b;
                }
            }
            runnable = new kh0(runnable, l2Var);
        }
        ScheduledFuture<?> scheduledFutureScheduleAtFixedRate = this.a.scheduleAtFixedRate(runnable, j, j2, timeUnit);
        vc0.i(scheduledFutureScheduleAtFixedRate, "delegate.scheduleAtFixed…itialDelay, period, unit)");
        return scheduledFutureScheduleAtFixedRate;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        vc0.j(runnable, "command");
        vc0.j(timeUnit, "unit");
        l2 l2Var = this.b;
        if (!(runnable instanceof kh0)) {
            if (runnable instanceof j24) {
                Runnable runnable2 = ((j24) runnable).a;
                if (runnable2 instanceof kh0) {
                    l2Var = ((kh0) runnable2).b;
                }
            }
            runnable = new kh0(runnable, l2Var);
        }
        ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay = this.a.scheduleWithFixedDelay(runnable, j, j2, timeUnit);
        vc0.i(scheduledFutureScheduleWithFixedDelay, "delegate.scheduleWithFix…nitialDelay, delay, unit)");
        return scheduledFutureScheduleWithFixedDelay;
    }

    @Override // java.util.concurrent.ExecutorService
    public final void shutdown() {
        this.c.set(true);
        if (this.a.isShutdown()) {
            return;
        }
        this.a.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public final List shutdownNow() {
        List list = Collections.EMPTY_LIST;
        vc0.i(list, "emptyList()");
        return list;
    }

    @Override // java.util.concurrent.ExecutorService
    public final Future submit(Runnable runnable) {
        return this.a.submit(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public final List invokeAll(Collection collection, long j, TimeUnit timeUnit) {
        return this.a.invokeAll(collection, j, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public final Object invokeAny(Collection collection, long j, TimeUnit timeUnit) {
        return this.a.invokeAny(collection, j, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public final Future submit(Runnable runnable, Object obj) {
        return this.a.submit(runnable, obj);
    }

    @Override // java.util.concurrent.ExecutorService
    public final Future submit(Callable callable) {
        return this.a.submit(callable);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        vc0.j(callable, "callable");
        vc0.j(timeUnit, "unit");
        l2 l2Var = this.b;
        if (!(callable instanceof t56)) {
            callable = new t56(callable, l2Var);
        }
        ScheduledFuture scheduledFutureSchedule = this.a.schedule(callable, j, timeUnit);
        vc0.i(scheduledFutureSchedule, "delegate.schedule(wrapped, delay, unit)");
        return scheduledFutureSchedule;
    }
}
