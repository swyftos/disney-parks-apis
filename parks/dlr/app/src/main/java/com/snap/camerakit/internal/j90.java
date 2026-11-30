package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class j90 implements d03 {
    public final /* synthetic */ bd4 a;
    public final /* synthetic */ a5 b;
    public final /* synthetic */ cs1 c;
    public final /* synthetic */ r8 d;

    public j90(bd4 bd4Var, a5 a5Var, cs1 cs1Var, r8 r8Var) {
        this.a = bd4Var;
        this.b = a5Var;
        this.c = cs1Var;
        this.d = r8Var;
    }

    @Override // com.snap.camerakit.internal.d03
    public final bd4 a() {
        return rf2.a(this);
    }

    @Override // com.snap.camerakit.internal.d03
    public final gc0 b() {
        return this.a.v0(new vx1(this.b)).i(new y72(this.c, this.d), oi4.e, oi4.c);
    }
}
