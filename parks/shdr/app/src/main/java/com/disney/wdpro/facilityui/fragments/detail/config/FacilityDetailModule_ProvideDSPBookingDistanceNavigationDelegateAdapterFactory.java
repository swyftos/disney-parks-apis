package com.disney.wdpro.facilityui.fragments.detail.config;

import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.DSPBookingDistanceNavigationDelegateAdapter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityDetailModule_ProvideDSPBookingDistanceNavigationDelegateAdapterFactory implements Factory {
    private final Provider<DSPBookingDistanceNavigationDelegateAdapter> dspBookingDistanceNavigationDelegateAdapterProvider;
    private final FacilityDetailModule module;

    public FacilityDetailModule_ProvideDSPBookingDistanceNavigationDelegateAdapterFactory(FacilityDetailModule facilityDetailModule, Provider<DSPBookingDistanceNavigationDelegateAdapter> provider) {
        this.module = facilityDetailModule;
        this.dspBookingDistanceNavigationDelegateAdapterProvider = provider;
    }

    public static FacilityDetailModule_ProvideDSPBookingDistanceNavigationDelegateAdapterFactory create(FacilityDetailModule facilityDetailModule, Provider<DSPBookingDistanceNavigationDelegateAdapter> provider) {
        return new FacilityDetailModule_ProvideDSPBookingDistanceNavigationDelegateAdapterFactory(facilityDetailModule, provider);
    }

    public static DelegateAdapter provideInstance(FacilityDetailModule facilityDetailModule, Provider<DSPBookingDistanceNavigationDelegateAdapter> provider) {
        return proxyProvideDSPBookingDistanceNavigationDelegateAdapter(facilityDetailModule, provider.get());
    }

    public static DelegateAdapter proxyProvideDSPBookingDistanceNavigationDelegateAdapter(FacilityDetailModule facilityDetailModule, DSPBookingDistanceNavigationDelegateAdapter dSPBookingDistanceNavigationDelegateAdapter) {
        return (DelegateAdapter) Preconditions.checkNotNull(facilityDetailModule.provideDSPBookingDistanceNavigationDelegateAdapter(dSPBookingDistanceNavigationDelegateAdapter), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public DelegateAdapter get() {
        return provideInstance(this.module, this.dspBookingDistanceNavigationDelegateAdapterProvider);
    }
}
