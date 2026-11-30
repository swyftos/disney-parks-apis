package hk0;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class p6 extends s8 implements Runnable {
    public final r5 b;
    public final j8 c;
    public final AtomicBoolean d = new AtomicBoolean();
    public final j2 a = new j2();

    public p6(r5 r5Var) {
        this.b = r5Var;
        this.c = r5Var.a();
    }

    @Override // hk0.s8
    public final p4 a(Runnable runnable, long j, TimeUnit timeUnit) {
        return this.a.b ? ek.INSTANCE : this.c.c(runnable, j, timeUnit, this.a);
    }

    @Override // hk0.p4
    public final void b() {
        if (this.d.compareAndSet(false, true)) {
            this.a.b();
            if (j9.h) {
                this.c.c(this, 0L, TimeUnit.NANOSECONDS, null);
                return;
            }
            r5 r5Var = this.b;
            j8 j8Var = this.c;
            r5Var.getClass();
            j8Var.c = System.nanoTime() + r5Var.a;
            r5Var.b.offer(j8Var);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        r5 r5Var = this.b;
        j8 j8Var = this.c;
        r5Var.getClass();
        j8Var.c = System.nanoTime() + r5Var.a;
        r5Var.b.offer(j8Var);
    }
}
