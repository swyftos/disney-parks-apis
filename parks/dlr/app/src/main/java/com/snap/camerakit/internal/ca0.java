package com.snap.camerakit.internal;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ca0 implements f72 {
    public final /* synthetic */ gb2 a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ we c;
    public final /* synthetic */ hc d;
    public final /* synthetic */ hx e;
    public final /* synthetic */ sv0 f;

    public ca0(gb2 gb2Var, Object obj, we weVar, hc hcVar, hx hxVar, sv0 sv0Var) {
        this.a = gb2Var;
        this.b = obj;
        this.c = weVar;
        this.d = hcVar;
        this.e = hxVar;
        this.f = sv0Var;
    }

    @Override // com.snap.camerakit.internal.f72
    public final Object get() {
        long jA = gb2.a(this.a);
        List list = (List) this.b;
        fu0.a.a("DefaultFilterApplicator", "Requesting uris for " + list, new Object[0]);
        return wj3.k(new fi2(list, this.f)).f(new oc3(list, this.f)).q(new hp(this.a, jA)).f(new wz(this.c, jA, this.b, this.d, this.e));
    }
}
