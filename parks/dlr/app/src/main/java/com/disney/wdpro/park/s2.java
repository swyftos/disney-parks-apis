package com.disney.wdpro.park;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class s2 implements tk0.e<yn.o> {
    private final tk0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final tk0.j<Context> contextProvider;
    private final tk0.j<yn.l> facilityRepositoryProvider;
    private final tk0.j<com.disney.wdpro.dash.couchbase.w> finderDBProvider;
    private final n1 module;

    private s2(n1 n1Var, tk0.j<com.disney.wdpro.dash.couchbase.w> jVar, tk0.j<yn.l> jVar2, tk0.j<com.disney.wdpro.commons.utils.a> jVar3, tk0.j<Context> jVar4) {
        this.module = n1Var;
        this.finderDBProvider = jVar;
        this.facilityRepositoryProvider = jVar2;
        this.appVersionUtilsProvider = jVar3;
        this.contextProvider = jVar4;
    }

    public static s2 a(n1 n1Var, tk0.j<com.disney.wdpro.dash.couchbase.w> jVar, tk0.j<yn.l> jVar2, tk0.j<com.disney.wdpro.commons.utils.a> jVar3, tk0.j<Context> jVar4) {
        return new s2(n1Var, jVar, jVar2, jVar3, jVar4);
    }

    public static yn.o c(n1 n1Var, com.disney.wdpro.dash.couchbase.w wVar, yn.l lVar, com.disney.wdpro.commons.utils.a aVar, Context context) {
        return (yn.o) tk0.i.e(n1Var.d0(wVar, lVar, aVar, context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public yn.o get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.w) this.finderDBProvider.get(), (yn.l) this.facilityRepositoryProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (Context) this.contextProvider.get());
    }
}
