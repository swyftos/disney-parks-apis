package com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.manager;

import android.app.Application;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.dlr.fastpass_lib.common.model.DLRFastPassFeatureToggle;
import com.disney.wdpro.dlr.fastpass_lib.common.service.DLRFastPassApiClient;
import com.disney.wdpro.facility.business.DSPScheduleApiClient;
import com.disney.wdpro.facility.dao.FacilityDAO;
import com.disney.wdpro.facilityui.business.FacilityLocationRule;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.guestphotolib.model.GuestPhotoEnvironment;
import com.disney.wdpro.guestphotolib.services.GuestPhotoApiClient;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class SHDRStandByPassManager_Factory implements Factory {
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<Application> contextProvider;
    private final Provider<DLRFastPassFeatureToggle> dlrFeatureToggleProvider;
    private final Provider<DSPScheduleApiClient> dspScheduleApiClientProvider;
    private final Provider<FacilityDAO> facilityDAOProvider;
    private final Provider<FacilityLocationRule> facilityLocationRuleProvider;
    private final Provider<FacilityUIManager> facilityUIManagerProvider;
    private final Provider<GuestPhotoApiClient> guestPhotoApiClientProvider;
    private final Provider<GuestPhotoEnvironment> guestPhotoEnvironmentProvider;
    private final Provider<DLRFastPassApiClient> standByPassApiClientProvider;
    private final Provider<Time> timeProvider;

    public SHDRStandByPassManager_Factory(Provider<Application> provider, Provider<DLRFastPassApiClient> provider2, Provider<GuestPhotoApiClient> provider3, Provider<GuestPhotoEnvironment> provider4, Provider<DLRFastPassFeatureToggle> provider5, Provider<AuthenticationManager> provider6, Provider<Time> provider7, Provider<FacilityDAO> provider8, Provider<FacilityUIManager> provider9, Provider<FacilityLocationRule> provider10, Provider<DSPScheduleApiClient> provider11) {
        this.contextProvider = provider;
        this.standByPassApiClientProvider = provider2;
        this.guestPhotoApiClientProvider = provider3;
        this.guestPhotoEnvironmentProvider = provider4;
        this.dlrFeatureToggleProvider = provider5;
        this.authenticationManagerProvider = provider6;
        this.timeProvider = provider7;
        this.facilityDAOProvider = provider8;
        this.facilityUIManagerProvider = provider9;
        this.facilityLocationRuleProvider = provider10;
        this.dspScheduleApiClientProvider = provider11;
    }

    public static SHDRStandByPassManager_Factory create(Provider<Application> provider, Provider<DLRFastPassApiClient> provider2, Provider<GuestPhotoApiClient> provider3, Provider<GuestPhotoEnvironment> provider4, Provider<DLRFastPassFeatureToggle> provider5, Provider<AuthenticationManager> provider6, Provider<Time> provider7, Provider<FacilityDAO> provider8, Provider<FacilityUIManager> provider9, Provider<FacilityLocationRule> provider10, Provider<DSPScheduleApiClient> provider11) {
        return new SHDRStandByPassManager_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11);
    }

    public static SHDRStandByPassManager newSHDRStandByPassManager(Application application, DLRFastPassApiClient dLRFastPassApiClient, GuestPhotoApiClient guestPhotoApiClient, GuestPhotoEnvironment guestPhotoEnvironment, DLRFastPassFeatureToggle dLRFastPassFeatureToggle, AuthenticationManager authenticationManager, Time time, FacilityDAO facilityDAO, FacilityUIManager facilityUIManager, FacilityLocationRule facilityLocationRule, DSPScheduleApiClient dSPScheduleApiClient) {
        return new SHDRStandByPassManager(application, dLRFastPassApiClient, guestPhotoApiClient, guestPhotoEnvironment, dLRFastPassFeatureToggle, authenticationManager, time, facilityDAO, facilityUIManager, facilityLocationRule, dSPScheduleApiClient);
    }

    public static SHDRStandByPassManager provideInstance(Provider<Application> provider, Provider<DLRFastPassApiClient> provider2, Provider<GuestPhotoApiClient> provider3, Provider<GuestPhotoEnvironment> provider4, Provider<DLRFastPassFeatureToggle> provider5, Provider<AuthenticationManager> provider6, Provider<Time> provider7, Provider<FacilityDAO> provider8, Provider<FacilityUIManager> provider9, Provider<FacilityLocationRule> provider10, Provider<DSPScheduleApiClient> provider11) {
        return new SHDRStandByPassManager(provider.get(), provider2.get(), provider3.get(), provider4.get(), provider5.get(), provider6.get(), provider7.get(), provider8.get(), provider9.get(), provider10.get(), provider11.get());
    }

    @Override // javax.inject.Provider
    public SHDRStandByPassManager get() {
        return provideInstance(this.contextProvider, this.standByPassApiClientProvider, this.guestPhotoApiClientProvider, this.guestPhotoEnvironmentProvider, this.dlrFeatureToggleProvider, this.authenticationManagerProvider, this.timeProvider, this.facilityDAOProvider, this.facilityUIManagerProvider, this.facilityLocationRuleProvider, this.dspScheduleApiClientProvider);
    }
}
