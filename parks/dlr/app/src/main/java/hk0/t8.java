package hk0;

import java.util.concurrent.Callable;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class t8 extends s8 {
    public final ScheduledExecutorService a;
    public final j2 b = new j2();
    public volatile boolean c;

    public t8(ScheduledExecutorService scheduledExecutorService) {
        this.a = scheduledExecutorService;
    }

    @Override // hk0.s8
    public final p4 a(Runnable runnable, long j, TimeUnit timeUnit) {
        if (this.c) {
            return ek.INSTANCE;
        }
        a6 a6Var = new a6(w.c(runnable), this.b);
        this.b.a((p4) a6Var);
        try {
            a6Var.a(j <= 0 ? this.a.submit((Callable) a6Var) : this.a.schedule((Callable) a6Var, j, timeUnit));
            return a6Var;
        } catch (RejectedExecutionException e) {
            b();
            w.f(e);
            return ek.INSTANCE;
        }
    }

    @Override // hk0.p4
    public final void b() {
        if (this.c) {
            return;
        }
        this.c = true;
        this.b.b();
    }
}
