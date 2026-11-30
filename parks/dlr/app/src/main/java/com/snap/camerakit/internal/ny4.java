package com.snap.camerakit.internal;

import com.looksery.sdk.LSCoreManagerWrapper;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ny4 extends ec2 implements hx {
    public final /* synthetic */ hs5 b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ny4(hs5 hs5Var, float f, float f2) {
        super(1);
        this.b = hs5Var;
        this.c = f;
        this.d = f2;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        LSCoreManagerWrapper lSCoreManagerWrapper = (LSCoreManagerWrapper) obj;
        vc0.j(lSCoreManagerWrapper, "$this$post");
        lSCoreManagerWrapper.processPinchGesture(1, this.b.d, this.c, this.d);
        return u92.a;
    }
}
