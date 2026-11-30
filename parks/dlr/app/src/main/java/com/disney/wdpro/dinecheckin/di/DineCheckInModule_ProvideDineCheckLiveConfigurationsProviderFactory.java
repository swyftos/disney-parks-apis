package com.disney.wdpro.dinecheckin.di;

import com.disney.wdpro.dinecheckin.DineCheckInConfiguration;
import com.disney.wdpro.dinecheckin.common.config.DineCheckInLiveConfigurations;
import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyRepository;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DineCheckInModule_ProvideDineCheckLiveConfigurationsProviderFactory implements tk0.e<DineCheckInLiveConfigurations> {
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<DineCheckInConfiguration> dineCheckInConfigurationProvider;
    private final j<DineCheckInCopyRepository> dineCheckInRepositoryProvider;
    private final DineCheckInModule module;

    private DineCheckInModule_ProvideDineCheckLiveConfigurationsProviderFactory(DineCheckInModule dineCheckInModule, j<DineCheckInCopyRepository> jVar, j<com.disney.wdpro.commons.utils.a> jVar2, j<DineCheckInConfiguration> jVar3) {
        this.module = dineCheckInModule;
        this.dineCheckInRepositoryProvider = jVar;
        this.appVersionUtilsProvider = jVar2;
        this.dineCheckInConfigurationProvider = jVar3;
    }

    public static DineCheckInModule_ProvideDineCheckLiveConfigurationsProviderFactory create(DineCheckInModule dineCheckInModule, j<DineCheckInCopyRepository> jVar, j<com.disney.wdpro.commons.utils.a> jVar2, j<DineCheckInConfiguration> jVar3) {
        return new DineCheckInModule_ProvideDineCheckLiveConfigurationsProviderFactory(dineCheckInModule, jVar, jVar2, jVar3);
    }

    public static DineCheckInLiveConfigurations provideDineCheckLiveConfigurationsProvider(DineCheckInModule dineCheckInModule, DineCheckInCopyRepository dineCheckInCopyRepository, com.disney.wdpro.commons.utils.a aVar, DineCheckInConfiguration dineCheckInConfiguration) {
        return (DineCheckInLiveConfigurations) i.e(dineCheckInModule.provideDineCheckLiveConfigurationsProvider(dineCheckInCopyRepository, aVar, dineCheckInConfiguration));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DineCheckInLiveConfigurations m104get() {
        return provideDineCheckLiveConfigurationsProvider(this.module, (DineCheckInCopyRepository) this.dineCheckInRepositoryProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (DineCheckInConfiguration) this.dineCheckInConfigurationProvider.get());
    }
}
