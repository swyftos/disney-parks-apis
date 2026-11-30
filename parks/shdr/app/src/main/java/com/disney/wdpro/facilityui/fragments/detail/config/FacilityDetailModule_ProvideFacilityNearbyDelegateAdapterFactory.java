package com.disney.wdpro.facilityui.fragments.detail.config;

import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.FacilityNearbyDelegateAdapter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityDetailModule_ProvideFacilityNearbyDelegateAdapterFactory implements Factory {
    private final Provider<FacilityNearbyDelegateAdapter> facilityNearbyDelegateAdapterProvider;
    private final FacilityDetailModule module;

    public FacilityDetailModule_ProvideFacilityNearbyDelegateAdapterFactory(FacilityDetailModule facilityDetailModule, Provider<FacilityNearbyDelegateAdapter> provider) {
        this.module = facilityDetailModule;
        this.facilityNearbyDelegateAdapterProvider = provider;
    }

    public static FacilityDetailModule_ProvideFacilityNearbyDelegateAdapterFactory create(FacilityDetailModule facilityDetailModule, Provider<FacilityNearbyDelegateAdapter> provider) {
        return new FacilityDetailModule_ProvideFacilityNearbyDelegateAdapterFactory(facilityDetailModule, provider);
    }

    public static DelegateAdapter provideInstance(FacilityDetailModule facilityDetailModule, Provider<FacilityNearbyDelegateAdapter> provider) {
        return proxyProvideFacilityNearbyDelegateAdapter(facilityDetailModule, provider.get());
    }

    public static DelegateAdapter proxyProvideFacilityNearbyDelegateAdapter(FacilityDetailModule facilityDetailModule, FacilityNearbyDelegateAdapter facilityNearbyDelegateAdapter) {
        return (DelegateAdapter) Preconditions.checkNotNull(facilityDetailModule.provideFacilityNearbyDelegateAdapter(facilityNearbyDelegateAdapter), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public DelegateAdapter get() {
        return provideInstance(this.module, this.facilityNearbyDelegateAdapterProvider);
    }
}
