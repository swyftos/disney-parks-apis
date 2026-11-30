package com.snap.camerakit.internal;

import com.looksery.sdk.LSCoreManagerWrapper;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wc3 extends ec2 implements hx {
    public final /* synthetic */ gy3 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wc3(gy3 gy3Var) {
        super(1);
        this.b = gy3Var;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        vc0.j((LSCoreManagerWrapper) obj, "$this$postAndAddToDispose");
        gy3.b(this.b);
        return u92.a;
    }
}
