package com.disney.wdpro.facilityui.fragments.detail.config;

import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.FacilityRowDetailDelegateAdapter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityDetailModule_ProvideDetailInfoAdapterFactory implements Factory {
    private final Provider<FacilityRowDetailDelegateAdapter> facilityRowDetailDelegateAdapterProvider;
    private final FacilityDetailModule module;

    public FacilityDetailModule_ProvideDetailInfoAdapterFactory(FacilityDetailModule facilityDetailModule, Provider<FacilityRowDetailDelegateAdapter> provider) {
        this.module = facilityDetailModule;
        this.facilityRowDetailDelegateAdapterProvider = provider;
    }

    public static FacilityDetailModule_ProvideDetailInfoAdapterFactory create(FacilityDetailModule facilityDetailModule, Provider<FacilityRowDetailDelegateAdapter> provider) {
        return new FacilityDetailModule_ProvideDetailInfoAdapterFactory(facilityDetailModule, provider);
    }

    public static DelegateAdapter provideInstance(FacilityDetailModule facilityDetailModule, Provider<FacilityRowDetailDelegateAdapter> provider) {
        return proxyProvideDetailInfoAdapter(facilityDetailModule, provider.get());
    }

    public static DelegateAdapter proxyProvideDetailInfoAdapter(FacilityDetailModule facilityDetailModule, FacilityRowDetailDelegateAdapter facilityRowDetailDelegateAdapter) {
        return (DelegateAdapter) Preconditions.checkNotNull(facilityDetailModule.provideDetailInfoAdapter(facilityRowDetailDelegateAdapter), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public DelegateAdapter get() {
        return provideInstance(this.module, this.facilityRowDetailDelegateAdapterProvider);
    }
}
