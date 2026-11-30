package com.disney.wdpro.facilityui.fragments.detail.config;

import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.FacilityDiscountsDelegateAdapter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityDetailModule_ProvideDiscountsAdapterFactory implements Factory {
    private final Provider<FacilityDiscountsDelegateAdapter> facilityDiscountsDelegateAdapterProvider;
    private final FacilityDetailModule module;

    public FacilityDetailModule_ProvideDiscountsAdapterFactory(FacilityDetailModule facilityDetailModule, Provider<FacilityDiscountsDelegateAdapter> provider) {
        this.module = facilityDetailModule;
        this.facilityDiscountsDelegateAdapterProvider = provider;
    }

    public static FacilityDetailModule_ProvideDiscountsAdapterFactory create(FacilityDetailModule facilityDetailModule, Provider<FacilityDiscountsDelegateAdapter> provider) {
        return new FacilityDetailModule_ProvideDiscountsAdapterFactory(facilityDetailModule, provider);
    }

    public static DelegateAdapter provideInstance(FacilityDetailModule facilityDetailModule, Provider<FacilityDiscountsDelegateAdapter> provider) {
        return proxyProvideDiscountsAdapter(facilityDetailModule, provider.get());
    }

    public static DelegateAdapter proxyProvideDiscountsAdapter(FacilityDetailModule facilityDetailModule, FacilityDiscountsDelegateAdapter facilityDiscountsDelegateAdapter) {
        return (DelegateAdapter) Preconditions.checkNotNull(facilityDetailModule.provideDiscountsAdapter(facilityDiscountsDelegateAdapter), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public DelegateAdapter get() {
        return provideInstance(this.module, this.facilityDiscountsDelegateAdapterProvider);
    }
}
