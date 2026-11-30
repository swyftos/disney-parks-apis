package com.disney.wdpro.facilityui.fragments.detail.config;

import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.PopularFoodDelegateAdapter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityDetailModule_ProvidePopularFoodDelegateAdapterFactory implements Factory {
    private final FacilityDetailModule module;
    private final Provider<PopularFoodDelegateAdapter> popularFoodDelegateAdapterProvider;

    public FacilityDetailModule_ProvidePopularFoodDelegateAdapterFactory(FacilityDetailModule facilityDetailModule, Provider<PopularFoodDelegateAdapter> provider) {
        this.module = facilityDetailModule;
        this.popularFoodDelegateAdapterProvider = provider;
    }

    public static FacilityDetailModule_ProvidePopularFoodDelegateAdapterFactory create(FacilityDetailModule facilityDetailModule, Provider<PopularFoodDelegateAdapter> provider) {
        return new FacilityDetailModule_ProvidePopularFoodDelegateAdapterFactory(facilityDetailModule, provider);
    }

    public static DelegateAdapter provideInstance(FacilityDetailModule facilityDetailModule, Provider<PopularFoodDelegateAdapter> provider) {
        return proxyProvidePopularFoodDelegateAdapter(facilityDetailModule, provider.get());
    }

    public static DelegateAdapter proxyProvidePopularFoodDelegateAdapter(FacilityDetailModule facilityDetailModule, PopularFoodDelegateAdapter popularFoodDelegateAdapter) {
        return (DelegateAdapter) Preconditions.checkNotNull(facilityDetailModule.providePopularFoodDelegateAdapter(popularFoodDelegateAdapter), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public DelegateAdapter get() {
        return provideInstance(this.module, this.popularFoodDelegateAdapterProvider);
    }
}
