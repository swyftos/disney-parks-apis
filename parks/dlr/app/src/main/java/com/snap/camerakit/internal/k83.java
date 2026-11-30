package com.snap.camerakit.internal;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class k83 extends AtomicInteger implements gc0 {
    public final kg4 a;
    public final ik3 b;
    public Serializable c;
    public volatile boolean d;

    public k83(kg4 kg4Var, ik3 ik3Var) {
        this.a = kg4Var;
        this.b = ik3Var;
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        if (this.d) {
            return;
        }
        this.d = true;
        this.a.b(this);
        this.c = null;
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.d;
    }
}
