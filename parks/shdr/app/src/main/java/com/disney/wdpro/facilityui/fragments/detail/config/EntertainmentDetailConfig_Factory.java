package com.disney.wdpro.facilityui.fragments.detail.config;

import com.disney.wdpro.facilityui.fragments.FacilityConfig;
import com.disney.wdpro.facilityui.fragments.detail.config.data.FacilityDetailsProvider;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.facilityui.model.SchedulesAndWaitTimesWrapper;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class EntertainmentDetailConfig_Factory implements Factory {
    private final Provider<FacilityConfig> facilityConfigProvider;
    private final Provider<FacilityUIManager> facilityUIManagerProvider;
    private final Provider<FacilityDetailsProvider> providerProvider;
    private final Provider<SchedulesAndWaitTimesWrapper> schedulesAndWaitTimesWrapperProvider;

    public EntertainmentDetailConfig_Factory(Provider<FacilityConfig> provider, Provider<FacilityDetailsProvider> provider2, Provider<SchedulesAndWaitTimesWrapper> provider3, Provider<FacilityUIManager> provider4) {
        this.facilityConfigProvider = provider;
        this.providerProvider = provider2;
        this.schedulesAndWaitTimesWrapperProvider = provider3;
        this.facilityUIManagerProvider = provider4;
    }

    public static EntertainmentDetailConfig_Factory create(Provider<FacilityConfig> provider, Provider<FacilityDetailsProvider> provider2, Provider<SchedulesAndWaitTimesWrapper> provider3, Provider<FacilityUIManager> provider4) {
        return new EntertainmentDetailConfig_Factory(provider, provider2, provider3, provider4);
    }

    public static EntertainmentDetailConfig newEntertainmentDetailConfig(FacilityConfig facilityConfig, FacilityDetailsProvider facilityDetailsProvider, SchedulesAndWaitTimesWrapper schedulesAndWaitTimesWrapper, FacilityUIManager facilityUIManager) {
        return new EntertainmentDetailConfig(facilityConfig, facilityDetailsProvider, schedulesAndWaitTimesWrapper, facilityUIManager);
    }

    public static EntertainmentDetailConfig provideInstance(Provider<FacilityConfig> provider, Provider<FacilityDetailsProvider> provider2, Provider<SchedulesAndWaitTimesWrapper> provider3, Provider<FacilityUIManager> provider4) {
        return new EntertainmentDetailConfig(provider.get(), provider2.get(), provider3.get(), provider4.get());
    }

    @Override // javax.inject.Provider
    public EntertainmentDetailConfig get() {
        return provideInstance(this.facilityConfigProvider, this.providerProvider, this.schedulesAndWaitTimesWrapperProvider, this.facilityUIManagerProvider);
    }
}
