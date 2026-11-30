package com.disney.wdpro.park;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class o implements tk0.e<n> {
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<Context> contextProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<yn.i> experienceRepositoryProvider;
    private final tk0.j<com.disney.wdpro.park.finder.b> finderConfigurationProvider;
    private final tk0.j<com.disney.wdpro.dash.couchbase.w> finderDBProvider;
    private final tk0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;

    private o(tk0.j<Context> jVar, tk0.j<com.disney.wdpro.park.finder.b> jVar2, tk0.j<com.disney.wdpro.commons.n> jVar3, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar4, tk0.j<yn.i> jVar5, tk0.j<com.disney.wdpro.analytics.o> jVar6, tk0.j<com.disney.wdpro.dash.couchbase.w> jVar7) {
        this.contextProvider = jVar;
        this.finderConfigurationProvider = jVar2;
        this.parkAppConfigurationProvider = jVar3;
        this.authenticationManagerProvider = jVar4;
        this.experienceRepositoryProvider = jVar5;
        this.crashHelperProvider = jVar6;
        this.finderDBProvider = jVar7;
    }

    public static o a(tk0.j<Context> jVar, tk0.j<com.disney.wdpro.park.finder.b> jVar2, tk0.j<com.disney.wdpro.commons.n> jVar3, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar4, tk0.j<yn.i> jVar5, tk0.j<com.disney.wdpro.analytics.o> jVar6, tk0.j<com.disney.wdpro.dash.couchbase.w> jVar7) {
        return new o(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static n c(Context context, com.disney.wdpro.park.finder.b bVar, com.disney.wdpro.commons.n nVar, com.disney.wdpro.httpclient.authentication.f fVar, yn.i iVar, com.disney.wdpro.analytics.o oVar, com.disney.wdpro.dash.couchbase.w wVar) {
        return new n(context, bVar, nVar, fVar, iVar, oVar, wVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public n get() {
        return c((Context) this.contextProvider.get(), (com.disney.wdpro.park.finder.b) this.finderConfigurationProvider.get(), (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (yn.i) this.experienceRepositoryProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (com.disney.wdpro.dash.couchbase.w) this.finderDBProvider.get());
    }
}
