package com.disney.wdpro.facilityui.fragments.detail.config;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityDetailModule_ProvideDSPBooingConfigFactory implements Factory {
    private final Provider<DSPBookingConfig> dspBookingConfigProvider;
    private final FacilityDetailModule module;

    public FacilityDetailModule_ProvideDSPBooingConfigFactory(FacilityDetailModule facilityDetailModule, Provider<DSPBookingConfig> provider) {
        this.module = facilityDetailModule;
        this.dspBookingConfigProvider = provider;
    }

    public static FacilityDetailModule_ProvideDSPBooingConfigFactory create(FacilityDetailModule facilityDetailModule, Provider<DSPBookingConfig> provider) {
        return new FacilityDetailModule_ProvideDSPBooingConfigFactory(facilityDetailModule, provider);
    }

    public static DetailScreenConfig provideInstance(FacilityDetailModule facilityDetailModule, Provider<DSPBookingConfig> provider) {
        return proxyProvideDSPBooingConfig(facilityDetailModule, provider.get());
    }

    public static DetailScreenConfig proxyProvideDSPBooingConfig(FacilityDetailModule facilityDetailModule, DSPBookingConfig dSPBookingConfig) {
        return (DetailScreenConfig) Preconditions.checkNotNull(facilityDetailModule.provideDSPBooingConfig(dSPBookingConfig), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public DetailScreenConfig get() {
        return provideInstance(this.module, this.dspBookingConfigProvider);
    }
}
