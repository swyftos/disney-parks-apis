package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class lc3 extends AtomicBoolean implements gc0 {
    public final ik3 a;
    public final in3 b;

    public lc3(ik3 ik3Var, in3 in3Var) {
        this.a = ik3Var;
        this.b = in3Var;
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        if (compareAndSet(false, true)) {
            this.b.z0(this);
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return get();
    }
}
