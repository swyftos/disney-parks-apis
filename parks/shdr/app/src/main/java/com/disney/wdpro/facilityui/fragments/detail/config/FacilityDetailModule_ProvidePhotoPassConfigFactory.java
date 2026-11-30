package com.disney.wdpro.facilityui.fragments.detail.config;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityDetailModule_ProvidePhotoPassConfigFactory implements Factory {
    private final FacilityDetailModule module;
    private final Provider<PhotoPassDetailConfig> photoPassDetailConfigProvider;

    public FacilityDetailModule_ProvidePhotoPassConfigFactory(FacilityDetailModule facilityDetailModule, Provider<PhotoPassDetailConfig> provider) {
        this.module = facilityDetailModule;
        this.photoPassDetailConfigProvider = provider;
    }

    public static FacilityDetailModule_ProvidePhotoPassConfigFactory create(FacilityDetailModule facilityDetailModule, Provider<PhotoPassDetailConfig> provider) {
        return new FacilityDetailModule_ProvidePhotoPassConfigFactory(facilityDetailModule, provider);
    }

    public static DetailScreenConfig provideInstance(FacilityDetailModule facilityDetailModule, Provider<PhotoPassDetailConfig> provider) {
        return proxyProvidePhotoPassConfig(facilityDetailModule, provider.get());
    }

    public static DetailScreenConfig proxyProvidePhotoPassConfig(FacilityDetailModule facilityDetailModule, PhotoPassDetailConfig photoPassDetailConfig) {
        return (DetailScreenConfig) Preconditions.checkNotNull(facilityDetailModule.providePhotoPassConfig(photoPassDetailConfig), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public DetailScreenConfig get() {
        return provideInstance(this.module, this.photoPassDetailConfigProvider);
    }
}
