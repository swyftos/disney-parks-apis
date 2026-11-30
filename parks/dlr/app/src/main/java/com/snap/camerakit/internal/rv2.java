package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class rv2 extends ec2 implements hx {
    public static final rv2 b = new rv2();

    public rv2() {
        super(1);
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        n7 n7Var = (n7) obj;
        vc0.j(n7Var, "asset");
        return String.valueOf(n7Var.a.hashCode());
    }
}
