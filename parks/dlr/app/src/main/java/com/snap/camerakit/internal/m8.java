package com.snap.camerakit.internal;

import com.looksery.sdk.LSCoreManagerWrapper;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class m8 extends ec2 implements hx {
    public final /* synthetic */ oj5 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m8(oj5 oj5Var) {
        super(1);
        this.b = oj5Var;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        LSCoreManagerWrapper lSCoreManagerWrapper = (LSCoreManagerWrapper) obj;
        vc0.j(lSCoreManagerWrapper, "$this$postAndAddToDispose");
        fu0.a.a("EventListenerProfiler", "set MetricsListener", new Object[0]);
        lSCoreManagerWrapper.setMetricsListener(new ub6(this.b));
        return u92.a;
    }
}
