package com.snap.camerakit.internal;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class l91 extends AtomicInteger implements gc0, ik3 {
    public final j73 a;
    public final pq2 c;
    public gc0 e;
    public volatile boolean f;
    public final gu3 b = new gu3();
    public final nj1 d = new nj1();

    public l91(j73 j73Var, pq2 pq2Var) {
        this.a = j73Var;
        this.c = pq2Var;
        lazySet(1);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        try {
            Object objA = this.c.a(obj);
            Objects.requireNonNull(objA, "The mapper returned a null CompletableSource");
            kz4 kz4Var = (kz4) objA;
            getAndIncrement();
            nz0 nz0Var = new nz0(this);
            if (this.f || !this.d.a(nz0Var)) {
                return;
            }
            ((ep4) kz4Var).m(nz0Var);
        } catch (Throwable th) {
            lc4.a(th);
            this.e.c();
            a(th);
        }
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
        return this.e.o();
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        this.f = true;
        this.e.c();
        this.d.c();
        this.b.a();
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Throwable th) {
        if (this.b.e(th)) {
            this.f = true;
            this.e.c();
            this.d.c();
            this.b.c(this.a);
        }
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a() {
        if (decrementAndGet() == 0) {
            this.b.c(this.a);
        }
    }
}
