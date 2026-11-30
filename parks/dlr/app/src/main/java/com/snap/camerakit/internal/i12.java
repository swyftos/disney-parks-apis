package com.snap.camerakit.internal;

import com.looksery.sdk.LSCoreManagerWrapper;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class i12 extends ec2 implements hx {
    public final /* synthetic */ gb2 b;
    public final /* synthetic */ ec2 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public i12(gb2 gb2Var, hx hxVar) {
        super(1);
        this.b = gb2Var;
        this.c = (ec2) hxVar;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.snap.camerakit.internal.ec2, com.snap.camerakit.internal.hx] */
    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        LSCoreManagerWrapper lSCoreManagerWrapper = (LSCoreManagerWrapper) obj;
        vc0.j(lSCoreManagerWrapper, "$this$null");
        if (!this.b.i) {
            this.c.a(lSCoreManagerWrapper);
        }
        return u92.a;
    }
}
