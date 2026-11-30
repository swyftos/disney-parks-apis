package com.disney.wdpro.park.linking;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class f0 implements tk0.e<e0> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final tk0.j<g0> searchEntitlementApiProvider;

    private f0(tk0.j<Context> jVar, tk0.j<com.disney.wdpro.commons.utils.l> jVar2, tk0.j<g0> jVar3) {
        this.contextProvider = jVar;
        this.glueTextUtilProvider = jVar2;
        this.searchEntitlementApiProvider = jVar3;
    }

    public static f0 a(tk0.j<Context> jVar, tk0.j<com.disney.wdpro.commons.utils.l> jVar2, tk0.j<g0> jVar3) {
        return new f0(jVar, jVar2, jVar3);
    }

    public static e0 c(Context context, com.disney.wdpro.commons.utils.l lVar, g0 g0Var) {
        return new e0(context, lVar, g0Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e0 get() {
        return c((Context) this.contextProvider.get(), (com.disney.wdpro.commons.utils.l) this.glueTextUtilProvider.get(), (g0) this.searchEntitlementApiProvider.get());
    }
}
