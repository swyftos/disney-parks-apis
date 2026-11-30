package com.disney.wdpro.facilityui.fragments.detail.config;

import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.HotFoodDelegateAdapter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityDetailModule_ProvideHotFoodDelegateAdapterFactory implements Factory {
    private final Provider<HotFoodDelegateAdapter> hotFoodDelegateAdapterProvider;
    private final FacilityDetailModule module;

    public FacilityDetailModule_ProvideHotFoodDelegateAdapterFactory(FacilityDetailModule facilityDetailModule, Provider<HotFoodDelegateAdapter> provider) {
        this.module = facilityDetailModule;
        this.hotFoodDelegateAdapterProvider = provider;
    }

    public static FacilityDetailModule_ProvideHotFoodDelegateAdapterFactory create(FacilityDetailModule facilityDetailModule, Provider<HotFoodDelegateAdapter> provider) {
        return new FacilityDetailModule_ProvideHotFoodDelegateAdapterFactory(facilityDetailModule, provider);
    }

    public static DelegateAdapter provideInstance(FacilityDetailModule facilityDetailModule, Provider<HotFoodDelegateAdapter> provider) {
        return proxyProvideHotFoodDelegateAdapter(facilityDetailModule, provider.get());
    }

    public static DelegateAdapter proxyProvideHotFoodDelegateAdapter(FacilityDetailModule facilityDetailModule, HotFoodDelegateAdapter hotFoodDelegateAdapter) {
        return (DelegateAdapter) Preconditions.checkNotNull(facilityDetailModule.provideHotFoodDelegateAdapter(hotFoodDelegateAdapter), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public DelegateAdapter get() {
        return provideInstance(this.module, this.hotFoodDelegateAdapterProvider);
    }
}
