package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class z8 extends ec2 implements hx {
    public final /* synthetic */ LensesComponent.HttpHandler.Configuration b;
    public final /* synthetic */ bd4 c;
    public final /* synthetic */ k46 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z8(LensesComponent.HttpHandler.Configuration configuration, bd4 bd4Var, k46 k46Var) {
        super(1);
        this.b = configuration;
        this.c = bd4Var;
        this.d = k46Var;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        vc0.j((qy2) obj, "it");
        return new th0(this.b.getHttpHandler(), this.c, this.d, d30.a);
    }
}
