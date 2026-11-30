package hk0;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class gj extends s8 implements Runnable {
    public final boolean a;
    public final boolean b;
    public final Executor c;
    public volatile boolean e;
    public final AtomicInteger f = new AtomicInteger();
    public final j2 g = new j2();
    public final po d = new po();

    public gj(Executor executor, boolean z, boolean z2) {
        this.c = executor;
        this.a = z;
        this.b = z2;
    }

    @Override // hk0.s8
    public final p4 a(Runnable runnable, long j, TimeUnit timeUnit) {
        if (j <= 0) {
            return b(runnable);
        }
        if (this.e) {
            return ek.INSTANCE;
        }
        tl tlVar = new tl();
        tl tlVar2 = new tl(tlVar);
        a6 a6Var = new a6(new ii(this, tlVar2, w.c(runnable)), this.g);
        this.g.a((p4) a6Var);
        Executor executor = this.c;
        if (executor instanceof ScheduledExecutorService) {
            try {
                a6Var.a(((ScheduledExecutorService) executor).schedule((Callable) a6Var, j, timeUnit));
            } catch (RejectedExecutionException e) {
                this.e = true;
                w.f(e);
                return ek.INSTANCE;
            }
        } else {
            a6Var.a(new bb(fk.d.b(a6Var, j, timeUnit)));
        }
        d9.a((AtomicReference) tlVar, (p4) a6Var);
        return tlVar2;
    }

    @Override // hk0.p4
    public final void b() {
        if (this.e) {
            return;
        }
        this.e = true;
        this.g.b();
        if (this.f.getAndIncrement() == 0) {
            this.d.clear();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.b) {
            po poVar = this.d;
            if (!this.e) {
                ((Runnable) poVar.d()).run();
                if (!this.e) {
                    if (this.f.decrementAndGet() != 0) {
                        this.c.execute(this);
                        return;
                    }
                    return;
                }
            }
            poVar.clear();
            return;
        }
        po poVar2 = this.d;
        int iAddAndGet = 1;
        loop0: while (!this.e) {
            while (true) {
                Runnable runnable = (Runnable) poVar2.d();
                if (runnable == null) {
                    break;
                }
                runnable.run();
                if (this.e) {
                    break loop0;
                }
            }
            if (this.e) {
                break;
            }
            iAddAndGet = this.f.addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
        }
        poVar2.clear();
    }

    @Override // hk0.s8
    public final p4 b(Runnable runnable) {
        p4 ngVar;
        if (this.e) {
            return ek.INSTANCE;
        }
        Runnable runnableC = w.c(runnable);
        if (this.a) {
            ngVar = new lh(runnableC, this.g);
            this.g.a(ngVar);
        } else {
            ngVar = new ng(runnableC);
        }
        this.d.a(ngVar);
        if (this.f.getAndIncrement() != 0) {
            return ngVar;
        }
        try {
            this.c.execute(this);
            return ngVar;
        } catch (RejectedExecutionException e) {
            this.e = true;
            this.d.clear();
            w.f(e);
            return ek.INSTANCE;
        }
    }
}
