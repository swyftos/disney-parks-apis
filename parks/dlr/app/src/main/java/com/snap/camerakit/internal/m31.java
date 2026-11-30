package com.snap.camerakit.internal;

import com.looksery.sdk.domain.LSCoreManagerOutputType;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class m31 extends ec2 implements hc {
    public final /* synthetic */ gb2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m31(gb2 gb2Var) {
        super(0);
        this.b = gb2Var;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        st0 st0Var = new st0(this.b, LSCoreManagerOutputType.values(), new int[2]);
        fu0.a.a("DefaultLensCore", "Created: " + st0Var, new Object[0]);
        return st0Var;
    }
}
