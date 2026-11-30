package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class p43 implements d03 {
    public final bd4 a;
    public final bd4 b;
    public final cs1 c;
    public final r8 d;

    public p43(bd4 bd4Var, bd4 bd4Var2, cs1 cs1Var) {
        a aVar = a.a;
        this.a = bd4Var;
        this.b = bd4Var2;
        this.c = cs1Var;
        this.d = aVar;
    }

    @Override // com.snap.camerakit.internal.d03
    public final bd4 a() {
        return rf2.a(this);
    }

    @Override // com.snap.camerakit.internal.d03
    public final gc0 b() {
        return this.a.v0(new hk2(this)).i(new qu2(this), oi4.e, oi4.c);
    }
}
