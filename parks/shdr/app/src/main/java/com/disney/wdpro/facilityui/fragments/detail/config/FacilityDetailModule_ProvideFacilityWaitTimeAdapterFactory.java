package com.disney.wdpro.facilityui.fragments.detail.config;

import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.FacilityWaitTimeAdapter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityDetailModule_ProvideFacilityWaitTimeAdapterFactory implements Factory {
    private final Provider<FacilityWaitTimeAdapter> facilityWaitTimeAdapterProvider;
    private final FacilityDetailModule module;

    public FacilityDetailModule_ProvideFacilityWaitTimeAdapterFactory(FacilityDetailModule facilityDetailModule, Provider<FacilityWaitTimeAdapter> provider) {
        this.module = facilityDetailModule;
        this.facilityWaitTimeAdapterProvider = provider;
    }

    public static FacilityDetailModule_ProvideFacilityWaitTimeAdapterFactory create(FacilityDetailModule facilityDetailModule, Provider<FacilityWaitTimeAdapter> provider) {
        return new FacilityDetailModule_ProvideFacilityWaitTimeAdapterFactory(facilityDetailModule, provider);
    }

    public static DelegateAdapter provideInstance(FacilityDetailModule facilityDetailModule, Provider<FacilityWaitTimeAdapter> provider) {
        return proxyProvideFacilityWaitTimeAdapter(facilityDetailModule, provider.get());
    }

    public static DelegateAdapter proxyProvideFacilityWaitTimeAdapter(FacilityDetailModule facilityDetailModule, FacilityWaitTimeAdapter facilityWaitTimeAdapter) {
        return (DelegateAdapter) Preconditions.checkNotNull(facilityDetailModule.provideFacilityWaitTimeAdapter(facilityWaitTimeAdapter), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public DelegateAdapter get() {
        return provideInstance(this.module, this.facilityWaitTimeAdapterProvider);
    }
}
