package com.disney.wdpro.facilityui.sync;

import android.app.Application;
import com.disney.wdpro.facility.business.AssembleFacilityApiClientImpl;
import com.disney.wdpro.facility.business.ScheduleApiClient;
import com.disney.wdpro.facility.dao.FacilityDAO;
import com.disney.wdpro.support.AppConfiguration;
import com.disney.wdpro.support.acp.ACPUtils;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class SyncFacilityViewModel_Factory implements Factory {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AppConfiguration> appConfigurationProvider;
    private final Provider<Application> applicationProvider;
    private final Provider<AssembleFacilityApiClientImpl> assembleFacilityApiClientProvider;
    private final Provider<FacilityDAO> facilityDaoProvider;
    private final Provider<ScheduleApiClient> scheduleApiClientProvider;

    public SyncFacilityViewModel_Factory(Provider<Application> provider, Provider<ScheduleApiClient> provider2, Provider<AssembleFacilityApiClientImpl> provider3, Provider<FacilityDAO> provider4, Provider<AppConfiguration> provider5, Provider<ACPUtils> provider6) {
        this.applicationProvider = provider;
        this.scheduleApiClientProvider = provider2;
        this.assembleFacilityApiClientProvider = provider3;
        this.facilityDaoProvider = provider4;
        this.appConfigurationProvider = provider5;
        this.acpUtilsProvider = provider6;
    }

    public static SyncFacilityViewModel_Factory create(Provider<Application> provider, Provider<ScheduleApiClient> provider2, Provider<AssembleFacilityApiClientImpl> provider3, Provider<FacilityDAO> provider4, Provider<AppConfiguration> provider5, Provider<ACPUtils> provider6) {
        return new SyncFacilityViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6);
    }

    public static SyncFacilityViewModel newSyncFacilityViewModel(Application application, ScheduleApiClient scheduleApiClient, AssembleFacilityApiClientImpl assembleFacilityApiClientImpl, FacilityDAO facilityDAO, AppConfiguration appConfiguration, ACPUtils aCPUtils) {
        return new SyncFacilityViewModel(application, scheduleApiClient, assembleFacilityApiClientImpl, facilityDAO, appConfiguration, aCPUtils);
    }

    public static SyncFacilityViewModel provideInstance(Provider<Application> provider, Provider<ScheduleApiClient> provider2, Provider<AssembleFacilityApiClientImpl> provider3, Provider<FacilityDAO> provider4, Provider<AppConfiguration> provider5, Provider<ACPUtils> provider6) {
        return new SyncFacilityViewModel(provider.get(), provider2.get(), provider3.get(), provider4.get(), provider5.get(), provider6.get());
    }

    @Override // javax.inject.Provider
    public SyncFacilityViewModel get() {
        return provideInstance(this.applicationProvider, this.scheduleApiClientProvider, this.assembleFacilityApiClientProvider, this.facilityDaoProvider, this.appConfigurationProvider, this.acpUtilsProvider);
    }
}
