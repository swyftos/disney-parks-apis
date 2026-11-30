package com.disney.wdpro.facilityui.fragments.detail.config;

import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.FacilityShowTimeDelegateAdapter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityDetailModule_ProvideFacilityShowTimeDelegateAdapterFactory implements Factory {
    private final Provider<FacilityShowTimeDelegateAdapter> facilityShowTimeDelegateAdapterProvider;
    private final FacilityDetailModule module;

    public FacilityDetailModule_ProvideFacilityShowTimeDelegateAdapterFactory(FacilityDetailModule facilityDetailModule, Provider<FacilityShowTimeDelegateAdapter> provider) {
        this.module = facilityDetailModule;
        this.facilityShowTimeDelegateAdapterProvider = provider;
    }

    public static FacilityDetailModule_ProvideFacilityShowTimeDelegateAdapterFactory create(FacilityDetailModule facilityDetailModule, Provider<FacilityShowTimeDelegateAdapter> provider) {
        return new FacilityDetailModule_ProvideFacilityShowTimeDelegateAdapterFactory(facilityDetailModule, provider);
    }

    public static DelegateAdapter provideInstance(FacilityDetailModule facilityDetailModule, Provider<FacilityShowTimeDelegateAdapter> provider) {
        return proxyProvideFacilityShowTimeDelegateAdapter(facilityDetailModule, provider.get());
    }

    public static DelegateAdapter proxyProvideFacilityShowTimeDelegateAdapter(FacilityDetailModule facilityDetailModule, FacilityShowTimeDelegateAdapter facilityShowTimeDelegateAdapter) {
        return (DelegateAdapter) Preconditions.checkNotNull(facilityDetailModule.provideFacilityShowTimeDelegateAdapter(facilityShowTimeDelegateAdapter), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public DelegateAdapter get() {
        return provideInstance(this.module, this.facilityShowTimeDelegateAdapterProvider);
    }
}
