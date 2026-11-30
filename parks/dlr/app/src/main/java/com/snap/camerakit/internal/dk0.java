package com.snap.camerakit.internal;

import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class dk0 implements k41, gc0 {
    public final k41 a;
    public final pq2 b;
    public gc0 c;

    public dk0(k41 k41Var, pq2 pq2Var) {
        this.a = k41Var;
        this.b = pq2Var;
    }

    @Override // com.snap.camerakit.internal.k41
    public final void a(Throwable th) {
        this.a.a(th);
    }

    @Override // com.snap.camerakit.internal.k41
    public final void b(Object obj) {
        try {
            Object objA = this.b.a(obj);
            Objects.requireNonNull(objA, "The mapper returned a null item");
            this.a.b(objA);
        } catch (Throwable th) {
            lc4.a(th);
            this.a.a(th);
        }
    }

    @Override // com.snap.camerakit.internal.k41
    public final void c(gc0 gc0Var) {
        if (d04.a(this.c, gc0Var)) {
            this.c = gc0Var;
            this.a.c(this);
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.c.o();
    }

    @Override // com.snap.camerakit.internal.k41
    public final void a() {
        this.a.a();
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        gc0 gc0Var = this.c;
        this.c = d04.DISPOSED;
        gc0Var.c();
    }
}
