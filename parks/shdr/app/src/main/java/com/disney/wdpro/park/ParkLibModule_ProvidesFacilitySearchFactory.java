package com.disney.wdpro.park;

import com.disney.wdpro.facility.business.FacilitySearchApiClient;
import com.disney.wdpro.facility.business.FacilitySearchApiClientImpl;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ParkLibModule_ProvidesFacilitySearchFactory implements Factory {
    private final Provider<FacilitySearchApiClientImpl> managerProvider;
    private final ParkLibModule module;

    public ParkLibModule_ProvidesFacilitySearchFactory(ParkLibModule parkLibModule, Provider<FacilitySearchApiClientImpl> provider) {
        this.module = parkLibModule;
        this.managerProvider = provider;
    }

    public static ParkLibModule_ProvidesFacilitySearchFactory create(ParkLibModule parkLibModule, Provider<FacilitySearchApiClientImpl> provider) {
        return new ParkLibModule_ProvidesFacilitySearchFactory(parkLibModule, provider);
    }

    public static FacilitySearchApiClient provideInstance(ParkLibModule parkLibModule, Provider<FacilitySearchApiClientImpl> provider) {
        return proxyProvidesFacilitySearch(parkLibModule, provider.get());
    }

    public static FacilitySearchApiClient proxyProvidesFacilitySearch(ParkLibModule parkLibModule, FacilitySearchApiClientImpl facilitySearchApiClientImpl) {
        return (FacilitySearchApiClient) Preconditions.checkNotNull(parkLibModule.providesFacilitySearch(facilitySearchApiClientImpl), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public FacilitySearchApiClient get() {
        return provideInstance(this.module, this.managerProvider);
    }
}
