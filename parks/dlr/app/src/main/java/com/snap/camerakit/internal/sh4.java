package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class sh4 extends ec2 implements hc {
    public final /* synthetic */ rr4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sh4(rr4 rr4Var) {
        super(0);
        this.b = rr4Var;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        r54 r54Var = new r54(this.b.a);
        fu0.a.a("DefaultLensCore", "Created: " + r54Var, new Object[0]);
        return r54Var;
    }
}
