package com.disney.wdpro.facilityui.fragments.detail.config;

import com.disney.wdpro.commons.monitor.LocationMonitor;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityDetailModule_ProvidePopularDetailConfigFactory implements Factory {
    private final Provider<FacilityUIManager> facilityUIManagerProvider;
    private final Provider<LocationMonitor> locationMonitorProvider;
    private final FacilityDetailModule module;
    private final Provider<PopularDetailConfig> popularDetailConfigProvider;

    public FacilityDetailModule_ProvidePopularDetailConfigFactory(FacilityDetailModule facilityDetailModule, Provider<PopularDetailConfig> provider, Provider<FacilityUIManager> provider2, Provider<LocationMonitor> provider3) {
        this.module = facilityDetailModule;
        this.popularDetailConfigProvider = provider;
        this.facilityUIManagerProvider = provider2;
        this.locationMonitorProvider = provider3;
    }

    public static FacilityDetailModule_ProvidePopularDetailConfigFactory create(FacilityDetailModule facilityDetailModule, Provider<PopularDetailConfig> provider, Provider<FacilityUIManager> provider2, Provider<LocationMonitor> provider3) {
        return new FacilityDetailModule_ProvidePopularDetailConfigFactory(facilityDetailModule, provider, provider2, provider3);
    }

    public static DetailScreenConfig provideInstance(FacilityDetailModule facilityDetailModule, Provider<PopularDetailConfig> provider, Provider<FacilityUIManager> provider2, Provider<LocationMonitor> provider3) {
        return proxyProvidePopularDetailConfig(facilityDetailModule, provider.get(), provider2.get(), provider3.get());
    }

    public static DetailScreenConfig proxyProvidePopularDetailConfig(FacilityDetailModule facilityDetailModule, PopularDetailConfig popularDetailConfig, FacilityUIManager facilityUIManager, LocationMonitor locationMonitor) {
        return (DetailScreenConfig) Preconditions.checkNotNull(facilityDetailModule.providePopularDetailConfig(popularDetailConfig, facilityUIManager, locationMonitor), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public DetailScreenConfig get() {
        return provideInstance(this.module, this.popularDetailConfigProvider, this.facilityUIManagerProvider, this.locationMonitorProvider);
    }
}
