package com.disney.wdpro.facilityui.fragments.detail.config;

import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.FacilityFacetDelegateAdapter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityDetailModule_ProvideEntertaimentTypeAdapterFactory implements Factory {
    private final Provider<FacilityFacetDelegateAdapter> entertainmentAdapterProvider;
    private final FacilityDetailModule module;

    public FacilityDetailModule_ProvideEntertaimentTypeAdapterFactory(FacilityDetailModule facilityDetailModule, Provider<FacilityFacetDelegateAdapter> provider) {
        this.module = facilityDetailModule;
        this.entertainmentAdapterProvider = provider;
    }

    public static FacilityDetailModule_ProvideEntertaimentTypeAdapterFactory create(FacilityDetailModule facilityDetailModule, Provider<FacilityFacetDelegateAdapter> provider) {
        return new FacilityDetailModule_ProvideEntertaimentTypeAdapterFactory(facilityDetailModule, provider);
    }

    public static DelegateAdapter provideInstance(FacilityDetailModule facilityDetailModule, Provider<FacilityFacetDelegateAdapter> provider) {
        return proxyProvideEntertaimentTypeAdapter(facilityDetailModule, provider.get());
    }

    public static DelegateAdapter proxyProvideEntertaimentTypeAdapter(FacilityDetailModule facilityDetailModule, FacilityFacetDelegateAdapter facilityFacetDelegateAdapter) {
        return (DelegateAdapter) Preconditions.checkNotNull(facilityDetailModule.provideEntertaimentTypeAdapter(facilityFacetDelegateAdapter), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public DelegateAdapter get() {
        return provideInstance(this.module, this.entertainmentAdapterProvider);
    }
}
