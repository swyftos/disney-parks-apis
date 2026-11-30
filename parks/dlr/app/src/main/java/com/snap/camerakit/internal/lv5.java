package com.snap.camerakit.internal;

import com.looksery.sdk.LSCoreManagerWrapper;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class lv5 extends ec2 implements hx {
    public final /* synthetic */ c70 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lv5(c70 c70Var) {
        super(1);
        this.b = c70Var;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        LSCoreManagerWrapper lSCoreManagerWrapper = (LSCoreManagerWrapper) obj;
        vc0.j(lSCoreManagerWrapper, "$this$postAndAddToDispose");
        fu0.a.a("DefaultRemoteAssetsProcessor", "setRemoteAssetsListener: [" + this.b + ']', new Object[0]);
        lSCoreManagerWrapper.setRemoteAssetsListener(this.b);
        return u92.a;
    }
}
