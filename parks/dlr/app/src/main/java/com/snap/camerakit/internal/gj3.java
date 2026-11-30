package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class gj3 extends ec2 implements hc {
    public final /* synthetic */ at3 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gj3(at3 at3Var) {
        super(0);
        this.b = at3Var;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        at3 at3Var = this.b;
        x53 x53Var = at3Var.d;
        f83 f83Var = new f83(at3Var);
        int i = ae2.a;
        return new vj5(x53Var.o(f83Var, i, i)).t0();
    }
}
