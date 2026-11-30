package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hj5 implements ik3, gc0 {
    public final jz0 a;
    public final long b;
    public final TimeUnit c;
    public final ms1 d;
    public gc0 e;
    public h95 f;
    public volatile long g;
    public boolean h;

    public hj5(jz0 jz0Var, long j, TimeUnit timeUnit, ms1 ms1Var) {
        this.a = jz0Var;
        this.b = j;
        this.c = timeUnit;
        this.d = ms1Var;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        if (this.h) {
            return;
        }
        long j = this.g + 1;
        this.g = j;
        h95 h95Var = this.f;
        if (h95Var != null) {
            d04.a((AtomicReference) h95Var);
        }
        h95 h95Var2 = new h95(obj, j, this);
        this.f = h95Var2;
        d04.a((AtomicReference) h95Var2, this.d.b(h95Var2, this.b, this.c));
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void c(gc0 gc0Var) {
        if (d04.a(this.e, gc0Var)) {
            this.e = gc0Var;
            this.a.c(this);
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.d.o();
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        this.e.c();
        this.d.c();
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Throwable th) {
        if (this.h) {
            ud0.g(th);
            return;
        }
        h95 h95Var = this.f;
        if (h95Var != null) {
            d04.a((AtomicReference) h95Var);
        }
        this.h = true;
        this.a.a(th);
        this.d.c();
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a() {
        if (this.h) {
            return;
        }
        this.h = true;
        h95 h95Var = this.f;
        if (h95Var != null) {
            d04.a((AtomicReference) h95Var);
        }
        if (h95Var != null) {
            h95Var.run();
        }
        this.a.a();
        this.d.c();
    }
}
