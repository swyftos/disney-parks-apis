package com.disney.wdpro.profile_ui.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.service.business.UserApiClient;
import com.disney.wdpro.service.business.UserApiClientImpl;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class ProfileUIModule_ProvideUserApiClientFactory implements Factory<UserApiClient> {
    private final ProfileUIModule module;
    private final Provider<ProxyFactory> proxyFactoryProvider;
    private final Provider<UserApiClientImpl> userApiClientProvider;

    public ProfileUIModule_ProvideUserApiClientFactory(ProfileUIModule profileUIModule, Provider<ProxyFactory> provider, Provider<UserApiClientImpl> provider2) {
        this.module = profileUIModule;
        this.proxyFactoryProvider = provider;
        this.userApiClientProvider = provider2;
    }

    @Override // javax.inject.Provider
    public UserApiClient get() {
        return provideUserApiClient(this.module, this.proxyFactoryProvider.get(), this.userApiClientProvider.get());
    }

    public static ProfileUIModule_ProvideUserApiClientFactory create(ProfileUIModule profileUIModule, Provider<ProxyFactory> provider, Provider<UserApiClientImpl> provider2) {
        return new ProfileUIModule_ProvideUserApiClientFactory(profileUIModule, provider, provider2);
    }

    public static UserApiClient provideUserApiClient(ProfileUIModule profileUIModule, ProxyFactory proxyFactory, UserApiClientImpl userApiClientImpl) {
        return (UserApiClient) Preconditions.checkNotNullFromProvides(profileUIModule.provideUserApiClient(proxyFactory, userApiClientImpl));
    }
}
