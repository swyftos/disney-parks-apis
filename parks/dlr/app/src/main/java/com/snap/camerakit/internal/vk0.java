package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class vk0 implements f72 {
    public final /* synthetic */ q00 a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ hc c;
    public final /* synthetic */ hx d;
    public final /* synthetic */ sv0 e;

    public vk0(q00 q00Var, gb2 gb2Var, Object obj, hc hcVar, hx hxVar, sv0 sv0Var) {
        this.a = q00Var;
        this.b = obj;
        this.c = hcVar;
        this.d = hxVar;
        this.e = sv0Var;
    }

    @Override // com.snap.camerakit.internal.f72
    public final Object get() {
        return this.a.b(this.b, this.c, this.d).f(new xa0(this.b, this.e));
    }
}
