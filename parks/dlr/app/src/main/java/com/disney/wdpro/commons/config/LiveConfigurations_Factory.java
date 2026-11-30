package com.disney.wdpro.commons.config;

import android.content.Context;
import kotlinx.coroutines.l0;
import yn.w;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class LiveConfigurations_Factory implements tk0.e<LiveConfigurations> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final tk0.j<CacheTTlConfigUtil> cacheTTlConfigUtilProvider;
    private final tk0.j<Context> contextProvider;
    private final tk0.j<yn.f> dashboardRepositoryProvider;
    private final tk0.j<yn.i> experienceRepositoryProvider;
    private final tk0.j<yn.p> finderConfigurationRepositoryProvider;
    private final tk0.j<w> glueTextRepositoryProvider;
    private final tk0.j<l0> ioDispatcherProvider;
    private final tk0.j<RemoteConfiguration> remoteConfigurationProvider;

    private LiveConfigurations_Factory(tk0.j<yn.i> jVar, tk0.j<yn.p> jVar2, tk0.j<w> jVar3, tk0.j<yn.f> jVar4, tk0.j<com.disney.wdpro.commons.utils.a> jVar5, tk0.j<CacheTTlConfigUtil> jVar6, tk0.j<com.disney.wdpro.analytics.k> jVar7, tk0.j<Context> jVar8, tk0.j<l0> jVar9, tk0.j<RemoteConfiguration> jVar10) {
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

    public static LiveConfigurations_Factory create(tk0.j<yn.i> jVar, tk0.j<yn.p> jVar2, tk0.j<w> jVar3, tk0.j<yn.f> jVar4, tk0.j<com.disney.wdpro.commons.utils.a> jVar5, tk0.j<CacheTTlConfigUtil> jVar6, tk0.j<com.disney.wdpro.analytics.k> jVar7, tk0.j<Context> jVar8, tk0.j<l0> jVar9, tk0.j<RemoteConfiguration> jVar10) {
        return new LiveConfigurations_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static LiveConfigurations newInstance(yn.i iVar, yn.p pVar, w wVar, yn.f fVar, com.disney.wdpro.commons.utils.a aVar, CacheTTlConfigUtil cacheTTlConfigUtil, com.disney.wdpro.analytics.k kVar, Context context, l0 l0Var, RemoteConfiguration remoteConfiguration) {
        return new LiveConfigurations(iVar, pVar, wVar, fVar, aVar, cacheTTlConfigUtil, kVar, context, l0Var, remoteConfiguration);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LiveConfigurations m63get() {
        return newInstance((yn.i) this.experienceRepositoryProvider.get(), (yn.p) this.finderConfigurationRepositoryProvider.get(), (w) this.glueTextRepositoryProvider.get(), (yn.f) this.dashboardRepositoryProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (CacheTTlConfigUtil) this.cacheTTlConfigUtilProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get(), (Context) this.contextProvider.get(), (l0) this.ioDispatcherProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get());
    }
}
