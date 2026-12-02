package com.disney.wdpro.service.business;

import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.service.model.ProfileEnvironment;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class CastAsGuestApiClientImpl_Factory implements Factory<CastAsGuestApiClientImpl> {
    private final Provider<OAuthApiClient> httpApiClientProvider;
    private final Provider<ProfileEnvironment> profileEnvironmentProvider;

    private CastAsGuestApiClientImpl_Factory(Provider<OAuthApiClient> httpApiClientProvider, Provider<ProfileEnvironment> profileEnvironmentProvider) {
        this.httpApiClientProvider = httpApiClientProvider;
        this.profileEnvironmentProvider = profileEnvironmentProvider;
    }

    @Override // javax.inject.Provider
    public CastAsGuestApiClientImpl get() {
        return newInstance(this.httpApiClientProvider.get(), this.profileEnvironmentProvider.get());
    }

    public static CastAsGuestApiClientImpl_Factory create(Provider<OAuthApiClient> httpApiClientProvider, Provider<ProfileEnvironment> profileEnvironmentProvider) {
        return new CastAsGuestApiClientImpl_Factory(httpApiClientProvider, profileEnvironmentProvider);
    }

    public static CastAsGuestApiClientImpl newInstance(OAuthApiClient httpApiClient, ProfileEnvironment profileEnvironment) {
        return new CastAsGuestApiClientImpl(httpApiClient, profileEnvironment);
    }
}
