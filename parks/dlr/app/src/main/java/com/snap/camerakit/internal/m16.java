package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public enum m16 implements lp {
    INSTANCE,
    NEVER;

    @Override // com.snap.camerakit.internal.me1
    public final int a(int i) {
        return 2;
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
    }

    @Override // com.snap.camerakit.internal.t83
    public final void clear() {
    }

    @Override // com.snap.camerakit.internal.t83
    public final boolean isEmpty() {
        return true;
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this == INSTANCE;
    }

    @Override // com.snap.camerakit.internal.t83
    public final boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // com.snap.camerakit.internal.t83
    public final Object poll() {
        return null;
    }
}
