package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class h40 extends ec2 implements hx {
    public final /* synthetic */ m53 b;
    public final /* synthetic */ a5 c;
    public final /* synthetic */ gs5 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h40(m53 m53Var, a5 a5Var, gs5 gs5Var) {
        super(1);
        this.b = m53Var;
        this.c = a5Var;
        this.d = gs5Var;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        vc0.j((qy2) obj, "it");
        return new jc3(this.b, this.c, this.d, ec6.a);
    }
}
