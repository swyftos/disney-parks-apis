package bn0;

import java.util.concurrent.Callable;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class e extends qm0.k.b implements tm0.b {
    private final ScheduledExecutorService a;
    volatile boolean b;

    public e(ThreadFactory threadFactory) {
        this.a = i.a(threadFactory);
    }

    @Override // qm0.k.b
    public tm0.b b(Runnable runnable, long j, TimeUnit timeUnit) {
        return this.b ? wm0.c.INSTANCE : c(runnable, j, timeUnit, null);
    }

    public h c(Runnable runnable, long j, TimeUnit timeUnit, wm0.a aVar) {
        h hVar = new h(dn0.a.n(runnable), aVar);
        if (aVar != null && !aVar.a(hVar)) {
            return hVar;
        }
        try {
            hVar.a(j <= 0 ? this.a.submit((Callable) hVar) : this.a.schedule((Callable) hVar, j, timeUnit));
            return hVar;
        } catch (RejectedExecutionException e) {
            if (aVar != null) {
                aVar.b(hVar);
            }
            dn0.a.l(e);
            return hVar;
        }
    }

    public tm0.b d(Runnable runnable, long j, TimeUnit timeUnit) {
        g gVar = new g(dn0.a.n(runnable));
        try {
            gVar.a(j <= 0 ? this.a.submit(gVar) : this.a.schedule(gVar, j, timeUnit));
            return gVar;
        } catch (RejectedExecutionException e) {
            dn0.a.l(e);
            return wm0.c.INSTANCE;
        }
    }

    @Override // tm0.b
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
