package com.disney.wdpro.dash.dash_secure;

import android.content.Context;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import java.util.Optional;
import java.util.Set;

/* JADX INFO: loaded from: classes35.dex */
public final class i implements jm0.e<g> {
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<Optional<Set<com.disney.wdpro.dash.couchbase.n>>> collectionChangeListenersProvider;
    private final jm0.j<Context> contextProvider;
    private final jm0.j<com.disney.wdpro.dash.couchbase.j> couchBaseEnvironmentProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<DashSecureConfig> dashSecureConfigProvider;
    private final jm0.j<com.disney.wdpro.dash.couchbase.m> databaseManagerProvider;
    private final jm0.j<com.disney.wdpro.commons.i18n.a> disneyLocaleProvider;
    private final jm0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;
    private final jm0.j<f0> sessionProvider;
    private final jm0.j<com.disney.wdpro.commons.x> timeProvider;

    private i(jm0.j<Context> jVar, jm0.j<com.disney.wdpro.analytics.o> jVar2, jm0.j<com.disney.wdpro.dash.couchbase.j> jVar3, jm0.j<com.disney.wdpro.commons.i18n.a> jVar4, jm0.j<DashSecureConfig> jVar5, jm0.j<com.disney.wdpro.dash.couchbase.m> jVar6, jm0.j<AuthenticationManager> jVar7, jm0.j<com.disney.wdpro.commons.n> jVar8, jm0.j<Optional<Set<com.disney.wdpro.dash.couchbase.n>>> jVar9, jm0.j<f0> jVar10, jm0.j<com.disney.wdpro.commons.x> jVar11) {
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

    public static i a(jm0.j<Context> jVar, jm0.j<com.disney.wdpro.analytics.o> jVar2, jm0.j<com.disney.wdpro.dash.couchbase.j> jVar3, jm0.j<com.disney.wdpro.commons.i18n.a> jVar4, jm0.j<DashSecureConfig> jVar5, jm0.j<com.disney.wdpro.dash.couchbase.m> jVar6, jm0.j<AuthenticationManager> jVar7, jm0.j<com.disney.wdpro.commons.n> jVar8, jm0.j<Optional<Set<com.disney.wdpro.dash.couchbase.n>>> jVar9, jm0.j<f0> jVar10, jm0.j<com.disney.wdpro.commons.x> jVar11) {
        return new i(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static g c(Context context, com.disney.wdpro.analytics.o oVar, com.disney.wdpro.dash.couchbase.j jVar, com.disney.wdpro.commons.i18n.a aVar, DashSecureConfig dashSecureConfig, com.disney.wdpro.dash.couchbase.m mVar, AuthenticationManager authenticationManager, com.disney.wdpro.commons.n nVar, Optional<Set<com.disney.wdpro.dash.couchbase.n>> optional, f0 f0Var, com.disney.wdpro.commons.x xVar) {
        return new g(context, oVar, jVar, aVar, dashSecureConfig, mVar, authenticationManager, nVar, optional, f0Var, xVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g get() {
        return c((Context) this.contextProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (com.disney.wdpro.dash.couchbase.j) this.couchBaseEnvironmentProvider.get(), (com.disney.wdpro.commons.i18n.a) this.disneyLocaleProvider.get(), (DashSecureConfig) this.dashSecureConfigProvider.get(), (com.disney.wdpro.dash.couchbase.m) this.databaseManagerProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get(), (Optional) this.collectionChangeListenersProvider.get(), (f0) this.sessionProvider.get(), (com.disney.wdpro.commons.x) this.timeProvider.get());
    }
}
