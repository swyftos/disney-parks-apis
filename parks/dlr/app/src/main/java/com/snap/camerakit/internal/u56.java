package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class u56 implements d03 {
    public final yd1 a;

    public u56(u26 u26Var, bd4 bd4Var, bd4 bd4Var2) {
        this.a = new z02(new vr3(new bw5(u26Var), new pm0(bd4Var), new pm0(bd4Var2)));
    }

    @Override // com.snap.camerakit.internal.d03
    public final bd4 a() {
        bd4 bd4Var = (bd4) ((j70) this.a.get()).d.getValue();
        vc0.j(bd4Var, "<this>");
        return bd4Var.v0(ep2.a);
    }

    @Override // com.snap.camerakit.internal.d03
    public final gc0 b() {
        return a().i(oi4.d, oi4.e, oi4.c);
    }
}
