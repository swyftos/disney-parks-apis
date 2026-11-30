package com.disney.wdpro.facilityui.activities.dcs.manager;

import com.disney.wdpro.facility.model.FacilityEnvironment;
import com.disney.wdpro.httpclient.OAuthApiClient;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class DCSServiceManagerImpl_Factory implements Factory {
    private final Provider<FacilityEnvironment> environmentProvider;
    private final Provider<OAuthApiClient> oAuthApiClientProvider;

    public DCSServiceManagerImpl_Factory(Provider<OAuthApiClient> provider, Provider<FacilityEnvironment> provider2) {
        this.oAuthApiClientProvider = provider;
        this.environmentProvider = provider2;
    }

    public static DCSServiceManagerImpl_Factory create(Provider<OAuthApiClient> provider, Provider<FacilityEnvironment> provider2) {
        return new DCSServiceManagerImpl_Factory(provider, provider2);
    }

    public static DCSServiceManagerImpl newDCSServiceManagerImpl(OAuthApiClient oAuthApiClient, FacilityEnvironment facilityEnvironment) {
        return new DCSServiceManagerImpl(oAuthApiClient, facilityEnvironment);
    }

    public static DCSServiceManagerImpl provideInstance(Provider<OAuthApiClient> provider, Provider<FacilityEnvironment> provider2) {
        return new DCSServiceManagerImpl(provider.get(), provider2.get());
    }

    @Override // javax.inject.Provider
    public DCSServiceManagerImpl get() {
        return provideInstance(this.oAuthApiClientProvider, this.environmentProvider);
    }
}
