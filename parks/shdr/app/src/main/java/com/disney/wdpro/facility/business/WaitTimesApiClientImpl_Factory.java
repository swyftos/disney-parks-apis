package com.disney.wdpro.facility.business;

import com.disney.wdpro.facility.i18n.DisneyLocale;
import com.disney.wdpro.facility.model.FacilityEnvironment;
import com.disney.wdpro.httpclient.OAuthApiClient;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class WaitTimesApiClientImpl_Factory implements Factory {
    private final Provider<FacilityEnvironment> environmentProvider;
    private final Provider<OAuthApiClient> httpApiClientProvider;
    private final Provider<DisneyLocale> localeProvider;

    public WaitTimesApiClientImpl_Factory(Provider<OAuthApiClient> provider, Provider<FacilityEnvironment> provider2, Provider<DisneyLocale> provider3) {
        this.httpApiClientProvider = provider;
        this.environmentProvider = provider2;
        this.localeProvider = provider3;
    }

    public static WaitTimesApiClientImpl_Factory create(Provider<OAuthApiClient> provider, Provider<FacilityEnvironment> provider2, Provider<DisneyLocale> provider3) {
        return new WaitTimesApiClientImpl_Factory(provider, provider2, provider3);
    }

    public static WaitTimesApiClientImpl newWaitTimesApiClientImpl(OAuthApiClient oAuthApiClient, FacilityEnvironment facilityEnvironment, DisneyLocale disneyLocale) {
        return new WaitTimesApiClientImpl(oAuthApiClient, facilityEnvironment, disneyLocale);
    }

    public static WaitTimesApiClientImpl provideInstance(Provider<OAuthApiClient> provider, Provider<FacilityEnvironment> provider2, Provider<DisneyLocale> provider3) {
        return new WaitTimesApiClientImpl(provider.get(), provider2.get(), provider3.get());
    }

    @Override // javax.inject.Provider
    public WaitTimesApiClientImpl get() {
        return provideInstance(this.httpApiClientProvider, this.environmentProvider, this.localeProvider);
    }
}
