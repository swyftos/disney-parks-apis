package com.disney.wdpro.facilityui.fragments.detail.config.data;

import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityDetailsProvider_DefaultFacilityDetailsProvider_Factory implements Factory {
    private final Provider<FacilityUIManager> facilityUIManagerProvider;

    public FacilityDetailsProvider_DefaultFacilityDetailsProvider_Factory(Provider<FacilityUIManager> provider) {
        this.facilityUIManagerProvider = provider;
    }

    public static FacilityDetailsProvider_DefaultFacilityDetailsProvider_Factory create(Provider<FacilityUIManager> provider) {
        return new FacilityDetailsProvider_DefaultFacilityDetailsProvider_Factory(provider);
    }

    public static FacilityDetailsProvider.DefaultFacilityDetailsProvider newDefaultFacilityDetailsProvider(FacilityUIManager facilityUIManager) {
        return new FacilityDetailsProvider.DefaultFacilityDetailsProvider(facilityUIManager);
    }

    public static FacilityDetailsProvider.DefaultFacilityDetailsProvider provideInstance(Provider<FacilityUIManager> provider) {
        return new FacilityDetailsProvider.DefaultFacilityDetailsProvider(provider.get());
    }

    @Override // javax.inject.Provider
    public FacilityDetailsProvider.DefaultFacilityDetailsProvider get() {
        return provideInstance(this.facilityUIManagerProvider);
    }
}
