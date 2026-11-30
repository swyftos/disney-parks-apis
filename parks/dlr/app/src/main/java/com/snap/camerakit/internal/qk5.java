package com.snap.camerakit.internal;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qk5 implements ik3, gc0 {
    public static final pa5 g = new pa5(null);
    public final j73 a;
    public final pq2 b;
    public final gu3 c = new gu3();
    public final AtomicReference d = new AtomicReference();
    public volatile boolean e;
    public gc0 f;

    public qk5(j73 j73Var, pq2 pq2Var) {
        this.a = j73Var;
        this.b = pq2Var;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        pa5 pa5Var;
        try {
            Object objA = this.b.a(obj);
            Objects.requireNonNull(objA, "The mapper returned a null CompletableSource");
            kz4 kz4Var = (kz4) objA;
            pa5 pa5Var2 = new pa5(this);
            do {
                pa5Var = (pa5) this.d.get();
                if (pa5Var == g) {
                    return;
                }
            } while (!a0.d1.a(this.d, pa5Var, pa5Var2));
            if (pa5Var != null) {
                d04.a(pa5Var);
            }
            ((ep4) kz4Var).m(pa5Var2);
        } catch (Throwable th) {
            lc4.a(th);
            this.f.c();
            a(th);
        }
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void c(gc0 gc0Var) {
        if (d04.a(this.f, gc0Var)) {
            this.f = gc0Var;
            this.a.c(this);
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.d.get() == g;
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        this.f.c();
        AtomicReference atomicReference = this.d;
        pa5 pa5Var = g;
        pa5 pa5Var2 = (pa5) atomicReference.getAndSet(pa5Var);
        if (pa5Var2 != null && pa5Var2 != pa5Var) {
            d04.a(pa5Var2);
        }
        this.c.a();
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Throwable th) {
        if (this.c.e(th)) {
            AtomicReference atomicReference = this.d;
            pa5 pa5Var = g;
            pa5 pa5Var2 = (pa5) atomicReference.getAndSet(pa5Var);
            if (pa5Var2 != null && pa5Var2 != pa5Var) {
                d04.a(pa5Var2);
            }
            this.c.c(this.a);
        }
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a() {
        this.e = true;
        if (this.d.get() == null) {
            this.c.c(this.a);
        }
    }
}
