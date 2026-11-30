package com.disney.wdpro.facilityui.fragments.detail;

import com.disney.wdpro.support.acp.ACPUtils;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityDescriptionDelegateAdapter_Factory implements Factory {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<FacilityDescriptionDelegateAdapter.DescriptionWebNavigationEntry> navigationEntryProvider;

    public FacilityDescriptionDelegateAdapter_Factory(Provider<ACPUtils> provider, Provider<FacilityDescriptionDelegateAdapter.DescriptionWebNavigationEntry> provider2) {
        this.acpUtilsProvider = provider;
        this.navigationEntryProvider = provider2;
    }

    public static FacilityDescriptionDelegateAdapter_Factory create(Provider<ACPUtils> provider, Provider<FacilityDescriptionDelegateAdapter.DescriptionWebNavigationEntry> provider2) {
        return new FacilityDescriptionDelegateAdapter_Factory(provider, provider2);
    }

    public static FacilityDescriptionDelegateAdapter newFacilityDescriptionDelegateAdapter(ACPUtils aCPUtils, FacilityDescriptionDelegateAdapter.DescriptionWebNavigationEntry descriptionWebNavigationEntry) {
        return new FacilityDescriptionDelegateAdapter(aCPUtils, descriptionWebNavigationEntry);
    }

    public static FacilityDescriptionDelegateAdapter provideInstance(Provider<ACPUtils> provider, Provider<FacilityDescriptionDelegateAdapter.DescriptionWebNavigationEntry> provider2) {
        return new FacilityDescriptionDelegateAdapter(provider.get(), provider2.get());
    }

    @Override // javax.inject.Provider
    public FacilityDescriptionDelegateAdapter get() {
        return provideInstance(this.acpUtilsProvider, this.navigationEntryProvider);
    }
}
