package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xe5 extends ec2 implements hx {
    public final /* synthetic */ tb0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xe5(tb0 tb0Var) {
        super(1);
        this.b = tb0Var;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        String str = (String) obj;
        vc0.j(str, "it");
        return Boolean.valueOf(str.equals(this.b.a));
    }
}
