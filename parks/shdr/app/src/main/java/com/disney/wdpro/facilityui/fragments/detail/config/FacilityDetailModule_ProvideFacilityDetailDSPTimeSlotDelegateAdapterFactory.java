package com.disney.wdpro.facilityui.fragments.detail.config;

import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.FacilityDetailDSPTimeSlotDelegateAdapter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityDetailModule_ProvideFacilityDetailDSPTimeSlotDelegateAdapterFactory implements Factory {
    private final Provider<FacilityDetailDSPTimeSlotDelegateAdapter> facilityDetailDSPTimeSlotDelegateAdapterProvider;
    private final FacilityDetailModule module;

    public FacilityDetailModule_ProvideFacilityDetailDSPTimeSlotDelegateAdapterFactory(FacilityDetailModule facilityDetailModule, Provider<FacilityDetailDSPTimeSlotDelegateAdapter> provider) {
        this.module = facilityDetailModule;
        this.facilityDetailDSPTimeSlotDelegateAdapterProvider = provider;
    }

    public static FacilityDetailModule_ProvideFacilityDetailDSPTimeSlotDelegateAdapterFactory create(FacilityDetailModule facilityDetailModule, Provider<FacilityDetailDSPTimeSlotDelegateAdapter> provider) {
        return new FacilityDetailModule_ProvideFacilityDetailDSPTimeSlotDelegateAdapterFactory(facilityDetailModule, provider);
    }

    public static DelegateAdapter provideInstance(FacilityDetailModule facilityDetailModule, Provider<FacilityDetailDSPTimeSlotDelegateAdapter> provider) {
        return proxyProvideFacilityDetailDSPTimeSlotDelegateAdapter(facilityDetailModule, provider.get());
    }

    public static DelegateAdapter proxyProvideFacilityDetailDSPTimeSlotDelegateAdapter(FacilityDetailModule facilityDetailModule, FacilityDetailDSPTimeSlotDelegateAdapter facilityDetailDSPTimeSlotDelegateAdapter) {
        return (DelegateAdapter) Preconditions.checkNotNull(facilityDetailModule.provideFacilityDetailDSPTimeSlotDelegateAdapter(facilityDetailDSPTimeSlotDelegateAdapter), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public DelegateAdapter get() {
        return provideInstance(this.module, this.facilityDetailDSPTimeSlotDelegateAdapterProvider);
    }
}
