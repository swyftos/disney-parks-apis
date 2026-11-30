package com.snap.camerakit.internal;

import com.looksery.sdk.domain.LSCoreManagerOutputType;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class uw3 extends ec2 implements hc {
    public final /* synthetic */ gb2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uw3(gb2 gb2Var) {
        super(0);
        this.b = gb2Var;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        rm3 rm3Var = new rm3(this.b, LSCoreManagerOutputType.values());
        fu0.a.a("DefaultLensCore", "Created: " + rm3Var, new Object[0]);
        return rm3Var;
    }
}
