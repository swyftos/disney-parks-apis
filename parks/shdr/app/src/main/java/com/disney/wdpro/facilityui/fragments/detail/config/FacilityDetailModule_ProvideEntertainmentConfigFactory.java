package com.disney.wdpro.facilityui.fragments.detail.config;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityDetailModule_ProvideEntertainmentConfigFactory implements Factory {
    private final Provider<EntertainmentDetailConfig> entertainmentDetailConfigProvider;
    private final FacilityDetailModule module;

    public FacilityDetailModule_ProvideEntertainmentConfigFactory(FacilityDetailModule facilityDetailModule, Provider<EntertainmentDetailConfig> provider) {
        this.module = facilityDetailModule;
        this.entertainmentDetailConfigProvider = provider;
    }

    public static FacilityDetailModule_ProvideEntertainmentConfigFactory create(FacilityDetailModule facilityDetailModule, Provider<EntertainmentDetailConfig> provider) {
        return new FacilityDetailModule_ProvideEntertainmentConfigFactory(facilityDetailModule, provider);
    }

    public static DetailScreenConfig provideInstance(FacilityDetailModule facilityDetailModule, Provider<EntertainmentDetailConfig> provider) {
        return proxyProvideEntertainmentConfig(facilityDetailModule, provider.get());
    }

    public static DetailScreenConfig proxyProvideEntertainmentConfig(FacilityDetailModule facilityDetailModule, EntertainmentDetailConfig entertainmentDetailConfig) {
        return (DetailScreenConfig) Preconditions.checkNotNull(facilityDetailModule.provideEntertainmentConfig(entertainmentDetailConfig), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public DetailScreenConfig get() {
        return provideInstance(this.module, this.entertainmentDetailConfigProvider);
    }
}
