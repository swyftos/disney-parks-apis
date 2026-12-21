package Xa;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p144kotlin.Metadata;

/* JADX INFO: renamed from: Xa.q0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Executors.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J5\u0010\u0010\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000f*\u00020\u00072\n\u0010\n\u001a\u00060\bj\u0002`\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0017\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u000b2\n\u0010\n\u001a\u00060\bj\u0002`\tH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00140\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ+\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u000e\u001a\u00020\r2\n\u0010\n\u001a\u00060\bj\u0002`\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0014H\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u001a\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010%H\u0096\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b+\u0010,R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100¨\u00061"}, d2 = {"LXa/q0;", "LXa/p0;", "LXa/V;", "Ljava/util/concurrent/Executor;", "executor", "<init>", "(Ljava/util/concurrent/Executor;)V", "Ljava/util/concurrent/ScheduledExecutorService;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "LCa/i;", "context", "", "timeMillis", "Ljava/util/concurrent/ScheduledFuture;", "b1", "(Ljava/util/concurrent/ScheduledExecutorService;Ljava/lang/Runnable;LCa/i;J)Ljava/util/concurrent/ScheduledFuture;", "Ljava/util/concurrent/RejectedExecutionException;", "exception", "Lza/G;", "a1", "(LCa/i;Ljava/util/concurrent/RejectedExecutionException;)V", "V0", "(LCa/i;Ljava/lang/Runnable;)V", "LXa/n;", "continuation", "y0", "(JLXa/n;)V", "LXa/e0;", "m0", "(JLjava/lang/Runnable;LCa/i;)LXa/e0;", "close", "()V", "", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "c", "Ljava/util/concurrent/Executor;", "Z0", "()Ljava/util/concurrent/Executor;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C2070q0 extends AbstractC2068p0 implements V {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Executor executor;

    public C2070q0(Executor executor) {
        this.executor = executor;
        if (getExecutor() instanceof ScheduledThreadPoolExecutor) {
            ((ScheduledThreadPoolExecutor) getExecutor()).setRemoveOnCancelPolicy(true);
        }
    }

    private final void a1(Ca.i context, RejectedExecutionException exception) {
        A0.c(context, C2064n0.a("The task was rejected", exception));
    }

    private final ScheduledFuture<?> b1(ScheduledExecutorService scheduledExecutorService, Runnable runnable, Ca.i iVar, long j10) {
        try {
            return scheduledExecutorService.schedule(runnable, j10, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e10) {
            a1(iVar, e10);
            return null;
        }
    }

    @Override // Xa.K
    public void V0(Ca.i context, Runnable block) {
        try {
            Executor executor = getExecutor();
            C2041c.a();
            executor.execute(block);
        } catch (RejectedExecutionException e10) {
            C2041c.a();
            a1(context, e10);
            C2042c0.b().V0(context, block);
        }
    }

    @Override // Xa.AbstractC2068p0
    /* JADX INFO: renamed from: Z0, reason: from getter */
    public Executor getExecutor() {
        return this.executor;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Executor executor = getExecutor();
        ExecutorService executorService = executor instanceof ExecutorService ? (ExecutorService) executor : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    public boolean equals(Object other) {
        return (other instanceof C2070q0) && ((C2070q0) other).getExecutor() == getExecutor();
    }

    public int hashCode() {
        return System.identityHashCode(getExecutor());
    }

    @Override // Xa.V
    public InterfaceC2046e0 m0(long timeMillis, Runnable block, Ca.i context) {
        long j10;
        Runnable runnable;
        Ca.i iVar;
        Executor executor = getExecutor();
        ScheduledFuture<?> scheduledFutureB1 = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            j10 = timeMillis;
            runnable = block;
            iVar = context;
            scheduledFutureB1 = b1(scheduledExecutorService, runnable, iVar, j10);
        } else {
            j10 = timeMillis;
            runnable = block;
            iVar = context;
        }
        return scheduledFutureB1 != null ? new C2044d0(scheduledFutureB1) : Q.f13382h.m0(j10, runnable, iVar);
    }

    @Override // Xa.K
    /* JADX INFO: renamed from: toString */
    public String getName() {
        return getExecutor().toString();
    }

    @Override // Xa.V
    public void y0(long timeMillis, InterfaceC2063n<? super p337za.G> continuation) {
        long j10;
        Executor executor = getExecutor();
        ScheduledFuture<?> scheduledFutureB1 = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            j10 = timeMillis;
            scheduledFutureB1 = b1(scheduledExecutorService, new P0(this, continuation), continuation.getContext(), j10);
        } else {
            j10 = timeMillis;
        }
        if (scheduledFutureB1 != null) {
            r.c(continuation, new C2059l(scheduledFutureB1));
        } else {
            Q.f13382h.y0(j10, continuation);
        }
    }
}
