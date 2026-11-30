package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class rx5 extends ec2 implements hc {
    public final /* synthetic */ l76 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rx5(l76 l76Var) {
        super(0);
        this.b = l76Var;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        l76 l76Var = this.b;
        mn5 mn5Var = new mn5(l76Var.a, l76Var);
        fu0.a.a("DefaultLensCore", "Created: " + mn5Var, new Object[0]);
        return mn5Var;
    }
}
