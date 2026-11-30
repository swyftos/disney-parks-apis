package com.disney.wdpro.commons.config;

import android.content.Context;
import kotlinx.coroutines.l0;
import oo.q;
import oo.x;

/* JADX INFO: loaded from: classes35.dex */
public final class LiveConfigurations_Factory implements jm0.e<LiveConfigurations> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final jm0.j<CacheTTlConfigUtil> cacheTTlConfigUtilProvider;
    private final jm0.j<Context> contextProvider;
    private final jm0.j<oo.g> dashboardRepositoryProvider;
    private final jm0.j<oo.j> experienceRepositoryProvider;
    private final jm0.j<q> finderConfigurationRepositoryProvider;
    private final jm0.j<x> glueTextRepositoryProvider;
    private final jm0.j<l0> ioDispatcherProvider;
    private final jm0.j<RemoteConfiguration> remoteConfigurationProvider;

    private LiveConfigurations_Factory(jm0.j<oo.j> jVar, jm0.j<q> jVar2, jm0.j<x> jVar3, jm0.j<oo.g> jVar4, jm0.j<com.disney.wdpro.commons.utils.a> jVar5, jm0.j<CacheTTlConfigUtil> jVar6, jm0.j<com.disney.wdpro.analytics.k> jVar7, jm0.j<Context> jVar8, jm0.j<l0> jVar9, jm0.j<RemoteConfiguration> jVar10) {
        this.experienceRepositoryProvider = jVar;
        this.finderConfigurationRepositoryProvider = jVar2;
        this.glueTextRepositoryProvider = jVar3;
        this.dashboardRepositoryProvider = jVar4;
        this.appVersionUtilsProvider = jVar5;
        this.cacheTTlConfigUtilProvider = jVar6;
        this.analyticsHelperProvider = jVar7;
        this.contextProvider = jVar8;
        this.ioDispatcherProvider = jVar9;
        this.remoteConfigurationProvider = jVar10;
    }

    public static LiveConfigurations_Factory create(jm0.j<oo.j> jVar, jm0.j<q> jVar2, jm0.j<x> jVar3, jm0.j<oo.g> jVar4, jm0.j<com.disney.wdpro.commons.utils.a> jVar5, jm0.j<CacheTTlConfigUtil> jVar6, jm0.j<com.disney.wdpro.analytics.k> jVar7, jm0.j<Context> jVar8, jm0.j<l0> jVar9, jm0.j<RemoteConfiguration> jVar10) {
        return new LiveConfigurations_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static LiveConfigurations newInstance(oo.j jVar, q qVar, x xVar, oo.g gVar, com.disney.wdpro.commons.utils.a aVar, CacheTTlConfigUtil cacheTTlConfigUtil, com.disney.wdpro.analytics.k kVar, Context context, l0 l0Var, RemoteConfiguration remoteConfiguration) {
        return new LiveConfigurations(jVar, qVar, xVar, gVar, aVar, cacheTTlConfigUtil, kVar, context, l0Var, remoteConfiguration);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LiveConfigurations m99get() {
        return newInstance((oo.j) this.experienceRepositoryProvider.get(), (q) this.finderConfigurationRepositoryProvider.get(), (x) this.glueTextRepositoryProvider.get(), (oo.g) this.dashboardRepositoryProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (CacheTTlConfigUtil) this.cacheTTlConfigUtilProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get(), (Context) this.contextProvider.get(), (l0) this.ioDispatcherProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get());
    }
}
