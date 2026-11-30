package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ct0 implements pq2 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ qy2 b;
    public final /* synthetic */ fn1 c;
    public final /* synthetic */ tb0 d;
    public final /* synthetic */ String e;

    public ct0(boolean z, qy2 qy2Var, fn1 fn1Var, tb0 tb0Var, String str) {
        this.a = z;
        this.b = qy2Var;
        this.c = fn1Var;
        this.d = tb0Var;
        this.e = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        gp0 gp0Var = (gp0) obj;
        vc0.j(gp0Var, "lensToApply");
        wj3 wj3VarA = this.a ? tu3.a(this.b.h().e()) : wj3.m(u92.a);
        ou5 ou5VarW0 = ((bd4) this.c.d.a(gp0Var)).w0(new tn(this.d, this.b, this.c));
        return bd4.x(ou5VarW0 instanceof q25 ? ((q25) ou5VarW0).a() : new b50(ou5VarW0), wj3VarA.f(new iy(this.b, gp0Var)).z(new ri0(this.c, this.e)));
    }
}
