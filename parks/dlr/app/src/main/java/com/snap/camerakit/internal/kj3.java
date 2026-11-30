package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class kj3 extends ec2 implements hc {
    public final /* synthetic */ qk b;
    public final /* synthetic */ v72 c;
    public final /* synthetic */ zb3 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kj3(qk qkVar, v72 v72Var, zb3 zb3Var) {
        super(0);
        this.b = qkVar;
        this.c = v72Var;
        this.d = zb3Var;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        return new h61(this.b, this.c, this.d);
    }
}
