package com.launchdarkly.sdk.android;

import com.launchdarkly.sdk.LDContext;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
final class s extends jf0.c {
    private final mf0.i n;
    private final m0 o;
    private final o1 p;
    private final x1 q;
    private final n1.a r;

    s(jf0.c cVar, mf0.i iVar, m0 m0Var, o1 o1Var, x1 x1Var, n1.a aVar) {
        super(cVar);
        this.n = iVar;
        this.o = m0Var;
        this.p = o1Var;
        this.q = x1Var;
        this.r = aVar;
    }

    public static s m(jf0.c cVar, jf0.f fVar, LDContext lDContext, boolean z, Boolean bool) {
        s sVarO = o(cVar);
        return new s(new jf0.c(cVar.h(), cVar.e(), cVar.a(), cVar.b(), fVar, cVar.d(), cVar.j(), lDContext, cVar.g(), z, bool, cVar.i(), false), sVarO.p(), sVarO.q(), sVarO.s(), sVarO.t(), sVarO.r());
    }

    static s n(c1 c1Var, String str, String str2, n1.a aVar, m0 m0Var, LDContext lDContext, ff0.c cVar, o1 o1Var, gf0.e eVar, x1 x1Var) {
        boolean z = (o1Var == null || o1Var.u0()) ? false : true;
        jf0.c cVar2 = new jf0.c(str, eVar, cVar, c1Var, null, str2, c1Var.j(), lDContext, c1Var.h.a(new jf0.c(str, eVar, cVar, c1Var, null, str2, c1Var.j(), lDContext, null, z, null, c1Var.b, c1Var.l())), z, null, c1Var.b, c1Var.l());
        return new s(cVar2, !c1Var.a() ? new mf0.i(l0.a(cVar2)) : null, m0Var, o1Var, x1Var, aVar);
    }

    public static s o(jf0.c cVar) {
        return cVar instanceof s ? (s) cVar : new s(cVar, null, null, null, null, null);
    }

    private static <T> T u(T t) {
        if (t != null) {
            return t;
        }
        throw new IllegalStateException("Attempted to use an SDK component without the necessary dependencies from LDClient;  this should never happen unless an application has tried to construct the component directly outside of normal SDK usage");
    }

    public mf0.i p() {
        return this.n;
    }

    public m0 q() {
        return this.o;
    }

    public n1.a r() {
        return (n1.a) u(this.r);
    }

    public o1 s() {
        return (o1) u(this.p);
    }

    public x1 t() {
        return (x1) u(this.q);
    }
}
