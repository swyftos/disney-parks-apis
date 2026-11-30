package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class l22 extends ec2 implements hc {
    public final /* synthetic */ yd1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l22(yd1 yd1Var) {
        super(0);
        this.b = yd1Var;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        Object obj = this.b.get();
        vc0.i(obj, "cameraUseCase.get()");
        return (op3) obj;
    }
}
