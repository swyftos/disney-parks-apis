package com.disney.wdpro.facilityui.fragments.detail.config;

import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.FacilityImportInfoDelegateAdapter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityDetailModule_ProvideFacilityImportInfoDelegateAdapterFactory implements Factory {
    private final Provider<FacilityImportInfoDelegateAdapter> facilityImportInfoDelegateAdapterProvider;
    private final FacilityDetailModule module;

    public FacilityDetailModule_ProvideFacilityImportInfoDelegateAdapterFactory(FacilityDetailModule facilityDetailModule, Provider<FacilityImportInfoDelegateAdapter> provider) {
        this.module = facilityDetailModule;
        this.facilityImportInfoDelegateAdapterProvider = provider;
    }

    public static FacilityDetailModule_ProvideFacilityImportInfoDelegateAdapterFactory create(FacilityDetailModule facilityDetailModule, Provider<FacilityImportInfoDelegateAdapter> provider) {
        return new FacilityDetailModule_ProvideFacilityImportInfoDelegateAdapterFactory(facilityDetailModule, provider);
    }

    public static DelegateAdapter provideInstance(FacilityDetailModule facilityDetailModule, Provider<FacilityImportInfoDelegateAdapter> provider) {
        return proxyProvideFacilityImportInfoDelegateAdapter(facilityDetailModule, provider.get());
    }

    public static DelegateAdapter proxyProvideFacilityImportInfoDelegateAdapter(FacilityDetailModule facilityDetailModule, FacilityImportInfoDelegateAdapter facilityImportInfoDelegateAdapter) {
        return (DelegateAdapter) Preconditions.checkNotNull(facilityDetailModule.provideFacilityImportInfoDelegateAdapter(facilityImportInfoDelegateAdapter), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public DelegateAdapter get() {
        return provideInstance(this.module, this.facilityImportInfoDelegateAdapterProvider);
    }
}
