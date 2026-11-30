package com.disney.wdpro.facilityui.fragments.detail.config;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityDetailModule_ProvideHotelsConfigFactory implements Factory {
    private final Provider<HotelDetailConfig> hotelDetailConfigProvider;
    private final FacilityDetailModule module;

    public FacilityDetailModule_ProvideHotelsConfigFactory(FacilityDetailModule facilityDetailModule, Provider<HotelDetailConfig> provider) {
        this.module = facilityDetailModule;
        this.hotelDetailConfigProvider = provider;
    }

    public static FacilityDetailModule_ProvideHotelsConfigFactory create(FacilityDetailModule facilityDetailModule, Provider<HotelDetailConfig> provider) {
        return new FacilityDetailModule_ProvideHotelsConfigFactory(facilityDetailModule, provider);
    }

    public static DetailScreenConfig provideInstance(FacilityDetailModule facilityDetailModule, Provider<HotelDetailConfig> provider) {
        return proxyProvideHotelsConfig(facilityDetailModule, provider.get());
    }

    public static DetailScreenConfig proxyProvideHotelsConfig(FacilityDetailModule facilityDetailModule, HotelDetailConfig hotelDetailConfig) {
        return (DetailScreenConfig) Preconditions.checkNotNull(facilityDetailModule.provideHotelsConfig(hotelDetailConfig), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public DetailScreenConfig get() {
        return provideInstance(this.module, this.hotelDetailConfigProvider);
    }
}
