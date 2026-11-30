package com.disney.wdpro.dlr.di;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class l5 implements tk0.e<yn.f> {
    private final tk0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<com.disney.wdpro.dash.couchbase.m> dbManagerProvider;
    private final j5 module;

    private l5(j5 j5Var, tk0.j<com.disney.wdpro.dash.couchbase.m> jVar, tk0.j<com.disney.wdpro.commons.utils.a> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3) {
        this.module = j5Var;
        this.dbManagerProvider = jVar;
        this.appVersionUtilsProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
    }

    public static l5 a(j5 j5Var, tk0.j<com.disney.wdpro.dash.couchbase.m> jVar, tk0.j<com.disney.wdpro.commons.utils.a> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3) {
        return new l5(j5Var, jVar, jVar2, jVar3);
    }

    public static yn.f c(j5 j5Var, com.disney.wdpro.dash.couchbase.m mVar, com.disney.wdpro.commons.utils.a aVar, com.disney.wdpro.httpclient.authentication.f fVar) {
        return (yn.f) tk0.i.e(j5Var.b(mVar, aVar, fVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public yn.f get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.m) this.dbManagerProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
    }
}
