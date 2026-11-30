package com.disney.wdpro.facilityui.fragments.detail.config;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityDetailModule_ProvideAttractionsConfigFactory implements Factory {
    private final Provider<AttractionDetailConfig> attractionDetailConfigProvider;
    private final FacilityDetailModule module;

    public FacilityDetailModule_ProvideAttractionsConfigFactory(FacilityDetailModule facilityDetailModule, Provider<AttractionDetailConfig> provider) {
        this.module = facilityDetailModule;
        this.attractionDetailConfigProvider = provider;
    }

    public static FacilityDetailModule_ProvideAttractionsConfigFactory create(FacilityDetailModule facilityDetailModule, Provider<AttractionDetailConfig> provider) {
        return new FacilityDetailModule_ProvideAttractionsConfigFactory(facilityDetailModule, provider);
    }

    public static DetailScreenConfig provideInstance(FacilityDetailModule facilityDetailModule, Provider<AttractionDetailConfig> provider) {
        return proxyProvideAttractionsConfig(facilityDetailModule, provider.get());
    }

    public static DetailScreenConfig proxyProvideAttractionsConfig(FacilityDetailModule facilityDetailModule, AttractionDetailConfig attractionDetailConfig) {
        return (DetailScreenConfig) Preconditions.checkNotNull(facilityDetailModule.provideAttractionsConfig(attractionDetailConfig), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public DetailScreenConfig get() {
        return provideInstance(this.module, this.attractionDetailConfigProvider);
    }
}
