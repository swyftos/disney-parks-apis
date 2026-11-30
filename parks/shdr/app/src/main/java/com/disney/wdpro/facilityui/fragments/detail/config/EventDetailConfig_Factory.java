package com.disney.wdpro.facilityui.fragments.detail.config;

import com.disney.wdpro.facilityui.fragments.detail.config.data.FacilityDetailsProvider;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class EventDetailConfig_Factory implements Factory {
    private final Provider<FacilityDetailsProvider> providerProvider;

    public EventDetailConfig_Factory(Provider<FacilityDetailsProvider> provider) {
        this.providerProvider = provider;
    }

    public static EventDetailConfig_Factory create(Provider<FacilityDetailsProvider> provider) {
        return new EventDetailConfig_Factory(provider);
    }

    public static EventDetailConfig newEventDetailConfig(FacilityDetailsProvider facilityDetailsProvider) {
        return new EventDetailConfig(facilityDetailsProvider);
    }

    public static EventDetailConfig provideInstance(Provider<FacilityDetailsProvider> provider) {
        return new EventDetailConfig(provider.get());
    }

    @Override // javax.inject.Provider
    public EventDetailConfig get() {
        return provideInstance(this.providerProvider);
    }
}
