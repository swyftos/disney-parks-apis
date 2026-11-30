package com.disney.wdpro.facilityui.fragments.detail.config;

import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.EventDatesDelegateAdapter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityDetailModule_ProvideEventDatesAdapterFactory implements Factory {
    private final Provider<EventDatesDelegateAdapter> eventDatesDelegateAdapterProvider;
    private final FacilityDetailModule module;

    public FacilityDetailModule_ProvideEventDatesAdapterFactory(FacilityDetailModule facilityDetailModule, Provider<EventDatesDelegateAdapter> provider) {
        this.module = facilityDetailModule;
        this.eventDatesDelegateAdapterProvider = provider;
    }

    public static FacilityDetailModule_ProvideEventDatesAdapterFactory create(FacilityDetailModule facilityDetailModule, Provider<EventDatesDelegateAdapter> provider) {
        return new FacilityDetailModule_ProvideEventDatesAdapterFactory(facilityDetailModule, provider);
    }

    public static DelegateAdapter provideInstance(FacilityDetailModule facilityDetailModule, Provider<EventDatesDelegateAdapter> provider) {
        return proxyProvideEventDatesAdapter(facilityDetailModule, provider.get());
    }

    public static DelegateAdapter proxyProvideEventDatesAdapter(FacilityDetailModule facilityDetailModule, EventDatesDelegateAdapter eventDatesDelegateAdapter) {
        return (DelegateAdapter) Preconditions.checkNotNull(facilityDetailModule.provideEventDatesAdapter(eventDatesDelegateAdapter), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public DelegateAdapter get() {
        return provideInstance(this.module, this.eventDatesDelegateAdapterProvider);
    }
}
