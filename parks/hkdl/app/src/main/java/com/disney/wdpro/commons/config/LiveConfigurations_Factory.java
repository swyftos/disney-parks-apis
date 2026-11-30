package com.disney.wdpro.commons.config;

import android.content.Context;
import js.q;
import js.x;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class LiveConfigurations_Factory implements dl0.e<LiveConfigurations> {
    private final dl0.j<qm.j> analyticsHelperProvider;
    private final dl0.j<bp.a> appVersionUtilsProvider;
    private final dl0.j<CacheTTlConfigUtil> cacheTTlConfigUtilProvider;
    private final dl0.j<Context> contextProvider;
    private final dl0.j<js.f> dashboardRepositoryProvider;
    private final dl0.j<js.j> experienceRepositoryProvider;
    private final dl0.j<q> finderConfigurationRepositoryProvider;
    private final dl0.j<x> glueTextRepositoryProvider;
    private final dl0.j<l0> ioDispatcherProvider;
    private final dl0.j<RemoteConfiguration> remoteConfigurationProvider;

    private LiveConfigurations_Factory(dl0.j<js.j> jVar, dl0.j<q> jVar2, dl0.j<x> jVar3, dl0.j<js.f> jVar4, dl0.j<bp.a> jVar5, dl0.j<CacheTTlConfigUtil> jVar6, dl0.j<qm.j> jVar7, dl0.j<Context> jVar8, dl0.j<l0> jVar9, dl0.j<RemoteConfiguration> jVar10) {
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

    public static LiveConfigurations_Factory create(dl0.j<js.j> jVar, dl0.j<q> jVar2, dl0.j<x> jVar3, dl0.j<js.f> jVar4, dl0.j<bp.a> jVar5, dl0.j<CacheTTlConfigUtil> jVar6, dl0.j<qm.j> jVar7, dl0.j<Context> jVar8, dl0.j<l0> jVar9, dl0.j<RemoteConfiguration> jVar10) {
        return new LiveConfigurations_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static LiveConfigurations newInstance(js.j jVar, q qVar, x xVar, js.f fVar, bp.a aVar, CacheTTlConfigUtil cacheTTlConfigUtil, qm.j jVar2, Context context, l0 l0Var, RemoteConfiguration remoteConfiguration) {
        return new LiveConfigurations(jVar, qVar, xVar, fVar, aVar, cacheTTlConfigUtil, jVar2, context, l0Var, remoteConfiguration);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LiveConfigurations m239get() {
        return newInstance((js.j) this.experienceRepositoryProvider.get(), (q) this.finderConfigurationRepositoryProvider.get(), (x) this.glueTextRepositoryProvider.get(), (js.f) this.dashboardRepositoryProvider.get(), (bp.a) this.appVersionUtilsProvider.get(), (CacheTTlConfigUtil) this.cacheTTlConfigUtilProvider.get(), (qm.j) this.analyticsHelperProvider.get(), (Context) this.contextProvider.get(), (l0) this.ioDispatcherProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get());
    }
}
