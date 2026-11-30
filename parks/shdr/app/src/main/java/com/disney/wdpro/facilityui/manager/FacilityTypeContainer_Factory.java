package com.disney.wdpro.facilityui.manager;

import com.disney.wdpro.facilityui.fragments.FacilityConfig;
import com.disney.wdpro.facilityui.model.FacilityType;
import dagger.internal.Factory;
import java.util.List;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityTypeContainer_Factory implements Factory {
    private final Provider<FacilityConfig> facilityConfigProvider;
    private final Provider<List<FacilityType>> facilityTypesProvider;

    public FacilityTypeContainer_Factory(Provider<List<FacilityType>> provider, Provider<FacilityConfig> provider2) {
        this.facilityTypesProvider = provider;
        this.facilityConfigProvider = provider2;
    }

    public static FacilityTypeContainer_Factory create(Provider<List<FacilityType>> provider, Provider<FacilityConfig> provider2) {
        return new FacilityTypeContainer_Factory(provider, provider2);
    }

    public static FacilityTypeContainer newFacilityTypeContainer(List<FacilityType> list, FacilityConfig facilityConfig) {
        return new FacilityTypeContainer(list, facilityConfig);
    }

    public static FacilityTypeContainer provideInstance(Provider<List<FacilityType>> provider, Provider<FacilityConfig> provider2) {
        return new FacilityTypeContainer(provider.get(), provider2.get());
    }

    @Override // javax.inject.Provider
    public FacilityTypeContainer get() {
        return provideInstance(this.facilityTypesProvider, this.facilityConfigProvider);
    }
}
