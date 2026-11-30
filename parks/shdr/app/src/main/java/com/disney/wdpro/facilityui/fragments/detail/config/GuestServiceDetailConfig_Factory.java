package com.disney.wdpro.facilityui.fragments.detail.config;

import com.disney.wdpro.facilityui.fragments.detail.config.data.FacilityDetailsProvider;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class GuestServiceDetailConfig_Factory implements Factory {
    private final Provider<FacilityDetailsProvider> providerProvider;

    public GuestServiceDetailConfig_Factory(Provider<FacilityDetailsProvider> provider) {
        this.providerProvider = provider;
    }

    public static GuestServiceDetailConfig_Factory create(Provider<FacilityDetailsProvider> provider) {
        return new GuestServiceDetailConfig_Factory(provider);
    }

    public static GuestServiceDetailConfig newGuestServiceDetailConfig(FacilityDetailsProvider facilityDetailsProvider) {
        return new GuestServiceDetailConfig(facilityDetailsProvider);
    }

    public static GuestServiceDetailConfig provideInstance(Provider<FacilityDetailsProvider> provider) {
        return new GuestServiceDetailConfig(provider.get());
    }

    @Override // javax.inject.Provider
    public GuestServiceDetailConfig get() {
        return provideInstance(this.providerProvider);
    }
}
