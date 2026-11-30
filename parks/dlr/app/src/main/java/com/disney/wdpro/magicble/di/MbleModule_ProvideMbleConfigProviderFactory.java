package com.disney.wdpro.magicble.di;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.magicble.common.config.MbleConfigProvider;
import com.disney.wdpro.magicble.settings.LocationRegionsSecretConfig;
import com.disney.wdpro.magicble.settings.MbleSecretConfig;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
public final class MbleModule_ProvideMbleConfigProviderFactory implements e<MbleConfigProvider> {
    private final j<a> appVersionUtilsProvider;
    private final j<LocationRegionsSecretConfig> lsSectionConfigProvider;
    private final MbleModule module;
    private final j<n> parkAppConfigProvider;
    private final j<RemoteConfiguration> remoteConfigProvider;
    private final j<MbleSecretConfig> secretConfigProvider;

    private MbleModule_ProvideMbleConfigProviderFactory(MbleModule mbleModule, j<RemoteConfiguration> jVar, j<MbleSecretConfig> jVar2, j<LocationRegionsSecretConfig> jVar3, j<a> jVar4, j<n> jVar5) {
        this.module = mbleModule;
        this.remoteConfigProvider = jVar;
        this.secretConfigProvider = jVar2;
        this.lsSectionConfigProvider = jVar3;
        this.appVersionUtilsProvider = jVar4;
        this.parkAppConfigProvider = jVar5;
    }

    public static MbleModule_ProvideMbleConfigProviderFactory create(MbleModule mbleModule, j<RemoteConfiguration> jVar, j<MbleSecretConfig> jVar2, j<LocationRegionsSecretConfig> jVar3, j<a> jVar4, j<n> jVar5) {
        return new MbleModule_ProvideMbleConfigProviderFactory(mbleModule, jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static MbleConfigProvider provideMbleConfigProvider(MbleModule mbleModule, RemoteConfiguration remoteConfiguration, MbleSecretConfig mbleSecretConfig, LocationRegionsSecretConfig locationRegionsSecretConfig, a aVar, n nVar) {
        return (MbleConfigProvider) i.e(mbleModule.provideMbleConfigProvider(remoteConfiguration, mbleSecretConfig, locationRegionsSecretConfig, aVar, nVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MbleConfigProvider m23get() {
        return provideMbleConfigProvider(this.module, (RemoteConfiguration) this.remoteConfigProvider.get(), (MbleSecretConfig) this.secretConfigProvider.get(), (LocationRegionsSecretConfig) this.lsSectionConfigProvider.get(), (a) this.appVersionUtilsProvider.get(), (n) this.parkAppConfigProvider.get());
    }
}
