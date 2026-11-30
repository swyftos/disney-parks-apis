package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ee0 extends ec2 implements hx {
    public final /* synthetic */ yd1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ee0(yd1 yd1Var) {
        super(1);
        this.b = yd1Var;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        b56 b56Var = (b56) obj;
        vc0.j(b56Var, "lensRepository");
        m42 m42Var = (m42) ((i70) this.b.get()).y.get();
        vc0.j(m42Var, "transformer");
        return new e54(b56Var, m42Var);
    }
}
