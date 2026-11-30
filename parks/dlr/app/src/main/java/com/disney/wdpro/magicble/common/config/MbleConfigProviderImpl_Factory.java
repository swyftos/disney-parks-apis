package com.disney.wdpro.magicble.common.config;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.magicble.settings.LocationRegionsSecretConfig;
import com.disney.wdpro.magicble.settings.MbleSecretConfig;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
public final class MbleConfigProviderImpl_Factory implements e<MbleConfigProviderImpl> {
    private final j<a> appVersionUtilsProvider;
    private final j<LocationRegionsSecretConfig> locationServicesSecretSettingsProvider;
    private final j<n> parkAppIdentifierProvider;
    private final j<RemoteConfiguration> remoteConfigProvider;
    private final j<MbleSecretConfig> secretSettingsProvider;

    private MbleConfigProviderImpl_Factory(j<RemoteConfiguration> jVar, j<MbleSecretConfig> jVar2, j<LocationRegionsSecretConfig> jVar3, j<a> jVar4, j<n> jVar5) {
        this.remoteConfigProvider = jVar;
        this.secretSettingsProvider = jVar2;
        this.locationServicesSecretSettingsProvider = jVar3;
        this.appVersionUtilsProvider = jVar4;
        this.parkAppIdentifierProvider = jVar5;
    }

    public static MbleConfigProviderImpl_Factory create(j<RemoteConfiguration> jVar, j<MbleSecretConfig> jVar2, j<LocationRegionsSecretConfig> jVar3, j<a> jVar4, j<n> jVar5) {
        return new MbleConfigProviderImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static MbleConfigProviderImpl newInstance(RemoteConfiguration remoteConfiguration, MbleSecretConfig mbleSecretConfig, LocationRegionsSecretConfig locationRegionsSecretConfig, a aVar, n nVar) {
        return new MbleConfigProviderImpl(remoteConfiguration, mbleSecretConfig, locationRegionsSecretConfig, aVar, nVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MbleConfigProviderImpl m17get() {
        return newInstance((RemoteConfiguration) this.remoteConfigProvider.get(), (MbleSecretConfig) this.secretSettingsProvider.get(), (LocationRegionsSecretConfig) this.locationServicesSecretSettingsProvider.get(), (a) this.appVersionUtilsProvider.get(), (n) this.parkAppIdentifierProvider.get());
    }
}
