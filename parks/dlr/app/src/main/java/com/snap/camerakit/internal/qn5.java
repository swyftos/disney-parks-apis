package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qn5 implements d03 {
    public final /* synthetic */ bd4 a;
    public final /* synthetic */ cs1 b;
    public final /* synthetic */ r8 c;

    public qn5(bd4 bd4Var, cs1 cs1Var, r8 r8Var) {
        this.a = bd4Var;
        this.b = cs1Var;
        this.c = r8Var;
    }

    @Override // com.snap.camerakit.internal.d03
    public final bd4 a() {
        return rf2.a(this);
    }

    @Override // com.snap.camerakit.internal.d03
    public final gc0 b() {
        return this.a.v0(mo.a).i(new dz(this.b, this.c), oi4.e, oi4.c);
    }
}
