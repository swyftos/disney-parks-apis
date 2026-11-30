package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class pa2 implements d03 {
    public final bd4 a;
    public final cs1 b;
    public final r8 c;

    public pa2(bd4 bd4Var, cs1 cs1Var) {
        a aVar = a.a;
        this.a = bd4Var;
        this.b = cs1Var;
        this.c = aVar;
    }

    @Override // com.snap.camerakit.internal.d03
    public final bd4 a() {
        return rf2.a(this);
    }

    @Override // com.snap.camerakit.internal.d03
    public final gc0 b() {
        return this.a.v0(new n02(this)).i(oi4.d, oi4.e, oi4.c);
    }
}
