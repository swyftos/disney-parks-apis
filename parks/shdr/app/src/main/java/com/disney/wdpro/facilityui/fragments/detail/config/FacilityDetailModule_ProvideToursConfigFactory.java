package com.disney.wdpro.facilityui.fragments.detail.config;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityDetailModule_ProvideToursConfigFactory implements Factory {
    private final FacilityDetailModule module;
    private final Provider<TourDetailConfig> tourDetailConfigProvider;

    public FacilityDetailModule_ProvideToursConfigFactory(FacilityDetailModule facilityDetailModule, Provider<TourDetailConfig> provider) {
        this.module = facilityDetailModule;
        this.tourDetailConfigProvider = provider;
    }

    public static FacilityDetailModule_ProvideToursConfigFactory create(FacilityDetailModule facilityDetailModule, Provider<TourDetailConfig> provider) {
        return new FacilityDetailModule_ProvideToursConfigFactory(facilityDetailModule, provider);
    }

    public static DetailScreenConfig provideInstance(FacilityDetailModule facilityDetailModule, Provider<TourDetailConfig> provider) {
        return proxyProvideToursConfig(facilityDetailModule, provider.get());
    }

    public static DetailScreenConfig proxyProvideToursConfig(FacilityDetailModule facilityDetailModule, TourDetailConfig tourDetailConfig) {
        return (DetailScreenConfig) Preconditions.checkNotNull(facilityDetailModule.provideToursConfig(tourDetailConfig), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public DetailScreenConfig get() {
        return provideInstance(this.module, this.tourDetailConfigProvider);
    }
}
