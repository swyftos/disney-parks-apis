package com.snap.camerakit.internal;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class n84 extends AtomicReference implements ik3, k41, gc0 {
    public final ik3 a;
    public final pq2 b;

    public n84(ik3 ik3Var, pq2 pq2Var) {
        this.a = ik3Var;
        this.b = pq2Var;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        this.a.a(obj);
    }

    @Override // com.snap.camerakit.internal.k41
    public final void b(Object obj) {
        try {
            Object objA = this.b.a(obj);
            Objects.requireNonNull(objA, "The mapper returned a null Publisher");
            qo2 qo2Var = (qo2) objA;
            if (d04.a((gc0) get())) {
                return;
            }
            qo2Var.d(this);
        } catch (Throwable th) {
            lc4.a(th);
            this.a.a(th);
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        d04.a((AtomicReference) this);
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return d04.a((gc0) get());
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Throwable th) {
        this.a.a(th);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void c(gc0 gc0Var) {
        d04.a((AtomicReference) this, gc0Var);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a() {
        this.a.a();
    }
}
