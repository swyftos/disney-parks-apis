package com.disney.wdpro.facilityui.fragments.detail.config;

import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.HotMerchandiseDelegateAdapter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityDetailModule_ProvideHotMerchandiseDelegateAdapterFactory implements Factory {
    private final Provider<HotMerchandiseDelegateAdapter> hotMerchandiseDelegateAdapterProvider;
    private final FacilityDetailModule module;

    public FacilityDetailModule_ProvideHotMerchandiseDelegateAdapterFactory(FacilityDetailModule facilityDetailModule, Provider<HotMerchandiseDelegateAdapter> provider) {
        this.module = facilityDetailModule;
        this.hotMerchandiseDelegateAdapterProvider = provider;
    }

    public static FacilityDetailModule_ProvideHotMerchandiseDelegateAdapterFactory create(FacilityDetailModule facilityDetailModule, Provider<HotMerchandiseDelegateAdapter> provider) {
        return new FacilityDetailModule_ProvideHotMerchandiseDelegateAdapterFactory(facilityDetailModule, provider);
    }

    public static DelegateAdapter provideInstance(FacilityDetailModule facilityDetailModule, Provider<HotMerchandiseDelegateAdapter> provider) {
        return proxyProvideHotMerchandiseDelegateAdapter(facilityDetailModule, provider.get());
    }

    public static DelegateAdapter proxyProvideHotMerchandiseDelegateAdapter(FacilityDetailModule facilityDetailModule, HotMerchandiseDelegateAdapter hotMerchandiseDelegateAdapter) {
        return (DelegateAdapter) Preconditions.checkNotNull(facilityDetailModule.provideHotMerchandiseDelegateAdapter(hotMerchandiseDelegateAdapter), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public DelegateAdapter get() {
        return provideInstance(this.module, this.hotMerchandiseDelegateAdapterProvider);
    }
}
