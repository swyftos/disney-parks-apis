package com.disney.wdpro.facilityui.fragments.detail.config;

import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.DSPBookingFacilityStatusDelegateAdapter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityDetailModule_ProvideDSPBookingFacilityStatusDelegateAdapterFactory implements Factory {
    private final Provider<DSPBookingFacilityStatusDelegateAdapter> dspBookingFacilityStatusDelegateAdapterProvider;
    private final FacilityDetailModule module;

    public FacilityDetailModule_ProvideDSPBookingFacilityStatusDelegateAdapterFactory(FacilityDetailModule facilityDetailModule, Provider<DSPBookingFacilityStatusDelegateAdapter> provider) {
        this.module = facilityDetailModule;
        this.dspBookingFacilityStatusDelegateAdapterProvider = provider;
    }

    public static FacilityDetailModule_ProvideDSPBookingFacilityStatusDelegateAdapterFactory create(FacilityDetailModule facilityDetailModule, Provider<DSPBookingFacilityStatusDelegateAdapter> provider) {
        return new FacilityDetailModule_ProvideDSPBookingFacilityStatusDelegateAdapterFactory(facilityDetailModule, provider);
    }

    public static DelegateAdapter provideInstance(FacilityDetailModule facilityDetailModule, Provider<DSPBookingFacilityStatusDelegateAdapter> provider) {
        return proxyProvideDSPBookingFacilityStatusDelegateAdapter(facilityDetailModule, provider.get());
    }

    public static DelegateAdapter proxyProvideDSPBookingFacilityStatusDelegateAdapter(FacilityDetailModule facilityDetailModule, DSPBookingFacilityStatusDelegateAdapter dSPBookingFacilityStatusDelegateAdapter) {
        return (DelegateAdapter) Preconditions.checkNotNull(facilityDetailModule.provideDSPBookingFacilityStatusDelegateAdapter(dSPBookingFacilityStatusDelegateAdapter), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public DelegateAdapter get() {
        return provideInstance(this.module, this.dspBookingFacilityStatusDelegateAdapterProvider);
    }
}
