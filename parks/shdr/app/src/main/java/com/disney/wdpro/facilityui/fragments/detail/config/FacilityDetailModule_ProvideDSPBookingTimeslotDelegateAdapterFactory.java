package com.disney.wdpro.facilityui.fragments.detail.config;

import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.DSPBookingTimeslotDelegateAdapter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityDetailModule_ProvideDSPBookingTimeslotDelegateAdapterFactory implements Factory {
    private final Provider<DSPBookingTimeslotDelegateAdapter> dspBookingTimeslotDelegateAdapterProvider;
    private final FacilityDetailModule module;

    public FacilityDetailModule_ProvideDSPBookingTimeslotDelegateAdapterFactory(FacilityDetailModule facilityDetailModule, Provider<DSPBookingTimeslotDelegateAdapter> provider) {
        this.module = facilityDetailModule;
        this.dspBookingTimeslotDelegateAdapterProvider = provider;
    }

    public static FacilityDetailModule_ProvideDSPBookingTimeslotDelegateAdapterFactory create(FacilityDetailModule facilityDetailModule, Provider<DSPBookingTimeslotDelegateAdapter> provider) {
        return new FacilityDetailModule_ProvideDSPBookingTimeslotDelegateAdapterFactory(facilityDetailModule, provider);
    }

    public static DelegateAdapter provideInstance(FacilityDetailModule facilityDetailModule, Provider<DSPBookingTimeslotDelegateAdapter> provider) {
        return proxyProvideDSPBookingTimeslotDelegateAdapter(facilityDetailModule, provider.get());
    }

    public static DelegateAdapter proxyProvideDSPBookingTimeslotDelegateAdapter(FacilityDetailModule facilityDetailModule, DSPBookingTimeslotDelegateAdapter dSPBookingTimeslotDelegateAdapter) {
        return (DelegateAdapter) Preconditions.checkNotNull(facilityDetailModule.provideDSPBookingTimeslotDelegateAdapter(dSPBookingTimeslotDelegateAdapter), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public DelegateAdapter get() {
        return provideInstance(this.module, this.dspBookingTimeslotDelegateAdapterProvider);
    }
}
