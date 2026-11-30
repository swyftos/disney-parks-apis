package ed;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class f0 extends n {
    private final e a;
    private final l b;
    private final AtomicBoolean c;
    private final ScheduledExecutorService d;
    private final AtomicBoolean e;

    public f0(e eVar, l lVar) throws IllegalArgumentException {
        this(eVar, lVar, Executors.newSingleThreadScheduledExecutor());
    }

    public static /* synthetic */ void g(final f0 f0Var) {
        final d dVarPeek = f0Var.a.peek();
        if (dVarPeek == null) {
            f0Var.e.set(false);
        } else {
            f0Var.b.b(dVarPeek, new m() { // from class: ed.d0
                @Override // ed.m
                public final void a(boolean z) {
                    f0.i(this.a, dVarPeek, z);
                }
            });
        }
    }

    public static /* synthetic */ void h(f0 f0Var) {
        f0Var.e.set(false);
        f0Var.j();
    }

    public static /* synthetic */ void i(final f0 f0Var, d dVar, boolean z) {
        if (!z) {
            f0Var.d.schedule(new Runnable() { // from class: ed.e0
                @Override // java.lang.Runnable
                public final void run() {
                    f0.h(this.a);
                }
            }, f0Var.b.a(dVar), TimeUnit.SECONDS);
        } else {
            f0Var.a.remove();
            f0Var.e.set(false);
            f0Var.j();
        }
    }

    private void j() {
        if (!this.c.get() && this.e.compareAndSet(false, true)) {
            this.d.execute(new Runnable() { // from class: ed.c0
                @Override // java.lang.Runnable
                public final void run() {
                    f0.g(this.a);
                }
            });
        }
    }

    @Override // ed.n
    public void a() {
        this.c.set(false);
        j();
    }

    @Override // ed.n
    public void b() {
        this.a.clear();
    }

    @Override // ed.n
    public void c() {
        f();
        this.a.close();
        this.d.shutdown();
    }

    @Override // ed.n
    public boolean e(d dVar) {
        boolean zA = this.a.a(dVar);
        j();
        return zA;
    }

    @Override // ed.n
    public void f() {
        this.c.set(true);
    }

    f0(e eVar, l lVar, ScheduledExecutorService scheduledExecutorService) {
        this.c = new AtomicBoolean(true);
        this.e = new AtomicBoolean(false);
        if (eVar == null || lVar == null) {
            throw new IllegalArgumentException("Null value is not allowed in PersistentHitQueue Constructor.");
        }
        this.a = eVar;
        this.b = lVar;
        this.d = scheduledExecutorService;
    }
}
