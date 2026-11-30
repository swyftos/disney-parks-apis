package com.disney.wdpro.facilityui.fragments.detail.config;

import com.disney.wdpro.facilityui.fragments.detail.config.data.FacilityDetailsProvider;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class DSPBookingConfig_Factory implements Factory {
    private final Provider<FacilityDetailsProvider.DefaultFacilityDetailsProvider> providerProvider;

    public DSPBookingConfig_Factory(Provider<FacilityDetailsProvider.DefaultFacilityDetailsProvider> provider) {
        this.providerProvider = provider;
    }

    public static DSPBookingConfig_Factory create(Provider<FacilityDetailsProvider.DefaultFacilityDetailsProvider> provider) {
        return new DSPBookingConfig_Factory(provider);
    }

    public static DSPBookingConfig newDSPBookingConfig(FacilityDetailsProvider.DefaultFacilityDetailsProvider defaultFacilityDetailsProvider) {
        return new DSPBookingConfig(defaultFacilityDetailsProvider);
    }

    public static DSPBookingConfig provideInstance(Provider<FacilityDetailsProvider.DefaultFacilityDetailsProvider> provider) {
        return new DSPBookingConfig(provider.get());
    }

    @Override // javax.inject.Provider
    public DSPBookingConfig get() {
        return provideInstance(this.providerProvider);
    }
}
