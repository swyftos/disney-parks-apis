package com.disney.wdpro.facility.business;

import com.disney.wdpro.facility.model.FacilityEnvironment;
import com.disney.wdpro.httpclient.OAuthApiClient;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MenuApiClientImpl_Factory implements Factory {
    private final Provider<OAuthApiClient> clientProvider;
    private final Provider<FacilityEnvironment> environmentProvider;

    public MenuApiClientImpl_Factory(Provider<OAuthApiClient> provider, Provider<FacilityEnvironment> provider2) {
        this.clientProvider = provider;
        this.environmentProvider = provider2;
    }

    public static MenuApiClientImpl_Factory create(Provider<OAuthApiClient> provider, Provider<FacilityEnvironment> provider2) {
        return new MenuApiClientImpl_Factory(provider, provider2);
    }

    public static MenuApiClientImpl newMenuApiClientImpl(OAuthApiClient oAuthApiClient, FacilityEnvironment facilityEnvironment) {
        return new MenuApiClientImpl(oAuthApiClient, facilityEnvironment);
    }

    public static MenuApiClientImpl provideInstance(Provider<OAuthApiClient> provider, Provider<FacilityEnvironment> provider2) {
        return new MenuApiClientImpl(provider.get(), provider2.get());
    }

    @Override // javax.inject.Provider
    public MenuApiClientImpl get() {
        return provideInstance(this.clientProvider, this.environmentProvider);
    }
}
