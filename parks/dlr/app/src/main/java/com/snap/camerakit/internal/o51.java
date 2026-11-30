package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class o51 extends tg2 {
    public final /* synthetic */ qf1 a;

    public o51(qf1 qf1Var) {
        this.a = qf1Var;
    }

    @Override // com.snap.camerakit.internal.me1
    public final int a(int i) {
        this.a.l = true;
        return 2;
    }

    @Override // com.snap.camerakit.internal.at0
    public final void b() {
        if (this.a.h) {
            return;
        }
        this.a.h = true;
        Runnable runnable = (Runnable) this.a.c.getAndSet(null);
        if (runnable != null) {
            runnable.run();
        }
        this.a.g.lazySet(null);
        if (this.a.j.getAndIncrement() == 0) {
            this.a.g.lazySet(null);
            qf1 qf1Var = this.a;
            if (qf1Var.l) {
                return;
            }
            qf1Var.b.clear();
        }
    }

    @Override // com.snap.camerakit.internal.t83
    public final void clear() {
        this.a.b.clear();
    }

    @Override // com.snap.camerakit.internal.t83
    public final boolean isEmpty() {
        return this.a.b.isEmpty();
    }

    @Override // com.snap.camerakit.internal.t83
    public final Object poll() {
        return this.a.b.poll();
    }

    @Override // com.snap.camerakit.internal.at0
    public final void a(long j) {
        if (xc1.b(j)) {
            vl3.b(this.a.k, j);
            this.a.J();
        }
    }
}
