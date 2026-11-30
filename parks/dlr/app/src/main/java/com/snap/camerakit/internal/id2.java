package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class id2 extends t32 {
    public final AtomicIntegerFieldUpdater a;

    public id2(AtomicIntegerFieldUpdater atomicIntegerFieldUpdater) {
        this.a = atomicIntegerFieldUpdater;
    }

    @Override // com.snap.camerakit.internal.t32
    public final boolean a(vx2 vx2Var) {
        return this.a.compareAndSet(vx2Var, 0, -1);
    }

    @Override // com.snap.camerakit.internal.t32
    public final void b(vx2 vx2Var) {
        this.a.set(vx2Var, 0);
    }
}
