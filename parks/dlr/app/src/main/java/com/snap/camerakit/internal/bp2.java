package com.snap.camerakit.internal;

import com.looksery.sdk.LSCoreManagerWrapper;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class bp2 extends ec2 implements hx {
    public final /* synthetic */ au3 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bp2(au3 au3Var) {
        super(1);
        this.b = au3Var;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        LSCoreManagerWrapper lSCoreManagerWrapper = (LSCoreManagerWrapper) obj;
        vc0.j(lSCoreManagerWrapper, "$this$postAndAddToDispose");
        fu0.a.a("DefaultPersistenceProcessor", "setPersistenceListener, persistenceListener: [" + this.b.c + ']', new Object[0]);
        lSCoreManagerWrapper.setPersistenceListener(this.b.c);
        return u92.a;
    }
}
