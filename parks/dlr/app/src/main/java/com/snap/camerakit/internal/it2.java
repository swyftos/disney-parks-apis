package com.snap.camerakit.internal;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class it2 extends ec2 implements hc {
    public final /* synthetic */ er1 b;
    public final /* synthetic */ qo1 c;
    public final /* synthetic */ wx2 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public it2(er1 er1Var, qo1 qo1Var, wx2 wx2Var) {
        super(0);
        this.b = er1Var;
        this.c = qo1Var;
        this.d = wx2Var;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        ah1 ah1Var = this.b.b;
        vc0.d(ah1Var);
        return ah1Var.a(this.d.h.d, (List) this.c.d.getValue());
    }
}
