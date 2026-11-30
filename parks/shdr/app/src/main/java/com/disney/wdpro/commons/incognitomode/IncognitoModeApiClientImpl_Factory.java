package com.disney.wdpro.commons.incognitomode;

import com.disney.wdpro.commons.CommonsEnvironment;
import com.disney.wdpro.httpclient.OAuthApiClient;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class IncognitoModeApiClientImpl_Factory implements Factory {
    private final Provider<CommonsEnvironment> environmentProvider;
    private final Provider<OAuthApiClient> oAuthApiClientProvider;

    public IncognitoModeApiClientImpl_Factory(Provider<CommonsEnvironment> provider, Provider<OAuthApiClient> provider2) {
        this.environmentProvider = provider;
        this.oAuthApiClientProvider = provider2;
    }

    public static IncognitoModeApiClientImpl_Factory create(Provider<CommonsEnvironment> provider, Provider<OAuthApiClient> provider2) {
        return new IncognitoModeApiClientImpl_Factory(provider, provider2);
    }

    public static IncognitoModeApiClientImpl newIncognitoModeApiClientImpl(CommonsEnvironment commonsEnvironment, OAuthApiClient oAuthApiClient) {
        return new IncognitoModeApiClientImpl(commonsEnvironment, oAuthApiClient);
    }

    public static IncognitoModeApiClientImpl provideInstance(Provider<CommonsEnvironment> provider, Provider<OAuthApiClient> provider2) {
        return new IncognitoModeApiClientImpl(provider.get(), provider2.get());
    }

    @Override // javax.inject.Provider
    public IncognitoModeApiClientImpl get() {
        return provideInstance(this.environmentProvider, this.oAuthApiClientProvider);
    }
}
