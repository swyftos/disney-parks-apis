package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class yw2 extends y22 {
    public static final hy0 d = new hy0("RxNewThreadScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx3.newthread-priority", 5).intValue())));
    public final hy0 c = d;

    @Override // com.snap.camerakit.internal.y22
    public final ms1 k() {
        return new s63(this.c);
    }
}
