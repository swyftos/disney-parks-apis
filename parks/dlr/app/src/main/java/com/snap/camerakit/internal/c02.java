package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class c02 implements d03 {
    public final /* synthetic */ wj3 a;
    public final /* synthetic */ cs1 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;
    public final /* synthetic */ r8 f;

    public c02(wj3 wj3Var, cs1 cs1Var, String str, String str2, String str3, r8 r8Var) {
        this.a = wj3Var;
        this.b = cs1Var;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = r8Var;
    }

    @Override // com.snap.camerakit.internal.d03
    public final bd4 a() {
        return rf2.a(this);
    }

    @Override // com.snap.camerakit.internal.d03
    public final gc0 b() {
        return this.a.g(new fa2(this.b, this.c, this.d, this.e, this.f), oi4.e);
    }
}
