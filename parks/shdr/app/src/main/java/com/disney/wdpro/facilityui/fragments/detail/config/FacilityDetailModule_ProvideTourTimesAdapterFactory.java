package com.disney.wdpro.facilityui.fragments.detail.config;

import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.TourTimesDelegateAdapter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityDetailModule_ProvideTourTimesAdapterFactory implements Factory {
    private final FacilityDetailModule module;
    private final Provider<TourTimesDelegateAdapter> tourTimesDelegateAdapterProvider;

    public FacilityDetailModule_ProvideTourTimesAdapterFactory(FacilityDetailModule facilityDetailModule, Provider<TourTimesDelegateAdapter> provider) {
        this.module = facilityDetailModule;
        this.tourTimesDelegateAdapterProvider = provider;
    }

    public static FacilityDetailModule_ProvideTourTimesAdapterFactory create(FacilityDetailModule facilityDetailModule, Provider<TourTimesDelegateAdapter> provider) {
        return new FacilityDetailModule_ProvideTourTimesAdapterFactory(facilityDetailModule, provider);
    }

    public static DelegateAdapter provideInstance(FacilityDetailModule facilityDetailModule, Provider<TourTimesDelegateAdapter> provider) {
        return proxyProvideTourTimesAdapter(facilityDetailModule, provider.get());
    }

    public static DelegateAdapter proxyProvideTourTimesAdapter(FacilityDetailModule facilityDetailModule, TourTimesDelegateAdapter tourTimesDelegateAdapter) {
        return (DelegateAdapter) Preconditions.checkNotNull(facilityDetailModule.provideTourTimesAdapter(tourTimesDelegateAdapter), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public DelegateAdapter get() {
        return provideInstance(this.module, this.tourTimesDelegateAdapterProvider);
    }
}
