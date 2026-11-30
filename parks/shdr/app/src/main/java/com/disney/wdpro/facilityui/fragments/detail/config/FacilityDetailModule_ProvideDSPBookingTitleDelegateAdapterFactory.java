package com.disney.wdpro.facilityui.fragments.detail.config;

import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.DSPBookingTitleDelegateAdapter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityDetailModule_ProvideDSPBookingTitleDelegateAdapterFactory implements Factory {
    private final Provider<DSPBookingTitleDelegateAdapter> dspBookingtitleDelegateAdapterProvider;
    private final FacilityDetailModule module;

    public FacilityDetailModule_ProvideDSPBookingTitleDelegateAdapterFactory(FacilityDetailModule facilityDetailModule, Provider<DSPBookingTitleDelegateAdapter> provider) {
        this.module = facilityDetailModule;
        this.dspBookingtitleDelegateAdapterProvider = provider;
    }

    public static FacilityDetailModule_ProvideDSPBookingTitleDelegateAdapterFactory create(FacilityDetailModule facilityDetailModule, Provider<DSPBookingTitleDelegateAdapter> provider) {
        return new FacilityDetailModule_ProvideDSPBookingTitleDelegateAdapterFactory(facilityDetailModule, provider);
    }

    public static DelegateAdapter provideInstance(FacilityDetailModule facilityDetailModule, Provider<DSPBookingTitleDelegateAdapter> provider) {
        return proxyProvideDSPBookingTitleDelegateAdapter(facilityDetailModule, provider.get());
    }

    public static DelegateAdapter proxyProvideDSPBookingTitleDelegateAdapter(FacilityDetailModule facilityDetailModule, DSPBookingTitleDelegateAdapter dSPBookingTitleDelegateAdapter) {
        return (DelegateAdapter) Preconditions.checkNotNull(facilityDetailModule.provideDSPBookingTitleDelegateAdapter(dSPBookingTitleDelegateAdapter), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public DelegateAdapter get() {
        return provideInstance(this.module, this.dspBookingtitleDelegateAdapterProvider);
    }
}
