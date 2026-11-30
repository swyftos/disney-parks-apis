package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class s6 implements d03 {
    public final bd4 a;
    public final cs1 b;
    public final r8 c;

    public s6(bd4 bd4Var, cs1 cs1Var) {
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
        return this.a.i(new y96(this), oi4.e, oi4.c);
    }
}
