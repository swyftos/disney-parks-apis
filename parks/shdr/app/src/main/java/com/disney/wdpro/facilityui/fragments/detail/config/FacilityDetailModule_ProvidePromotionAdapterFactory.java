package com.disney.wdpro.facilityui.fragments.detail.config;

import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.PromotionDelegateAdapter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityDetailModule_ProvidePromotionAdapterFactory implements Factory {
    private final FacilityDetailModule module;
    private final Provider<PromotionDelegateAdapter> promotionDelegateAdapterProvider;

    public FacilityDetailModule_ProvidePromotionAdapterFactory(FacilityDetailModule facilityDetailModule, Provider<PromotionDelegateAdapter> provider) {
        this.module = facilityDetailModule;
        this.promotionDelegateAdapterProvider = provider;
    }

    public static FacilityDetailModule_ProvidePromotionAdapterFactory create(FacilityDetailModule facilityDetailModule, Provider<PromotionDelegateAdapter> provider) {
        return new FacilityDetailModule_ProvidePromotionAdapterFactory(facilityDetailModule, provider);
    }

    public static DelegateAdapter provideInstance(FacilityDetailModule facilityDetailModule, Provider<PromotionDelegateAdapter> provider) {
        return proxyProvidePromotionAdapter(facilityDetailModule, provider.get());
    }

    public static DelegateAdapter proxyProvidePromotionAdapter(FacilityDetailModule facilityDetailModule, PromotionDelegateAdapter promotionDelegateAdapter) {
        return (DelegateAdapter) Preconditions.checkNotNull(facilityDetailModule.providePromotionAdapter(promotionDelegateAdapter), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public DelegateAdapter get() {
        return provideInstance(this.module, this.promotionDelegateAdapterProvider);
    }
}
