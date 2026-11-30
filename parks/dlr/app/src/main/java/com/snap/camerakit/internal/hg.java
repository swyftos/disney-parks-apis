package com.snap.camerakit.internal;

import com.looksery.sdk.LSCoreManagerWrapper;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hg extends ec2 implements hx {
    public final /* synthetic */ e10 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hg(e10 e10Var) {
        super(1);
        this.b = e10Var;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        LSCoreManagerWrapper lSCoreManagerWrapper = (LSCoreManagerWrapper) obj;
        vc0.j(lSCoreManagerWrapper, "$this$postAndAddToDispose");
        f6 f6Var = new f6(this.b);
        fu0.a.a("DefaultHintProcessor", "setHintsListener, hintListener: [" + f6Var + ']', new Object[0]);
        lSCoreManagerWrapper.setHintsListener(f6Var);
        return u92.a;
    }
}
