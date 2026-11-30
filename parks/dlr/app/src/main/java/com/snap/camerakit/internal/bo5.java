package com.snap.camerakit.internal;

import com.looksery.sdk.LSCoreManagerWrapper;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class bo5 extends ec2 implements hx {
    public static final bo5 b = new bo5();

    public bo5() {
        super(1);
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        vc0.j((LSCoreManagerWrapper) obj, "$this$postAndAddToDispose");
        fu0.a.a("DefaultTracker", "New raw TrackingData subscription", new Object[0]);
        return u92.a;
    }
}
