package com.snap.camerakit.internal;

import com.looksery.sdk.LSCoreManagerWrapper;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class o72 extends ec2 implements hx {
    public final /* synthetic */ l76 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o72(l76 l76Var) {
        super(1);
        this.b = l76Var;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        LSCoreManagerWrapper lSCoreManagerWrapper = (LSCoreManagerWrapper) obj;
        vc0.j(lSCoreManagerWrapper, "$this$postAndAddToDispose");
        lSCoreManagerWrapper.setClientInterfaceListener(this.b.g);
        return u92.a;
    }
}
