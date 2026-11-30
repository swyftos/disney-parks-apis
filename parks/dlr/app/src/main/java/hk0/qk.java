package hk0;

import java.util.concurrent.Callable;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class qk extends s8 {
    public final ScheduledThreadPoolExecutor a;
    public volatile boolean b;

    public qk(ThreadFactory threadFactory) {
        this.a = pb.a(threadFactory);
    }

    @Override // hk0.s8
    public final p4 a(Runnable runnable, long j, TimeUnit timeUnit) {
        return this.b ? ek.INSTANCE : c(runnable, j, timeUnit, null);
    }

    @Override // hk0.p4
    public final void b() {
        if (this.b) {
            return;
        }
        this.b = true;
        this.a.shutdownNow();
    }

    public final a6 c(Runnable runnable, long j, TimeUnit timeUnit, f8 f8Var) {
        a6 a6Var = new a6(w.c(runnable), f8Var);
        if (f8Var != null && !f8Var.a(a6Var)) {
            return a6Var;
        }
        try {
            a6Var.a(j <= 0 ? this.a.submit((Callable) a6Var) : this.a.schedule((Callable) a6Var, j, timeUnit));
            return a6Var;
        } catch (RejectedExecutionException e) {
            if (f8Var != null) {
                f8Var.b(a6Var);
            }
            w.f(e);
            return a6Var;
        }
    }

    @Override // hk0.s8
    public final p4 b(Runnable runnable) {
        return a(runnable, 0L, null);
    }
}
