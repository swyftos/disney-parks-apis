package hk0;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class c0 implements ScheduledExecutorService, AutoCloseable {
    public final /* synthetic */ ScheduledExecutorService a;
    public final AtomicBoolean b;
    public final n6 c;
    public final vn d;
    public final so e;

    public c0(n6 delegate, vn callsite, so priority) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(callsite, "callsite");
        Intrinsics.checkNotNullParameter(priority, "priority");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.a = delegate;
        this.b = new AtomicBoolean();
        this.c = delegate;
        this.d = callsite;
        this.e = priority;
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean awaitTermination(long j, TimeUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        return false;
    }

    public final void b() {
        this.b.set(true);
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        androidx.activity.m0.a(this);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "command");
        if (this.b.get()) {
            return;
        }
        vn callsite = this.d;
        so priority = this.e;
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        Intrinsics.checkNotNullParameter(callsite, "callsite");
        Intrinsics.checkNotNullParameter(priority, "priority");
        if (!(runnable instanceof k4)) {
            runnable = new k4(runnable, callsite, priority);
        }
        ((ch) this.c).execute(runnable);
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
        return this.b.get();
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isTerminated() {
        return this.a.isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public final List shutdownNow() {
        List list = Collections.EMPTY_LIST;
        Intrinsics.checkNotNullExpressionValue(list, "emptyList()");
        return list;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit unit) {
        Intrinsics.checkNotNullParameter(runnable, "command");
        Intrinsics.checkNotNullParameter(unit, "unit");
        vn callsite = this.d;
        so priority = this.e;
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        Intrinsics.checkNotNullParameter(callsite, "callsite");
        Intrinsics.checkNotNullParameter(priority, "priority");
        if (!(runnable instanceof k4)) {
            runnable = new k4(runnable, callsite, priority);
        }
        ScheduledFuture<?> scheduledFutureSchedule = this.c.schedule(runnable, j, unit);
        Intrinsics.checkNotNullExpressionValue(scheduledFutureSchedule, "delegate.schedule(wrapped, delay, unit)");
        return scheduledFutureSchedule;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit unit) {
        Intrinsics.checkNotNullParameter(runnable, "command");
        Intrinsics.checkNotNullParameter(unit, "unit");
        vn callsite = this.d;
        so priority = this.e;
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        Intrinsics.checkNotNullParameter(callsite, "callsite");
        Intrinsics.checkNotNullParameter(priority, "priority");
        if (!(runnable instanceof k4)) {
            runnable = new k4(runnable, callsite, priority);
        }
        ScheduledFuture<?> scheduledFutureScheduleAtFixedRate = this.c.scheduleAtFixedRate(runnable, j, j2, unit);
        Intrinsics.checkNotNullExpressionValue(scheduledFutureScheduleAtFixedRate, "delegate.scheduleAtFixed…itialDelay, period, unit)");
        return scheduledFutureScheduleAtFixedRate;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit unit) {
        Intrinsics.checkNotNullParameter(runnable, "command");
        Intrinsics.checkNotNullParameter(unit, "unit");
        vn callsite = this.d;
        so priority = this.e;
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        Intrinsics.checkNotNullParameter(callsite, "callsite");
        Intrinsics.checkNotNullParameter(priority, "priority");
        if (!(runnable instanceof k4)) {
            runnable = new k4(runnable, callsite, priority);
        }
        ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay = this.c.scheduleWithFixedDelay(runnable, j, j2, unit);
        Intrinsics.checkNotNullExpressionValue(scheduledFutureScheduleWithFixedDelay, "delegate.scheduleWithFix…nitialDelay, delay, unit)");
        return scheduledFutureScheduleWithFixedDelay;
    }

    @Override // java.util.concurrent.ExecutorService
    public final void shutdown() {
        b();
        if (this.c.isShutdown()) {
            return;
        }
        this.c.shutdown();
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

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit unit) {
        Intrinsics.checkNotNullParameter(callable, "callable");
        Intrinsics.checkNotNullParameter(unit, "unit");
        vn callsite = this.d;
        Intrinsics.checkNotNullParameter(callable, "callable");
        Intrinsics.checkNotNullParameter(callsite, "callsite");
        if (!(callable instanceof c3)) {
            callable = new c3(callable, callsite);
        }
        ScheduledFuture scheduledFutureSchedule = this.c.schedule(callable, j, unit);
        Intrinsics.checkNotNullExpressionValue(scheduledFutureSchedule, "delegate.schedule(wrapped, delay, unit)");
        return scheduledFutureSchedule;
    }

    @Override // java.util.concurrent.ExecutorService
    public final Future submit(Callable callable) {
        return this.a.submit(callable);
    }
}
