package com.go.disney.disneycruise.unity.di;

import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.disneyunchartedadventure.data.PlayRemoteConfigManager;
import com.go.disney.disneycruise.onboard.config.ConfigBaseProxy;
import com.go.disney.disneycruise.unity.api.onboard.avatar.remote.AvatarApiClient;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class UnityModule_ProvideAvatarApiClientFactory implements Factory<AvatarApiClient> {
    private final Provider<ConfigBaseProxy> configBaseProxyProvider;
    private final Provider<GuestData> guestDataProvider;
    private final UnityModule module;
    private final Provider<PlayRemoteConfigManager> onboardRemoteConfigManagerProvider;

    private UnityModule_ProvideAvatarApiClientFactory(UnityModule unityModule, Provider<GuestData> provider, Provider<ConfigBaseProxy> provider2, Provider<PlayRemoteConfigManager> provider3) {
        this.module = unityModule;
        this.guestDataProvider = provider;
        this.configBaseProxyProvider = provider2;
        this.onboardRemoteConfigManagerProvider = provider3;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AvatarApiClient m1702get() {
        return provideAvatarApiClient(this.module, (GuestData) this.guestDataProvider.get(), (ConfigBaseProxy) this.configBaseProxyProvider.get(), (PlayRemoteConfigManager) this.onboardRemoteConfigManagerProvider.get());
    }

    public static UnityModule_ProvideAvatarApiClientFactory create(UnityModule unityModule, Provider<GuestData> provider, Provider<ConfigBaseProxy> provider2, Provider<PlayRemoteConfigManager> provider3) {
        return new UnityModule_ProvideAvatarApiClientFactory(unityModule, provider, provider2, provider3);
    }

    public static AvatarApiClient provideAvatarApiClient(UnityModule unityModule, GuestData guestData, ConfigBaseProxy configBaseProxy, PlayRemoteConfigManager playRemoteConfigManager) {
        return (AvatarApiClient) Preconditions.checkNotNullFromProvides(unityModule.provideAvatarApiClient(guestData, configBaseProxy, playRemoteConfigManager));
    }
}
