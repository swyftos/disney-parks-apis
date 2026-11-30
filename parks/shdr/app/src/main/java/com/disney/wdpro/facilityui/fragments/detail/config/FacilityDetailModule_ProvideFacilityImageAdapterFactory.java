package com.disney.wdpro.facilityui.fragments.detail.config;

import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.FacilityImageDelegateAdapter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityDetailModule_ProvideFacilityImageAdapterFactory implements Factory {
    private final Provider<FacilityImageDelegateAdapter> facilityImageDelegateAdapterProvider;
    private final FacilityDetailModule module;

    public FacilityDetailModule_ProvideFacilityImageAdapterFactory(FacilityDetailModule facilityDetailModule, Provider<FacilityImageDelegateAdapter> provider) {
        this.module = facilityDetailModule;
        this.facilityImageDelegateAdapterProvider = provider;
    }

    public static FacilityDetailModule_ProvideFacilityImageAdapterFactory create(FacilityDetailModule facilityDetailModule, Provider<FacilityImageDelegateAdapter> provider) {
        return new FacilityDetailModule_ProvideFacilityImageAdapterFactory(facilityDetailModule, provider);
    }

    public static DelegateAdapter provideInstance(FacilityDetailModule facilityDetailModule, Provider<FacilityImageDelegateAdapter> provider) {
        return proxyProvideFacilityImageAdapter(facilityDetailModule, provider.get());
    }

    public static DelegateAdapter proxyProvideFacilityImageAdapter(FacilityDetailModule facilityDetailModule, FacilityImageDelegateAdapter facilityImageDelegateAdapter) {
        return (DelegateAdapter) Preconditions.checkNotNull(facilityDetailModule.provideFacilityImageAdapter(facilityImageDelegateAdapter), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public DelegateAdapter get() {
        return provideInstance(this.module, this.facilityImageDelegateAdapterProvider);
    }
}
