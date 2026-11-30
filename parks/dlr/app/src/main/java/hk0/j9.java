package hk0;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class j9 extends s9 {
    public static final y1 c;
    public static final y1 d;
    public static final j8 g;
    public static final boolean h;
    public static final r5 i;
    public final ThreadFactory a;
    public final AtomicReference b = new AtomicReference(i);
    public static final TimeUnit f = TimeUnit.SECONDS;
    public static final long e = Long.getLong("rx3.io-keep-alive-time", 60).longValue();

    static {
        j8 j8Var = new j8(new y1("RxCachedThreadSchedulerShutdown"));
        g = j8Var;
        j8Var.b();
        int iMax = Math.max(1, Math.min(10, Integer.getInteger("rx3.io-priority", 5).intValue()));
        y1 y1Var = new y1("RxCachedThreadScheduler", iMax, false);
        c = y1Var;
        d = new y1("RxCachedWorkerPoolEvictor", iMax, false);
        h = Boolean.getBoolean("rx3.io-scheduled-release");
        r5 r5Var = new r5(0L, null, y1Var);
        i = r5Var;
        r5Var.c.b();
        ScheduledFuture scheduledFuture = r5Var.e;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        ScheduledExecutorService scheduledExecutorService = r5Var.d;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
        }
    }

    public j9(y1 y1Var) {
        this.a = y1Var;
        e();
    }

    @Override // hk0.s9
    public final s8 c() {
        return new p6((r5) this.b.get());
    }

    @Override // hk0.s9
    public final void d() {
        AtomicReference atomicReference = this.b;
        r5 r5Var = i;
        r5 r5Var2 = (r5) atomicReference.getAndSet(r5Var);
        if (r5Var2 != r5Var) {
            r5Var2.c.b();
            ScheduledFuture scheduledFuture = r5Var2.e;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(true);
            }
            ScheduledExecutorService scheduledExecutorService = r5Var2.d;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdownNow();
            }
        }
    }

    public final void e() {
        r5 r5Var = new r5(e, f, this.a);
        if (a0.d1.a(this.b, i, r5Var)) {
            return;
        }
        r5Var.c.b();
        ScheduledFuture scheduledFuture = r5Var.e;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        ScheduledExecutorService scheduledExecutorService = r5Var.d;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
        }
    }
}
