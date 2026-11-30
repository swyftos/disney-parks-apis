package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class cw2 extends AtomicLong implements at0 {
    public final ku3 a;
    public final x53 b;
    public long c;

    public cw2(ku3 ku3Var, x53 x53Var) {
        this.a = ku3Var;
        this.b = x53Var;
    }

    @Override // com.snap.camerakit.internal.at0
    public final void a(long j) {
        if (xc1.b(j)) {
            long jC = vl3.c(this, j);
            if (jC == Long.MIN_VALUE || jC == LongCompanionObject.MAX_VALUE) {
                return;
            }
            this.b.K();
        }
    }

    @Override // com.snap.camerakit.internal.at0
    public final void b() {
        if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
            this.b.I(this);
        }
    }
}
