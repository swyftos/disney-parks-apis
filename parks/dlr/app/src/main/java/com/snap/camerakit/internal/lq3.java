package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class lq3 extends ms1 implements Runnable {
    public final xf3 b;
    public final f14 c;
    public final AtomicBoolean d = new AtomicBoolean();
    public final nj1 a = new nj1();

    public lq3(xf3 xf3Var) {
        f14 f14Var;
        f14 f14Var2;
        this.b = xf3Var;
        if (xf3Var.c.b) {
            f14Var2 = ib4.h;
        } else {
            do {
                if (xf3Var.b.isEmpty()) {
                    f14Var = new f14(xf3Var.f);
                    xf3Var.c.a(f14Var);
                    break;
                }
                f14Var = (f14) xf3Var.b.poll();
            } while (f14Var == null);
            f14Var2 = f14Var;
        }
        this.c = f14Var2;
    }

    @Override // com.snap.camerakit.internal.ms1
    public final gc0 b(Runnable runnable, long j, TimeUnit timeUnit) {
        return this.a.b ? m16.INSTANCE : this.c.d(runnable, j, timeUnit, this.a);
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        if (this.d.compareAndSet(false, true)) {
            this.a.c();
            if (ib4.i) {
                this.c.d(this, 0L, TimeUnit.NANOSECONDS, null);
                return;
            }
            xf3 xf3Var = this.b;
            f14 f14Var = this.c;
            xf3Var.getClass();
            f14Var.c = System.nanoTime() + xf3Var.a;
            xf3Var.b.offer(f14Var);
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.d.get();
    }

    @Override // java.lang.Runnable
    public final void run() {
        xf3 xf3Var = this.b;
        f14 f14Var = this.c;
        xf3Var.getClass();
        f14Var.c = System.nanoTime() + xf3Var.a;
        xf3Var.b.offer(f14Var);
    }
}
