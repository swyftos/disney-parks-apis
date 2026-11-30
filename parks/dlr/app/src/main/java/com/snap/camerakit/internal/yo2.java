package com.snap.camerakit.internal;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class yo2 extends AtomicLong implements p1, ku3, at0 {
    public final ku3 a;
    public final pq2 b;
    public final AtomicReference c = new AtomicReference();
    public gc0 d;

    public yo2(ku3 ku3Var, pq2 pq2Var) {
        this.a = ku3Var;
        this.b = pq2Var;
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Object obj) {
        this.a.a(obj);
    }

    @Override // com.snap.camerakit.internal.p1
    public final void b(Object obj) {
        try {
            Object objA = this.b.a(obj);
            Objects.requireNonNull(objA, "the mapper returned a null Publisher");
            mx3 mx3Var = (mx3) objA;
            if (this.c.get() != xc1.CANCELLED) {
                mx3Var.b(this);
            }
        } catch (Throwable th) {
            lc4.a(th);
            this.a.a(th);
        }
    }

    @Override // com.snap.camerakit.internal.p1
    public final void c(gc0 gc0Var) {
        this.d = gc0Var;
        this.a.d(this);
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void d(at0 at0Var) {
        xc1.a(this.c, this, at0Var);
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a() {
        this.a.a();
    }

    @Override // com.snap.camerakit.internal.p1
    public final void a(Throwable th) {
        this.a.a(th);
    }

    @Override // com.snap.camerakit.internal.at0
    public final void a(long j) {
        xc1.a(this.c, this, j);
    }

    @Override // com.snap.camerakit.internal.at0
    public final void b() {
        this.d.c();
        xc1.a(this.c);
    }
}
