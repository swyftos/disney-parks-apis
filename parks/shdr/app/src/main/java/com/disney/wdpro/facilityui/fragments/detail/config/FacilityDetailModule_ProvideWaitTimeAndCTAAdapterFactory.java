package com.disney.wdpro.facilityui.fragments.detail.config;

import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.FacilityWaitTimeAndCTADelegateAdapter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityDetailModule_ProvideWaitTimeAndCTAAdapterFactory implements Factory {
    private final Provider<FacilityWaitTimeAndCTADelegateAdapter> facilityWaitTimeAndCTADelegateAdapterProvider;
    private final FacilityDetailModule module;

    public FacilityDetailModule_ProvideWaitTimeAndCTAAdapterFactory(FacilityDetailModule facilityDetailModule, Provider<FacilityWaitTimeAndCTADelegateAdapter> provider) {
        this.module = facilityDetailModule;
        this.facilityWaitTimeAndCTADelegateAdapterProvider = provider;
    }

    public static FacilityDetailModule_ProvideWaitTimeAndCTAAdapterFactory create(FacilityDetailModule facilityDetailModule, Provider<FacilityWaitTimeAndCTADelegateAdapter> provider) {
        return new FacilityDetailModule_ProvideWaitTimeAndCTAAdapterFactory(facilityDetailModule, provider);
    }

    public static DelegateAdapter provideInstance(FacilityDetailModule facilityDetailModule, Provider<FacilityWaitTimeAndCTADelegateAdapter> provider) {
        return proxyProvideWaitTimeAndCTAAdapter(facilityDetailModule, provider.get());
    }

    public static DelegateAdapter proxyProvideWaitTimeAndCTAAdapter(FacilityDetailModule facilityDetailModule, FacilityWaitTimeAndCTADelegateAdapter facilityWaitTimeAndCTADelegateAdapter) {
        return (DelegateAdapter) Preconditions.checkNotNull(facilityDetailModule.provideWaitTimeAndCTAAdapter(facilityWaitTimeAndCTADelegateAdapter), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public DelegateAdapter get() {
        return provideInstance(this.module, this.facilityWaitTimeAndCTADelegateAdapterProvider);
    }
}
