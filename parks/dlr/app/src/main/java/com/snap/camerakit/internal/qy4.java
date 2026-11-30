package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qy4 extends ec2 implements hx {
    public final /* synthetic */ zh0 b;
    public final /* synthetic */ lk c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qy4(zh0 zh0Var, lk lkVar) {
        super(1);
        this.b = zh0Var;
        this.c = lkVar;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        return ((Boolean) obj).booleanValue() ? new un0(new k8(this.b, this.c)) : wb5.a;
    }
}
