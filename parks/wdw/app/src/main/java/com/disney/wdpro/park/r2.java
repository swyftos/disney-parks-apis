package com.disney.wdpro.park;

import android.content.Context;

/* JADX INFO: loaded from: classes22.dex */
public final class r2 implements jm0.e<oo.p> {
    private final jm0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final jm0.j<Context> contextProvider;
    private final jm0.j<oo.m> facilityRepositoryProvider;
    private final jm0.j<com.disney.wdpro.dash.couchbase.w> finderDBProvider;
    private final n1 module;

    private r2(n1 n1Var, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar, jm0.j<oo.m> jVar2, jm0.j<com.disney.wdpro.commons.utils.a> jVar3, jm0.j<Context> jVar4) {
        this.module = n1Var;
        this.finderDBProvider = jVar;
        this.facilityRepositoryProvider = jVar2;
        this.appVersionUtilsProvider = jVar3;
        this.contextProvider = jVar4;
    }

    public static r2 a(n1 n1Var, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar, jm0.j<oo.m> jVar2, jm0.j<com.disney.wdpro.commons.utils.a> jVar3, jm0.j<Context> jVar4) {
        return new r2(n1Var, jVar, jVar2, jVar3, jVar4);
    }

    public static oo.p c(n1 n1Var, com.disney.wdpro.dash.couchbase.w wVar, oo.m mVar, com.disney.wdpro.commons.utils.a aVar, Context context) {
        return (oo.p) jm0.i.e(n1Var.c0(wVar, mVar, aVar, context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public oo.p get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.w) this.finderDBProvider.get(), (oo.m) this.facilityRepositoryProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (Context) this.contextProvider.get());
    }
}
