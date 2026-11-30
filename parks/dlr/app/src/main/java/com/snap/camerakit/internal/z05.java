package com.snap.camerakit.internal;

import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class z05 implements p1 {
    public final p1 a;
    public final pq2 b;

    public z05(p1 p1Var, pq2 pq2Var) {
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
            Objects.requireNonNull(objA, "The mapper function returned a null value.");
            this.a.b(objA);
        } catch (Throwable th) {
            lc4.a(th);
            this.a.a(th);
        }
    }

    @Override // com.snap.camerakit.internal.p1
    public final void c(gc0 gc0Var) {
        this.a.c(gc0Var);
    }
}
