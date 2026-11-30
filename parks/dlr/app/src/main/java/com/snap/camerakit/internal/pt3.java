package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class pt3 extends AtomicBoolean implements gc0 {
    public final p1 a;
    public final s44 b;

    public pt3(p1 p1Var, s44 s44Var) {
        this.a = p1Var;
        this.b = s44Var;
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        if (compareAndSet(false, true)) {
            this.b.E(this);
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return get();
    }
}
