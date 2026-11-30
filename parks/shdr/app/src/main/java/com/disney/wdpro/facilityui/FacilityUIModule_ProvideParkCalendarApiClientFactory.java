package com.disney.wdpro.facilityui;

import com.disney.wdpro.facility.business.ParkCalendarApiClient;
import com.disney.wdpro.facility.business.ParkCalendarApiClientImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityUIModule_ProvideParkCalendarApiClientFactory implements Factory {
    private final FacilityUIModule module;
    private final Provider<ParkCalendarApiClientImpl> parkCalendarApiClientProvider;
    private final Provider<ProxyFactory> proxyFactoryProvider;

    public FacilityUIModule_ProvideParkCalendarApiClientFactory(FacilityUIModule facilityUIModule, Provider<ProxyFactory> provider, Provider<ParkCalendarApiClientImpl> provider2) {
        this.module = facilityUIModule;
        this.proxyFactoryProvider = provider;
        this.parkCalendarApiClientProvider = provider2;
    }

    public static FacilityUIModule_ProvideParkCalendarApiClientFactory create(FacilityUIModule facilityUIModule, Provider<ProxyFactory> provider, Provider<ParkCalendarApiClientImpl> provider2) {
        return new FacilityUIModule_ProvideParkCalendarApiClientFactory(facilityUIModule, provider, provider2);
    }

    public static ParkCalendarApiClient provideInstance(FacilityUIModule facilityUIModule, Provider<ProxyFactory> provider, Provider<ParkCalendarApiClientImpl> provider2) {
        return proxyProvideParkCalendarApiClient(facilityUIModule, provider.get(), provider2.get());
    }

    public static ParkCalendarApiClient proxyProvideParkCalendarApiClient(FacilityUIModule facilityUIModule, ProxyFactory proxyFactory, ParkCalendarApiClientImpl parkCalendarApiClientImpl) {
        return (ParkCalendarApiClient) Preconditions.checkNotNull(facilityUIModule.provideParkCalendarApiClient(proxyFactory, parkCalendarApiClientImpl), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public ParkCalendarApiClient get() {
        return provideInstance(this.module, this.proxyFactoryProvider, this.parkCalendarApiClientProvider);
    }
}
