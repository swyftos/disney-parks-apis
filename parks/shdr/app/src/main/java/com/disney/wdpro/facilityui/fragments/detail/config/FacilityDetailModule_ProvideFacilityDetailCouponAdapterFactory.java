package com.disney.wdpro.facilityui.fragments.detail.config;

import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.FacilityDetailCouponAdapter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityDetailModule_ProvideFacilityDetailCouponAdapterFactory implements Factory {
    private final Provider<FacilityDetailCouponAdapter> facilityDetailCouponAdapterProvider;
    private final FacilityDetailModule module;

    public FacilityDetailModule_ProvideFacilityDetailCouponAdapterFactory(FacilityDetailModule facilityDetailModule, Provider<FacilityDetailCouponAdapter> provider) {
        this.module = facilityDetailModule;
        this.facilityDetailCouponAdapterProvider = provider;
    }

    public static FacilityDetailModule_ProvideFacilityDetailCouponAdapterFactory create(FacilityDetailModule facilityDetailModule, Provider<FacilityDetailCouponAdapter> provider) {
        return new FacilityDetailModule_ProvideFacilityDetailCouponAdapterFactory(facilityDetailModule, provider);
    }

    public static DelegateAdapter provideInstance(FacilityDetailModule facilityDetailModule, Provider<FacilityDetailCouponAdapter> provider) {
        return proxyProvideFacilityDetailCouponAdapter(facilityDetailModule, provider.get());
    }

    public static DelegateAdapter proxyProvideFacilityDetailCouponAdapter(FacilityDetailModule facilityDetailModule, FacilityDetailCouponAdapter facilityDetailCouponAdapter) {
        return (DelegateAdapter) Preconditions.checkNotNull(facilityDetailModule.provideFacilityDetailCouponAdapter(facilityDetailCouponAdapter), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public DelegateAdapter get() {
        return provideInstance(this.module, this.facilityDetailCouponAdapterProvider);
    }
}
