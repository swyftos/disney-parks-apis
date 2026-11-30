package com.snap.camerakit.internal;

import com.looksery.sdk.LSCoreManagerWrapper;
import com.looksery.sdk.domain.UriResponse;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class te3 extends ec2 implements hx {
    public final /* synthetic */ ja2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public te3(ja2 ja2Var) {
        super(1);
        this.b = ja2Var;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        LSCoreManagerWrapper lSCoreManagerWrapper = (LSCoreManagerWrapper) obj;
        vc0.j(lSCoreManagerWrapper, "$this$postAndAddToDispose");
        String str = this.b.e().a;
        ja2 ja2Var = this.b;
        lSCoreManagerWrapper.provideUriResponse(str, new UriResponse(ja2Var.g(), ja2Var.c(), ja2Var.f(), ja2Var.b(), ja2Var.a(), ja2Var.d()));
        return u92.a;
    }
}
