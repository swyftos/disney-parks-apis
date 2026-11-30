package com.snap.camerakit.internal;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class q01 extends AtomicReference implements p1, gc0 {
    public final p1 a;
    public final pq2 b;

    public q01(p1 p1Var, pq2 pq2Var) {
        this.a = p1Var;
        this.b = pq2Var;
    }

    @Override // com.snap.camerakit.internal.p1
    public final void a(Throwable th) {
        this.a.a(th);
    }

    @Override // com.snap.camerakit.internal.p1
    public final void b(Object obj) {
        try {
            Object objA = this.b.a(obj);
            Objects.requireNonNull(objA, "The single returned by the mapper is null");
            dl1 dl1Var = (dl1) objA;
            if (d04.a((gc0) get())) {
                return;
            }
            dl1Var.d(new sq0(this, this.a));
        } catch (Throwable th) {
            lc4.a(th);
            this.a.a(th);
        }
    }

    @Override // com.snap.camerakit.internal.p1
    public final void c(gc0 gc0Var) {
        if (d04.c(this, gc0Var)) {
            this.a.c(this);
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return d04.a((gc0) get());
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        d04.a((AtomicReference) this);
    }
}
