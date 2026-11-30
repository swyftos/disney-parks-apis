package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class cv0 implements f72 {
    public final /* synthetic */ oa0 a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ hc c;
    public final /* synthetic */ hx d;
    public final /* synthetic */ sv0 e;

    public cv0(oa0 oa0Var, gb2 gb2Var, Object obj, hc hcVar, hx hxVar, sv0 sv0Var) {
        this.a = oa0Var;
        this.b = obj;
        this.c = hcVar;
        this.d = hxVar;
        this.e = sv0Var;
    }

    @Override // com.snap.camerakit.internal.f72
    public final Object get() {
        return this.a.b(this.b, this.c, this.d).f(new ok0(this.b, this.e));
    }
}
