package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public enum bd0 implements so1 {
    INSTANCE;

    @Override // com.snap.camerakit.internal.me1
    public final int a(int i) {
        return 2;
    }

    @Override // com.snap.camerakit.internal.at0
    public final void b() {
    }

    @Override // com.snap.camerakit.internal.t83
    public final void clear() {
    }

    @Override // com.snap.camerakit.internal.t83
    public final boolean isEmpty() {
        return true;
    }

    @Override // com.snap.camerakit.internal.t83
    public final boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // com.snap.camerakit.internal.t83
    public final Object poll() {
        return null;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "EmptySubscription";
    }

    @Override // com.snap.camerakit.internal.at0
    public final void a(long j) {
        xc1.b(j);
    }
}
