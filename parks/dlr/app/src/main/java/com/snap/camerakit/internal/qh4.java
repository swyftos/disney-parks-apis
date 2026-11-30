package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qh4 implements d03 {
    public final bd4 a;
    public final jf3 b;

    public qh4(bd4 bd4Var, jf3 jf3Var) {
        this.a = bd4Var;
        this.b = jf3Var;
    }

    @Override // com.snap.camerakit.internal.d03
    public final bd4 a() {
        return rf2.a(this);
    }

    @Override // com.snap.camerakit.internal.d03
    public final gc0 b() {
        return this.a.v0(new p54(this)).i(oi4.d, oi4.e, oi4.c);
    }
}
