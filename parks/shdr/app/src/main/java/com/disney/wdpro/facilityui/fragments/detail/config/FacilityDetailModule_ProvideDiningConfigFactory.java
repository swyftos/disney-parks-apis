package com.disney.wdpro.facilityui.fragments.detail.config;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityDetailModule_ProvideDiningConfigFactory implements Factory {
    private final Provider<DiningDetailConfig> diningDetailConfigProvider;
    private final FacilityDetailModule module;

    public FacilityDetailModule_ProvideDiningConfigFactory(FacilityDetailModule facilityDetailModule, Provider<DiningDetailConfig> provider) {
        this.module = facilityDetailModule;
        this.diningDetailConfigProvider = provider;
    }

    public static FacilityDetailModule_ProvideDiningConfigFactory create(FacilityDetailModule facilityDetailModule, Provider<DiningDetailConfig> provider) {
        return new FacilityDetailModule_ProvideDiningConfigFactory(facilityDetailModule, provider);
    }

    public static DetailScreenConfig provideInstance(FacilityDetailModule facilityDetailModule, Provider<DiningDetailConfig> provider) {
        return proxyProvideDiningConfig(facilityDetailModule, provider.get());
    }

    public static DetailScreenConfig proxyProvideDiningConfig(FacilityDetailModule facilityDetailModule, DiningDetailConfig diningDetailConfig) {
        return (DetailScreenConfig) Preconditions.checkNotNull(facilityDetailModule.provideDiningConfig(diningDetailConfig), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public DetailScreenConfig get() {
        return provideInstance(this.module, this.diningDetailConfigProvider);
    }
}
