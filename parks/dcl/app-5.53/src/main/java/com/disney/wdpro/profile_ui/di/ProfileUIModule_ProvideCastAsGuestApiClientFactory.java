package com.disney.wdpro.profile_ui.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.service.business.CastAsGuestApiClient;
import com.disney.wdpro.service.business.CastAsGuestApiClientImpl;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class ProfileUIModule_ProvideCastAsGuestApiClientFactory implements Factory<CastAsGuestApiClient> {
    private final Provider<CastAsGuestApiClientImpl> castAsGuestApiClientProvider;
    private final ProfileUIModule module;
    private final Provider<ProxyFactory> proxyFactoryProvider;

    public ProfileUIModule_ProvideCastAsGuestApiClientFactory(ProfileUIModule profileUIModule, Provider<ProxyFactory> provider, Provider<CastAsGuestApiClientImpl> provider2) {
        this.module = profileUIModule;
        this.proxyFactoryProvider = provider;
        this.castAsGuestApiClientProvider = provider2;
    }

    @Override // javax.inject.Provider
    public CastAsGuestApiClient get() {
        return provideCastAsGuestApiClient(this.module, this.proxyFactoryProvider.get(), this.castAsGuestApiClientProvider.get());
    }

    public static ProfileUIModule_ProvideCastAsGuestApiClientFactory create(ProfileUIModule profileUIModule, Provider<ProxyFactory> provider, Provider<CastAsGuestApiClientImpl> provider2) {
        return new ProfileUIModule_ProvideCastAsGuestApiClientFactory(profileUIModule, provider, provider2);
    }

    public static CastAsGuestApiClient provideCastAsGuestApiClient(ProfileUIModule profileUIModule, ProxyFactory proxyFactory, CastAsGuestApiClientImpl castAsGuestApiClientImpl) {
        return (CastAsGuestApiClient) Preconditions.checkNotNullFromProvides(profileUIModule.provideCastAsGuestApiClient(proxyFactory, castAsGuestApiClientImpl));
    }
}
