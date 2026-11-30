package com.disney.wdpro.facilityui.business;

import com.disney.wdpro.support.acp.ACPUtils;
import dagger.internal.Factory;
import java.util.List;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityStatusRule_Factory implements Factory {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<List<FacilityStatusStrategy>> strategiesProvider;

    public FacilityStatusRule_Factory(Provider<List<FacilityStatusStrategy>> provider, Provider<ACPUtils> provider2) {
        this.strategiesProvider = provider;
        this.acpUtilsProvider = provider2;
    }

    public static FacilityStatusRule_Factory create(Provider<List<FacilityStatusStrategy>> provider, Provider<ACPUtils> provider2) {
        return new FacilityStatusRule_Factory(provider, provider2);
    }

    public static FacilityStatusRule newFacilityStatusRule(List<FacilityStatusStrategy> list, ACPUtils aCPUtils) {
        return new FacilityStatusRule(list, aCPUtils);
    }

    public static FacilityStatusRule provideInstance(Provider<List<FacilityStatusStrategy>> provider, Provider<ACPUtils> provider2) {
        return new FacilityStatusRule(provider.get(), provider2.get());
    }

    @Override // javax.inject.Provider
    public FacilityStatusRule get() {
        return provideInstance(this.strategiesProvider, this.acpUtilsProvider);
    }
}
