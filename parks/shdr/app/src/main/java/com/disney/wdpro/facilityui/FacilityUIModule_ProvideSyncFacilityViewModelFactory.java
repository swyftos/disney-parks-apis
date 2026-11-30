package com.disney.wdpro.facilityui;

import android.content.Context;
import com.disney.wdpro.facility.business.AssembleFacilityApiClientImpl;
import com.disney.wdpro.facility.business.ScheduleApiClient;
import com.disney.wdpro.facility.dao.FacilityDAO;
import com.disney.wdpro.facilityui.sync.SyncFacilityViewModel;
import com.disney.wdpro.support.AppConfiguration;
import com.disney.wdpro.support.acp.ACPUtils;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityUIModule_ProvideSyncFacilityViewModelFactory implements Factory {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AppConfiguration> appConfigurationProvider;
    private final Provider<Context> appContextProvider;
    private final Provider<AssembleFacilityApiClientImpl> assembleFacilityApiClientProvider;
    private final Provider<FacilityDAO> facilityDaoProvider;
    private final FacilityUIModule module;
    private final Provider<ScheduleApiClient> scheduleApiClientProvider;

    public FacilityUIModule_ProvideSyncFacilityViewModelFactory(FacilityUIModule facilityUIModule, Provider<Context> provider, Provider<ScheduleApiClient> provider2, Provider<AssembleFacilityApiClientImpl> provider3, Provider<FacilityDAO> provider4, Provider<AppConfiguration> provider5, Provider<ACPUtils> provider6) {
        this.module = facilityUIModule;
        this.appContextProvider = provider;
        this.scheduleApiClientProvider = provider2;
        this.assembleFacilityApiClientProvider = provider3;
        this.facilityDaoProvider = provider4;
        this.appConfigurationProvider = provider5;
        this.acpUtilsProvider = provider6;
    }

    public static FacilityUIModule_ProvideSyncFacilityViewModelFactory create(FacilityUIModule facilityUIModule, Provider<Context> provider, Provider<ScheduleApiClient> provider2, Provider<AssembleFacilityApiClientImpl> provider3, Provider<FacilityDAO> provider4, Provider<AppConfiguration> provider5, Provider<ACPUtils> provider6) {
        return new FacilityUIModule_ProvideSyncFacilityViewModelFactory(facilityUIModule, provider, provider2, provider3, provider4, provider5, provider6);
    }

    public static SyncFacilityViewModel provideInstance(FacilityUIModule facilityUIModule, Provider<Context> provider, Provider<ScheduleApiClient> provider2, Provider<AssembleFacilityApiClientImpl> provider3, Provider<FacilityDAO> provider4, Provider<AppConfiguration> provider5, Provider<ACPUtils> provider6) {
        return proxyProvideSyncFacilityViewModel(facilityUIModule, provider.get(), provider2.get(), provider3.get(), provider4.get(), provider5.get(), provider6.get());
    }

    public static SyncFacilityViewModel proxyProvideSyncFacilityViewModel(FacilityUIModule facilityUIModule, Context context, ScheduleApiClient scheduleApiClient, AssembleFacilityApiClientImpl assembleFacilityApiClientImpl, FacilityDAO facilityDAO, AppConfiguration appConfiguration, ACPUtils aCPUtils) {
        return (SyncFacilityViewModel) Preconditions.checkNotNull(facilityUIModule.provideSyncFacilityViewModel(context, scheduleApiClient, assembleFacilityApiClientImpl, facilityDAO, appConfiguration, aCPUtils), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public SyncFacilityViewModel get() {
        return provideInstance(this.module, this.appContextProvider, this.scheduleApiClientProvider, this.assembleFacilityApiClientProvider, this.facilityDaoProvider, this.appConfigurationProvider, this.acpUtilsProvider);
    }
}
