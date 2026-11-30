package com.disney.wdpro.facilityui.fragments.detail.config;

import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.FacilityDisneyFastPassServiceDelegateAdapter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityDetailModule_ProvideFastPassServiceAdapterFactory implements Factory {
    private final Provider<FacilityDisneyFastPassServiceDelegateAdapter> disneyFastPassServiceDelegateAdapterProvider;
    private final FacilityDetailModule module;

    public FacilityDetailModule_ProvideFastPassServiceAdapterFactory(FacilityDetailModule facilityDetailModule, Provider<FacilityDisneyFastPassServiceDelegateAdapter> provider) {
        this.module = facilityDetailModule;
        this.disneyFastPassServiceDelegateAdapterProvider = provider;
    }

    public static FacilityDetailModule_ProvideFastPassServiceAdapterFactory create(FacilityDetailModule facilityDetailModule, Provider<FacilityDisneyFastPassServiceDelegateAdapter> provider) {
        return new FacilityDetailModule_ProvideFastPassServiceAdapterFactory(facilityDetailModule, provider);
    }

    public static DelegateAdapter provideInstance(FacilityDetailModule facilityDetailModule, Provider<FacilityDisneyFastPassServiceDelegateAdapter> provider) {
        return proxyProvideFastPassServiceAdapter(facilityDetailModule, provider.get());
    }

    public static DelegateAdapter proxyProvideFastPassServiceAdapter(FacilityDetailModule facilityDetailModule, FacilityDisneyFastPassServiceDelegateAdapter facilityDisneyFastPassServiceDelegateAdapter) {
        return (DelegateAdapter) Preconditions.checkNotNull(facilityDetailModule.provideFastPassServiceAdapter(facilityDisneyFastPassServiceDelegateAdapter), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public DelegateAdapter get() {
        return provideInstance(this.module, this.disneyFastPassServiceDelegateAdapterProvider);
    }
}
