package com.disney.wdpro.dash.dash_secure;

import android.content.Context;
import java.util.Optional;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class i implements tk0.e<g> {
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<Optional<Set<com.disney.wdpro.dash.couchbase.n>>> collectionChangeListenersProvider;
    private final tk0.j<Context> contextProvider;
    private final tk0.j<com.disney.wdpro.dash.couchbase.j> couchBaseEnvironmentProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<DashSecureConfig> dashSecureConfigProvider;
    private final tk0.j<com.disney.wdpro.dash.couchbase.m> databaseManagerProvider;
    private final tk0.j<com.disney.wdpro.commons.i18n.a> disneyLocaleProvider;
    private final tk0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;
    private final tk0.j<f0> sessionProvider;
    private final tk0.j<com.disney.wdpro.commons.x> timeProvider;

    private i(tk0.j<Context> jVar, tk0.j<com.disney.wdpro.analytics.o> jVar2, tk0.j<com.disney.wdpro.dash.couchbase.j> jVar3, tk0.j<com.disney.wdpro.commons.i18n.a> jVar4, tk0.j<DashSecureConfig> jVar5, tk0.j<com.disney.wdpro.dash.couchbase.m> jVar6, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar7, tk0.j<com.disney.wdpro.commons.n> jVar8, tk0.j<Optional<Set<com.disney.wdpro.dash.couchbase.n>>> jVar9, tk0.j<f0> jVar10, tk0.j<com.disney.wdpro.commons.x> jVar11) {
        this.contextProvider = jVar;
        this.crashHelperProvider = jVar2;
        this.couchBaseEnvironmentProvider = jVar3;
        this.disneyLocaleProvider = jVar4;
        this.dashSecureConfigProvider = jVar5;
        this.databaseManagerProvider = jVar6;
        this.authenticationManagerProvider = jVar7;
        this.parkAppConfigurationProvider = jVar8;
        this.collectionChangeListenersProvider = jVar9;
        this.sessionProvider = jVar10;
        this.timeProvider = jVar11;
    }

    public static i a(tk0.j<Context> jVar, tk0.j<com.disney.wdpro.analytics.o> jVar2, tk0.j<com.disney.wdpro.dash.couchbase.j> jVar3, tk0.j<com.disney.wdpro.commons.i18n.a> jVar4, tk0.j<DashSecureConfig> jVar5, tk0.j<com.disney.wdpro.dash.couchbase.m> jVar6, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar7, tk0.j<com.disney.wdpro.commons.n> jVar8, tk0.j<Optional<Set<com.disney.wdpro.dash.couchbase.n>>> jVar9, tk0.j<f0> jVar10, tk0.j<com.disney.wdpro.commons.x> jVar11) {
        return new i(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static g c(Context context, com.disney.wdpro.analytics.o oVar, com.disney.wdpro.dash.couchbase.j jVar, com.disney.wdpro.commons.i18n.a aVar, DashSecureConfig dashSecureConfig, com.disney.wdpro.dash.couchbase.m mVar, com.disney.wdpro.httpclient.authentication.f fVar, com.disney.wdpro.commons.n nVar, Optional<Set<com.disney.wdpro.dash.couchbase.n>> optional, f0 f0Var, com.disney.wdpro.commons.x xVar) {
        return new g(context, oVar, jVar, aVar, dashSecureConfig, mVar, fVar, nVar, optional, f0Var, xVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g get() {
        return c((Context) this.contextProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (com.disney.wdpro.dash.couchbase.j) this.couchBaseEnvironmentProvider.get(), (com.disney.wdpro.commons.i18n.a) this.disneyLocaleProvider.get(), (DashSecureConfig) this.dashSecureConfigProvider.get(), (com.disney.wdpro.dash.couchbase.m) this.databaseManagerProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get(), (Optional) this.collectionChangeListenersProvider.get(), (f0) this.sessionProvider.get(), (com.disney.wdpro.commons.x) this.timeProvider.get());
    }
}
