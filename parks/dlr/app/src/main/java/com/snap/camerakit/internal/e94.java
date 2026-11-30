package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class e94 implements f72 {
    public final /* synthetic */ ho3 a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ hc c;
    public final /* synthetic */ hx d;
    public final /* synthetic */ sv0 e;

    public e94(ho3 ho3Var, gb2 gb2Var, Object obj, hc hcVar, hx hxVar, sv0 sv0Var) {
        this.a = ho3Var;
        this.b = obj;
        this.c = hcVar;
        this.d = hxVar;
        this.e = sv0Var;
    }

    @Override // com.snap.camerakit.internal.f72
    public final Object get() {
        return this.a.b(this.b, this.c, this.d).f(new my3(this.b, this.e));
    }
}
