package com.disney.wdpro.virtualqueue.core.router;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.virtualqueue.core.settings.VQSecretConfig;
import com.disney.wdpro.virtualqueue.couchbase.dto.configuration.VQConfigurationRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class VQTripsFeatureFlagImpl_Factory implements e<VQTripsFeatureFlagImpl> {
    private final j<a> appVersionUtilsProvider;
    private final j<VQConfigurationRepository> configRepositoryProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<VQSecretConfig> vqSecretConfigProvider;

    private VQTripsFeatureFlagImpl_Factory(j<VQConfigurationRepository> jVar, j<RemoteConfiguration> jVar2, j<a> jVar3, j<VQSecretConfig> jVar4) {
        this.configRepositoryProvider = jVar;
        this.remoteConfigurationProvider = jVar2;
        this.appVersionUtilsProvider = jVar3;
        this.vqSecretConfigProvider = jVar4;
    }

    public static VQTripsFeatureFlagImpl_Factory create(j<VQConfigurationRepository> jVar, j<RemoteConfiguration> jVar2, j<a> jVar3, j<VQSecretConfig> jVar4) {
        return new VQTripsFeatureFlagImpl_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static VQTripsFeatureFlagImpl newInstance(VQConfigurationRepository vQConfigurationRepository, RemoteConfiguration remoteConfiguration, a aVar, VQSecretConfig vQSecretConfig) {
        return new VQTripsFeatureFlagImpl(vQConfigurationRepository, remoteConfiguration, aVar, vQSecretConfig);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VQTripsFeatureFlagImpl m174get() {
        return newInstance((VQConfigurationRepository) this.configRepositoryProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (a) this.appVersionUtilsProvider.get(), (VQSecretConfig) this.vqSecretConfigProvider.get());
    }
}
