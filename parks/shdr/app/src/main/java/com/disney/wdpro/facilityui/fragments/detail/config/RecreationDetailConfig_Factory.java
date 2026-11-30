package com.disney.wdpro.facilityui.fragments.detail.config;

import com.disney.wdpro.facilityui.fragments.detail.config.data.FacilityDetailsProvider;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class RecreationDetailConfig_Factory implements Factory {
    private final Provider<FacilityDetailsProvider> providerProvider;

    public RecreationDetailConfig_Factory(Provider<FacilityDetailsProvider> provider) {
        this.providerProvider = provider;
    }

    public static RecreationDetailConfig_Factory create(Provider<FacilityDetailsProvider> provider) {
        return new RecreationDetailConfig_Factory(provider);
    }

    public static RecreationDetailConfig newRecreationDetailConfig(FacilityDetailsProvider facilityDetailsProvider) {
        return new RecreationDetailConfig(facilityDetailsProvider);
    }

    public static RecreationDetailConfig provideInstance(Provider<FacilityDetailsProvider> provider) {
        return new RecreationDetailConfig(provider.get());
    }

    @Override // javax.inject.Provider
    public RecreationDetailConfig get() {
        return provideInstance(this.providerProvider);
    }
}
