package com.snap.camerakit.internal;

import com.looksery.sdk.LSCoreManagerWrapper;
import com.looksery.sdk.listener.MetricsListener;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class a26 extends ec2 implements hx {
    public static final a26 b = new a26();

    public a26() {
        super(1);
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        LSCoreManagerWrapper lSCoreManagerWrapper = (LSCoreManagerWrapper) obj;
        vc0.j(lSCoreManagerWrapper, "$this$postAndAddToDispose");
        lSCoreManagerWrapper.setMetricsListener((MetricsListener) null);
        return u92.a;
    }
}
