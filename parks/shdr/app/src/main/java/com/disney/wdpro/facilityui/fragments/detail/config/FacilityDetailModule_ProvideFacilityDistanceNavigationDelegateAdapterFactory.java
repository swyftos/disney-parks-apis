package com.disney.wdpro.facilityui.fragments.detail.config;

import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.FacilityDistanceNavigationDelegateAdapter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityDetailModule_ProvideFacilityDistanceNavigationDelegateAdapterFactory implements Factory {
    private final Provider<FacilityDistanceNavigationDelegateAdapter> facilityDistanceNavigationDelegateAdapterProvider;
    private final FacilityDetailModule module;

    public FacilityDetailModule_ProvideFacilityDistanceNavigationDelegateAdapterFactory(FacilityDetailModule facilityDetailModule, Provider<FacilityDistanceNavigationDelegateAdapter> provider) {
        this.module = facilityDetailModule;
        this.facilityDistanceNavigationDelegateAdapterProvider = provider;
    }

    public static FacilityDetailModule_ProvideFacilityDistanceNavigationDelegateAdapterFactory create(FacilityDetailModule facilityDetailModule, Provider<FacilityDistanceNavigationDelegateAdapter> provider) {
        return new FacilityDetailModule_ProvideFacilityDistanceNavigationDelegateAdapterFactory(facilityDetailModule, provider);
    }

    public static DelegateAdapter provideInstance(FacilityDetailModule facilityDetailModule, Provider<FacilityDistanceNavigationDelegateAdapter> provider) {
        return proxyProvideFacilityDistanceNavigationDelegateAdapter(facilityDetailModule, provider.get());
    }

    public static DelegateAdapter proxyProvideFacilityDistanceNavigationDelegateAdapter(FacilityDetailModule facilityDetailModule, FacilityDistanceNavigationDelegateAdapter facilityDistanceNavigationDelegateAdapter) {
        return (DelegateAdapter) Preconditions.checkNotNull(facilityDetailModule.provideFacilityDistanceNavigationDelegateAdapter(facilityDistanceNavigationDelegateAdapter), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public DelegateAdapter get() {
        return provideInstance(this.module, this.facilityDistanceNavigationDelegateAdapterProvider);
    }
}
