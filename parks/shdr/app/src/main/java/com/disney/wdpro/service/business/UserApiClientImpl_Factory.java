package com.disney.wdpro.service.business;

import com.disney.wdpro.commons.push.model.PushEnvironment;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.service.model.ProfileEnvironment;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class UserApiClientImpl_Factory implements Factory {
    private final Provider<OAuthApiClient> httpApiClientProvider;
    private final Provider<ProfileEnvironment> profileEnvironmentProvider;
    private final Provider<PushEnvironment> pushEnvironmentProvider;

    public UserApiClientImpl_Factory(Provider<OAuthApiClient> provider, Provider<ProfileEnvironment> provider2, Provider<PushEnvironment> provider3) {
        this.httpApiClientProvider = provider;
        this.profileEnvironmentProvider = provider2;
        this.pushEnvironmentProvider = provider3;
    }

    public static UserApiClientImpl_Factory create(Provider<OAuthApiClient> provider, Provider<ProfileEnvironment> provider2, Provider<PushEnvironment> provider3) {
        return new UserApiClientImpl_Factory(provider, provider2, provider3);
    }

    public static UserApiClientImpl newUserApiClientImpl(OAuthApiClient oAuthApiClient, ProfileEnvironment profileEnvironment, PushEnvironment pushEnvironment) {
        return new UserApiClientImpl(oAuthApiClient, profileEnvironment, pushEnvironment);
    }

    public static UserApiClientImpl provideInstance(Provider<OAuthApiClient> provider, Provider<ProfileEnvironment> provider2, Provider<PushEnvironment> provider3) {
        return new UserApiClientImpl(provider.get(), provider2.get(), provider3.get());
    }

    @Override // javax.inject.Provider
    public UserApiClientImpl get() {
        return provideInstance(this.httpApiClientProvider, this.profileEnvironmentProvider, this.pushEnvironmentProvider);
    }
}
