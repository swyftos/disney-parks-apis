package com.disney.wdpro.facilityui.manager;

import com.disney.wdpro.facility.model.FacilityEnvironment;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilitySearchManagerImpl_Factory implements Factory {
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<FacilityEnvironment> environmentProvider;
    private final Provider<OAuthApiClient> httpApiClientProvider;

    public FacilitySearchManagerImpl_Factory(Provider<OAuthApiClient> provider, Provider<AuthenticationManager> provider2, Provider<FacilityEnvironment> provider3) {
        this.httpApiClientProvider = provider;
        this.authenticationManagerProvider = provider2;
        this.environmentProvider = provider3;
    }

    public static FacilitySearchManagerImpl_Factory create(Provider<OAuthApiClient> provider, Provider<AuthenticationManager> provider2, Provider<FacilityEnvironment> provider3) {
        return new FacilitySearchManagerImpl_Factory(provider, provider2, provider3);
    }

    public static FacilitySearchManagerImpl newFacilitySearchManagerImpl(OAuthApiClient oAuthApiClient, AuthenticationManager authenticationManager, FacilityEnvironment facilityEnvironment) {
        return new FacilitySearchManagerImpl(oAuthApiClient, authenticationManager, facilityEnvironment);
    }

    public static FacilitySearchManagerImpl provideInstance(Provider<OAuthApiClient> provider, Provider<AuthenticationManager> provider2, Provider<FacilityEnvironment> provider3) {
        return new FacilitySearchManagerImpl(provider.get(), provider2.get(), provider3.get());
    }

    @Override // javax.inject.Provider
    public FacilitySearchManagerImpl get() {
        return provideInstance(this.httpApiClientProvider, this.authenticationManagerProvider, this.environmentProvider);
    }
}
