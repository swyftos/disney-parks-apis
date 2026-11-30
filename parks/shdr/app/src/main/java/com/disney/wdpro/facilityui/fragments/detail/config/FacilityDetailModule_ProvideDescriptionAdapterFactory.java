package com.disney.wdpro.facilityui.fragments.detail.config;

import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.FacilityDescriptionDelegateAdapter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityDetailModule_ProvideDescriptionAdapterFactory implements Factory {
    private final Provider<FacilityDescriptionDelegateAdapter> facilityDescriptionDelegateAdapterProvider;
    private final FacilityDetailModule module;

    public FacilityDetailModule_ProvideDescriptionAdapterFactory(FacilityDetailModule facilityDetailModule, Provider<FacilityDescriptionDelegateAdapter> provider) {
        this.module = facilityDetailModule;
        this.facilityDescriptionDelegateAdapterProvider = provider;
    }

    public static FacilityDetailModule_ProvideDescriptionAdapterFactory create(FacilityDetailModule facilityDetailModule, Provider<FacilityDescriptionDelegateAdapter> provider) {
        return new FacilityDetailModule_ProvideDescriptionAdapterFactory(facilityDetailModule, provider);
    }

    public static DelegateAdapter provideInstance(FacilityDetailModule facilityDetailModule, Provider<FacilityDescriptionDelegateAdapter> provider) {
        return proxyProvideDescriptionAdapter(facilityDetailModule, provider.get());
    }

    public static DelegateAdapter proxyProvideDescriptionAdapter(FacilityDetailModule facilityDetailModule, FacilityDescriptionDelegateAdapter facilityDescriptionDelegateAdapter) {
        return (DelegateAdapter) Preconditions.checkNotNull(facilityDetailModule.provideDescriptionAdapter(facilityDescriptionDelegateAdapter), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public DelegateAdapter get() {
        return provideInstance(this.module, this.facilityDescriptionDelegateAdapterProvider);
    }
}
