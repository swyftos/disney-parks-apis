package com.snap.camerakit.internal;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ip4 implements ik3, gc0 {
    public final jz0 a;
    public final pq2 b;
    public gc0 c;
    public final AtomicReference d = new AtomicReference();
    public volatile long e;
    public boolean f;

    public ip4(jz0 jz0Var, pq2 pq2Var) {
        this.a = jz0Var;
        this.b = pq2Var;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        if (this.f) {
            return;
        }
        long j = this.e + 1;
        this.e = j;
        gc0 gc0Var = (gc0) this.d.get();
        if (gc0Var != null) {
            gc0Var.c();
        }
        try {
            Object objA = this.b.a(obj);
            Objects.requireNonNull(objA, "The ObservableSource supplied is null");
            qo2 qo2Var = (qo2) objA;
            jd4 jd4Var = new jd4(this, j, obj);
            if (a0.d1.a(this.d, gc0Var, jd4Var)) {
                qo2Var.d(jd4Var);
            }
        } catch (Throwable th) {
            lc4.a(th);
            this.c.c();
            d04.a(this.d);
            this.a.a(th);
        }
    }

    @Override // com.snap.camerakit.internal.ik3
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

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        this.c.c();
        d04.a(this.d);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Throwable th) {
        d04.a(this.d);
        this.a.a(th);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a() {
        if (this.f) {
            return;
        }
        this.f = true;
        gc0 gc0Var = (gc0) this.d.get();
        if (gc0Var != d04.DISPOSED) {
            jd4 jd4Var = (jd4) gc0Var;
            if (jd4Var != null) {
                jd4Var.b();
            }
            d04.a(this.d);
            this.a.a();
        }
    }
}
