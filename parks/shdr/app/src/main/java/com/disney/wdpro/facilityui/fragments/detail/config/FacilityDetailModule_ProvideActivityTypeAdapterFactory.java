package com.disney.wdpro.facilityui.fragments.detail.config;

import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.FacilityFacetDelegateAdapter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityDetailModule_ProvideActivityTypeAdapterFactory implements Factory {
    private final Provider<FacilityFacetDelegateAdapter> activityTypeAdapterProvider;
    private final FacilityDetailModule module;

    public FacilityDetailModule_ProvideActivityTypeAdapterFactory(FacilityDetailModule facilityDetailModule, Provider<FacilityFacetDelegateAdapter> provider) {
        this.module = facilityDetailModule;
        this.activityTypeAdapterProvider = provider;
    }

    public static FacilityDetailModule_ProvideActivityTypeAdapterFactory create(FacilityDetailModule facilityDetailModule, Provider<FacilityFacetDelegateAdapter> provider) {
        return new FacilityDetailModule_ProvideActivityTypeAdapterFactory(facilityDetailModule, provider);
    }

    public static DelegateAdapter provideInstance(FacilityDetailModule facilityDetailModule, Provider<FacilityFacetDelegateAdapter> provider) {
        return proxyProvideActivityTypeAdapter(facilityDetailModule, provider.get());
    }

    public static DelegateAdapter proxyProvideActivityTypeAdapter(FacilityDetailModule facilityDetailModule, FacilityFacetDelegateAdapter facilityFacetDelegateAdapter) {
        return (DelegateAdapter) Preconditions.checkNotNull(facilityDetailModule.provideActivityTypeAdapter(facilityFacetDelegateAdapter), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public DelegateAdapter get() {
        return provideInstance(this.module, this.activityTypeAdapterProvider);
    }
}
