package com.launchdarkly.sdk.android;

import com.launchdarkly.sdk.LDContext;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
final class s extends pe0.c {
    private final se0.i n;
    private final m0 o;
    private final o1 p;
    private final x1 q;
    private final n1.a r;

    s(pe0.c cVar, se0.i iVar, m0 m0Var, o1 o1Var, x1 x1Var, n1.a aVar) {
        super(cVar);
        this.n = iVar;
        this.o = m0Var;
        this.p = o1Var;
        this.q = x1Var;
        this.r = aVar;
    }

    public static s m(pe0.c cVar, pe0.f fVar, LDContext lDContext, boolean z, Boolean bool) {
        s sVarO = o(cVar);
        return new s(new pe0.c(cVar.h(), cVar.e(), cVar.a(), cVar.b(), fVar, cVar.d(), cVar.j(), lDContext, cVar.g(), z, bool, cVar.i(), false), sVarO.p(), sVarO.q(), sVarO.s(), sVarO.t(), sVarO.r());
    }

    static s n(c1 c1Var, String str, String str2, n1.a aVar, m0 m0Var, LDContext lDContext, le0.c cVar, o1 o1Var, me0.e eVar, x1 x1Var) {
        boolean z = (o1Var == null || o1Var.w0()) ? false : true;
        pe0.c cVar2 = new pe0.c(str, eVar, cVar, c1Var, null, str2, c1Var.j(), lDContext, c1Var.h.a(new pe0.c(str, eVar, cVar, c1Var, null, str2, c1Var.j(), lDContext, null, z, null, c1Var.b, c1Var.l())), z, null, c1Var.b, c1Var.l());
        return new s(cVar2, !c1Var.a() ? new se0.i(l0.a(cVar2)) : null, m0Var, o1Var, x1Var, aVar);
    }

    public static s o(pe0.c cVar) {
        return cVar instanceof s ? (s) cVar : new s(cVar, null, null, null, null, null);
    }

    private static <T> T u(T t) {
        if (t != null) {
            return t;
        }
        throw new IllegalStateException("Attempted to use an SDK component without the necessary dependencies from LDClient;  this should never happen unless an application has tried to construct the component directly outside of normal SDK usage");
    }

    public se0.i p() {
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
