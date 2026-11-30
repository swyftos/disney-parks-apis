package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class uu1 extends AtomicLong implements at0 {
    public final ku3 a;
    public final al1 b;
    public long c;

    public uu1(ku3 ku3Var, al1 al1Var) {
        this.a = ku3Var;
        this.b = al1Var;
    }

    @Override // com.snap.camerakit.internal.at0
    public final void a(long j) {
        if (xc1.b(j)) {
            vl3.c(this, j);
            this.b.J();
        }
    }

    @Override // com.snap.camerakit.internal.at0
    public final void b() {
        if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
            this.b.I(this);
            this.b.J();
        }
    }
}
