package com.disney.wdpro.facility.business;

import com.disney.wdpro.facility.model.FacilityEnvironment;
import com.disney.wdpro.httpclient.OAuthApiClient;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ParkCalendarApiClientImpl_Factory implements Factory {
    private final Provider<FacilityEnvironment> facilityEnvironmentProvider;
    private final Provider<OAuthApiClient> httpApiClientProvider;

    public ParkCalendarApiClientImpl_Factory(Provider<OAuthApiClient> provider, Provider<FacilityEnvironment> provider2) {
        this.httpApiClientProvider = provider;
        this.facilityEnvironmentProvider = provider2;
    }

    public static ParkCalendarApiClientImpl_Factory create(Provider<OAuthApiClient> provider, Provider<FacilityEnvironment> provider2) {
        return new ParkCalendarApiClientImpl_Factory(provider, provider2);
    }

    public static ParkCalendarApiClientImpl newParkCalendarApiClientImpl(OAuthApiClient oAuthApiClient, FacilityEnvironment facilityEnvironment) {
        return new ParkCalendarApiClientImpl(oAuthApiClient, facilityEnvironment);
    }

    public static ParkCalendarApiClientImpl provideInstance(Provider<OAuthApiClient> provider, Provider<FacilityEnvironment> provider2) {
        return new ParkCalendarApiClientImpl(provider.get(), provider2.get());
    }

    @Override // javax.inject.Provider
    public ParkCalendarApiClientImpl get() {
        return provideInstance(this.httpApiClientProvider, this.facilityEnvironmentProvider);
    }
}
