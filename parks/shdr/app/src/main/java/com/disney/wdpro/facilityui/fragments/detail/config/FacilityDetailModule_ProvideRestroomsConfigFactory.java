package com.disney.wdpro.facilityui.fragments.detail.config;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityDetailModule_ProvideRestroomsConfigFactory implements Factory {
    private final Provider<GuestServiceDetailConfig> guestServiceDetailConfigProvider;
    private final FacilityDetailModule module;

    public FacilityDetailModule_ProvideRestroomsConfigFactory(FacilityDetailModule facilityDetailModule, Provider<GuestServiceDetailConfig> provider) {
        this.module = facilityDetailModule;
        this.guestServiceDetailConfigProvider = provider;
    }

    public static FacilityDetailModule_ProvideRestroomsConfigFactory create(FacilityDetailModule facilityDetailModule, Provider<GuestServiceDetailConfig> provider) {
        return new FacilityDetailModule_ProvideRestroomsConfigFactory(facilityDetailModule, provider);
    }

    public static DetailScreenConfig provideInstance(FacilityDetailModule facilityDetailModule, Provider<GuestServiceDetailConfig> provider) {
        return proxyProvideRestroomsConfig(facilityDetailModule, provider.get());
    }

    public static DetailScreenConfig proxyProvideRestroomsConfig(FacilityDetailModule facilityDetailModule, GuestServiceDetailConfig guestServiceDetailConfig) {
        return (DetailScreenConfig) Preconditions.checkNotNull(facilityDetailModule.provideRestroomsConfig(guestServiceDetailConfig), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public DetailScreenConfig get() {
        return provideInstance(this.module, this.guestServiceDetailConfigProvider);
    }
}
