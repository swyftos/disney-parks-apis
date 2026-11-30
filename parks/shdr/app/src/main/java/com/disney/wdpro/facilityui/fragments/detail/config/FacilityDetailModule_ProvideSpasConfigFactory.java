package com.disney.wdpro.facilityui.fragments.detail.config;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityDetailModule_ProvideSpasConfigFactory implements Factory {
    private final FacilityDetailModule module;
    private final Provider<SpaDetailConfig> spaDetailConfigProvider;

    public FacilityDetailModule_ProvideSpasConfigFactory(FacilityDetailModule facilityDetailModule, Provider<SpaDetailConfig> provider) {
        this.module = facilityDetailModule;
        this.spaDetailConfigProvider = provider;
    }

    public static FacilityDetailModule_ProvideSpasConfigFactory create(FacilityDetailModule facilityDetailModule, Provider<SpaDetailConfig> provider) {
        return new FacilityDetailModule_ProvideSpasConfigFactory(facilityDetailModule, provider);
    }

    public static DetailScreenConfig provideInstance(FacilityDetailModule facilityDetailModule, Provider<SpaDetailConfig> provider) {
        return proxyProvideSpasConfig(facilityDetailModule, provider.get());
    }

    public static DetailScreenConfig proxyProvideSpasConfig(FacilityDetailModule facilityDetailModule, SpaDetailConfig spaDetailConfig) {
        return (DetailScreenConfig) Preconditions.checkNotNull(facilityDetailModule.provideSpasConfig(spaDetailConfig), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public DetailScreenConfig get() {
        return provideInstance(this.module, this.spaDetailConfigProvider);
    }
}
