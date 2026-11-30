package com.snap.camerakit.internal;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class d15 extends AtomicLong implements at0, gc0 {
    public final u1 a;
    public final pi0 b;
    public Serializable c;
    public final AtomicLong d = new AtomicLong();
    public boolean e;
    public boolean f;

    public d15(u1 u1Var, pi0 pi0Var) {
        this.a = u1Var;
        this.b = pi0Var;
    }

    @Override // com.snap.camerakit.internal.at0
    public final void a(long j) {
        if (!xc1.b(j) || vl3.c(this, j) == Long.MIN_VALUE) {
            return;
        }
        vl3.b(this.d, j);
        this.a.k();
        this.a.a.b(this);
    }

    @Override // com.snap.camerakit.internal.at0
    public final void b() {
        c();
    }

    public final void c(long j) {
        long j2;
        long j3;
        do {
            j2 = get();
            if (j2 == Long.MIN_VALUE || j2 == LongCompanionObject.MAX_VALUE) {
                return;
            }
            j3 = j2 - j;
            if (j3 < 0) {
                ud0.g(new IllegalStateException(jx.a("More produced than requested: ", j3)));
                j3 = 0;
            }
        } while (!compareAndSet(j2, j3));
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return get() == Long.MIN_VALUE;
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
            this.a.b(this);
            this.a.k();
            this.c = null;
        }
    }
}
