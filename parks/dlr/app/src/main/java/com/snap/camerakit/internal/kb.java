package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class kb extends ec2 implements hx {
    public final /* synthetic */ r36 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kb(r36 r36Var) {
        super(1);
        this.b = r36Var;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        String str = (String) obj;
        vc0.j(str, "it");
        return Boolean.valueOf(!str.equals(this.b.a.a));
    }
}
