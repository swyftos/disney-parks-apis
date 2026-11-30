package qm0;

import java.util.concurrent.Callable;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class e extends hm0.e.b implements im0.b {
    private final ScheduledExecutorService a;
    volatile boolean b;

    public e(ThreadFactory threadFactory) {
        this.a = j.a(threadFactory);
    }

    @Override // hm0.e.b
    public im0.b b(Runnable runnable, long j, TimeUnit timeUnit) {
        return this.b ? lm0.c.INSTANCE : c(runnable, j, timeUnit, null);
    }

    public i c(Runnable runnable, long j, TimeUnit timeUnit, lm0.a aVar) {
        i iVar = new i(sm0.a.n(runnable), aVar);
        if (aVar != null && !aVar.c(iVar)) {
            return iVar;
        }
        try {
            iVar.a(j <= 0 ? this.a.submit((Callable) iVar) : this.a.schedule((Callable) iVar, j, timeUnit));
            return iVar;
        } catch (RejectedExecutionException e) {
            if (aVar != null) {
                aVar.a(iVar);
            }
            sm0.a.l(e);
            return iVar;
        }
    }

    public im0.b d(Runnable runnable, long j, TimeUnit timeUnit) {
        h hVar = new h(sm0.a.n(runnable));
        try {
            hVar.a(j <= 0 ? this.a.submit(hVar) : this.a.schedule(hVar, j, timeUnit));
            return hVar;
        } catch (RejectedExecutionException e) {
            sm0.a.l(e);
            return lm0.c.INSTANCE;
        }
    }

    @Override // im0.b
    public void dispose() {
        if (this.b) {
            return;
        }
        this.b = true;
        this.a.shutdownNow();
    }

    public void e() {
        if (this.b) {
            return;
        }
        this.b = true;
        this.a.shutdown();
    }
}
