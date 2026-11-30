package com.disney.wdpro.facilityui.fragments.detail.config;

import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.FacilityFacetGroupDelegateAdapter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityDetailModule_ProvideDiningExpAdapterFactory implements Factory {
    private final Provider<FacilityFacetGroupDelegateAdapter> dineExpAdapterProvider;
    private final FacilityDetailModule module;

    public FacilityDetailModule_ProvideDiningExpAdapterFactory(FacilityDetailModule facilityDetailModule, Provider<FacilityFacetGroupDelegateAdapter> provider) {
        this.module = facilityDetailModule;
        this.dineExpAdapterProvider = provider;
    }

    public static FacilityDetailModule_ProvideDiningExpAdapterFactory create(FacilityDetailModule facilityDetailModule, Provider<FacilityFacetGroupDelegateAdapter> provider) {
        return new FacilityDetailModule_ProvideDiningExpAdapterFactory(facilityDetailModule, provider);
    }

    public static DelegateAdapter provideInstance(FacilityDetailModule facilityDetailModule, Provider<FacilityFacetGroupDelegateAdapter> provider) {
        return proxyProvideDiningExpAdapter(facilityDetailModule, provider.get());
    }

    public static DelegateAdapter proxyProvideDiningExpAdapter(FacilityDetailModule facilityDetailModule, FacilityFacetGroupDelegateAdapter facilityFacetGroupDelegateAdapter) {
        return (DelegateAdapter) Preconditions.checkNotNull(facilityDetailModule.provideDiningExpAdapter(facilityFacetGroupDelegateAdapter), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public DelegateAdapter get() {
        return provideInstance(this.module, this.dineExpAdapterProvider);
    }
}
