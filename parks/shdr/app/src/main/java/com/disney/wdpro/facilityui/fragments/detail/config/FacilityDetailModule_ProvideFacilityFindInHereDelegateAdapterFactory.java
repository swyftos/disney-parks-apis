package com.disney.wdpro.facilityui.fragments.detail.config;

import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.FacilityFindInHereDelegateAdapter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityDetailModule_ProvideFacilityFindInHereDelegateAdapterFactory implements Factory {
    private final Provider<FacilityFindInHereDelegateAdapter> facilityFindInHereDelegateAdapterProvider;
    private final FacilityDetailModule module;

    public FacilityDetailModule_ProvideFacilityFindInHereDelegateAdapterFactory(FacilityDetailModule facilityDetailModule, Provider<FacilityFindInHereDelegateAdapter> provider) {
        this.module = facilityDetailModule;
        this.facilityFindInHereDelegateAdapterProvider = provider;
    }

    public static FacilityDetailModule_ProvideFacilityFindInHereDelegateAdapterFactory create(FacilityDetailModule facilityDetailModule, Provider<FacilityFindInHereDelegateAdapter> provider) {
        return new FacilityDetailModule_ProvideFacilityFindInHereDelegateAdapterFactory(facilityDetailModule, provider);
    }

    public static DelegateAdapter provideInstance(FacilityDetailModule facilityDetailModule, Provider<FacilityFindInHereDelegateAdapter> provider) {
        return proxyProvideFacilityFindInHereDelegateAdapter(facilityDetailModule, provider.get());
    }

    public static DelegateAdapter proxyProvideFacilityFindInHereDelegateAdapter(FacilityDetailModule facilityDetailModule, FacilityFindInHereDelegateAdapter facilityFindInHereDelegateAdapter) {
        return (DelegateAdapter) Preconditions.checkNotNull(facilityDetailModule.provideFacilityFindInHereDelegateAdapter(facilityFindInHereDelegateAdapter), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public DelegateAdapter get() {
        return provideInstance(this.module, this.facilityFindInHereDelegateAdapterProvider);
    }
}
