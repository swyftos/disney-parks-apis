package com.snap.camerakit.internal;

import com.looksery.sdk.LSCoreManagerWrapper;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hx3 extends ec2 implements hx {
    public final /* synthetic */ sv0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hx3(sv0 sv0Var) {
        super(1);
        this.b = sv0Var;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        LSCoreManagerWrapper lSCoreManagerWrapper = (LSCoreManagerWrapper) obj;
        vc0.j(lSCoreManagerWrapper, "$this$postAndAddToDispose");
        dn3 dn3Var = new dn3(this.b);
        fu0.a.a("DefaultFilterApplicator", "setLensLifecycleListener, lensLifecycleLister: [" + dn3Var + ']', new Object[0]);
        lSCoreManagerWrapper.setLensLifecycleListener(dn3Var);
        return u92.a;
    }
}
