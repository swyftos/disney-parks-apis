package com.disney.wdpro.facilityui.fragments.detail.config;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityDetailModule_ProvideEventsConfigFactory implements Factory {
    private final Provider<EventDetailConfig> eventDetailConfigProvider;
    private final FacilityDetailModule module;

    public FacilityDetailModule_ProvideEventsConfigFactory(FacilityDetailModule facilityDetailModule, Provider<EventDetailConfig> provider) {
        this.module = facilityDetailModule;
        this.eventDetailConfigProvider = provider;
    }

    public static FacilityDetailModule_ProvideEventsConfigFactory create(FacilityDetailModule facilityDetailModule, Provider<EventDetailConfig> provider) {
        return new FacilityDetailModule_ProvideEventsConfigFactory(facilityDetailModule, provider);
    }

    public static DetailScreenConfig provideInstance(FacilityDetailModule facilityDetailModule, Provider<EventDetailConfig> provider) {
        return proxyProvideEventsConfig(facilityDetailModule, provider.get());
    }

    public static DetailScreenConfig proxyProvideEventsConfig(FacilityDetailModule facilityDetailModule, EventDetailConfig eventDetailConfig) {
        return (DetailScreenConfig) Preconditions.checkNotNull(facilityDetailModule.provideEventsConfig(eventDetailConfig), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public DetailScreenConfig get() {
        return provideInstance(this.module, this.eventDetailConfigProvider);
    }
}
