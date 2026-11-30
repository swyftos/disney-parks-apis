package com.disney.wdpro.facilityui.fragments.detail.config;

import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.FacilityTitleDelegateAdapter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityDetailModule_ProvideFacilityTitleAdapterFactory implements Factory {
    private final Provider<FacilityTitleDelegateAdapter> facilityTitleDelegateAdapterProvider;
    private final FacilityDetailModule module;

    public FacilityDetailModule_ProvideFacilityTitleAdapterFactory(FacilityDetailModule facilityDetailModule, Provider<FacilityTitleDelegateAdapter> provider) {
        this.module = facilityDetailModule;
        this.facilityTitleDelegateAdapterProvider = provider;
    }

    public static FacilityDetailModule_ProvideFacilityTitleAdapterFactory create(FacilityDetailModule facilityDetailModule, Provider<FacilityTitleDelegateAdapter> provider) {
        return new FacilityDetailModule_ProvideFacilityTitleAdapterFactory(facilityDetailModule, provider);
    }

    public static DelegateAdapter provideInstance(FacilityDetailModule facilityDetailModule, Provider<FacilityTitleDelegateAdapter> provider) {
        return proxyProvideFacilityTitleAdapter(facilityDetailModule, provider.get());
    }

    public static DelegateAdapter proxyProvideFacilityTitleAdapter(FacilityDetailModule facilityDetailModule, FacilityTitleDelegateAdapter facilityTitleDelegateAdapter) {
        return (DelegateAdapter) Preconditions.checkNotNull(facilityDetailModule.provideFacilityTitleAdapter(facilityTitleDelegateAdapter), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public DelegateAdapter get() {
        return provideInstance(this.module, this.facilityTitleDelegateAdapterProvider);
    }
}
