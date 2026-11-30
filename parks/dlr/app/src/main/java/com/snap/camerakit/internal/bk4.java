package com.snap.camerakit.internal;

import com.looksery.sdk.LSCoreManagerWrapper;
import com.looksery.sdk.touch.TouchEvent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class bk4 extends ec2 implements hx {
    public final /* synthetic */ TouchEvent b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bk4(TouchEvent touchEvent) {
        super(1);
        this.b = touchEvent;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        LSCoreManagerWrapper lSCoreManagerWrapper = (LSCoreManagerWrapper) obj;
        vc0.j(lSCoreManagerWrapper, "$this$post");
        lSCoreManagerWrapper.processTouch(this.b);
        return u92.a;
    }
}
