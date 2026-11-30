package com.disney.wdpro.facility.business;

import com.disney.wdpro.facility.dao.FacilityUpdateDAO;
import com.disney.wdpro.facility.i18n.DisneyLocale;
import com.disney.wdpro.facility.model.FacilityEnvironment;
import com.disney.wdpro.httpclient.OAuthApiClient;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class AssembleFacilityApiClientImpl_Factory implements Factory {
    private final Provider<AssembleFacilityDecoder> assemblefacilityDecoderProvider;
    private final Provider<FacilityUpdateDAO> daoProvider;
    private final Provider<FacilityEnvironment> environmentProvider;
    private final Provider<OAuthApiClient> httpApiClientProvider;
    private final Provider<DisneyLocale> localeProvider;

    public AssembleFacilityApiClientImpl_Factory(Provider<OAuthApiClient> provider, Provider<FacilityUpdateDAO> provider2, Provider<AssembleFacilityDecoder> provider3, Provider<FacilityEnvironment> provider4, Provider<DisneyLocale> provider5) {
        this.httpApiClientProvider = provider;
        this.daoProvider = provider2;
        this.assemblefacilityDecoderProvider = provider3;
        this.environmentProvider = provider4;
        this.localeProvider = provider5;
    }

    public static AssembleFacilityApiClientImpl_Factory create(Provider<OAuthApiClient> provider, Provider<FacilityUpdateDAO> provider2, Provider<AssembleFacilityDecoder> provider3, Provider<FacilityEnvironment> provider4, Provider<DisneyLocale> provider5) {
        return new AssembleFacilityApiClientImpl_Factory(provider, provider2, provider3, provider4, provider5);
    }

    public static AssembleFacilityApiClientImpl newAssembleFacilityApiClientImpl(OAuthApiClient oAuthApiClient, FacilityUpdateDAO facilityUpdateDAO, AssembleFacilityDecoder assembleFacilityDecoder, FacilityEnvironment facilityEnvironment, DisneyLocale disneyLocale) {
        return new AssembleFacilityApiClientImpl(oAuthApiClient, facilityUpdateDAO, assembleFacilityDecoder, facilityEnvironment, disneyLocale);
    }

    public static AssembleFacilityApiClientImpl provideInstance(Provider<OAuthApiClient> provider, Provider<FacilityUpdateDAO> provider2, Provider<AssembleFacilityDecoder> provider3, Provider<FacilityEnvironment> provider4, Provider<DisneyLocale> provider5) {
        return new AssembleFacilityApiClientImpl(provider.get(), provider2.get(), provider3.get(), provider4.get(), provider5.get());
    }

    @Override // javax.inject.Provider
    public AssembleFacilityApiClientImpl get() {
        return provideInstance(this.httpApiClientProvider, this.daoProvider, this.assemblefacilityDecoderProvider, this.environmentProvider, this.localeProvider);
    }
}
