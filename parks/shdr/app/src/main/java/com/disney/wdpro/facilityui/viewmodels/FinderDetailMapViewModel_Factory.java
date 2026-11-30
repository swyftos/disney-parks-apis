package com.disney.wdpro.facilityui.viewmodels;

import android.content.Context;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.facility.dao.FacilityDAO;
import com.disney.wdpro.facilityui.activities.dcs.manager.DCSServiceManager;
import com.disney.wdpro.facilityui.business.FacilityStatusRule;
import com.disney.wdpro.facilityui.manager.AssembleUpsellManager;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.facilityui.manager.MyPlanManager;
import com.disney.wdpro.facilityui.model.SchedulesAndWaitTimesWrapper;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.support.acp.ACPUtils;
import com.squareup.otto.StickyEventBus;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FinderDetailMapViewModel_Factory implements Factory {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AssembleUpsellManager> assembleUpsellManagerProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<Context> contextProvider;
    private final Provider<DCSServiceManager> dcsServiceManagerProvider;
    private final Provider<StickyEventBus> eventBusProvider;
    private final Provider<FacilityDAO> facilityDAOProvider;
    private final Provider<FacilityStatusRule> facilityStatusRuleProvider;
    private final Provider<FacilityUIManager> facilityUIManagerProvider;
    private final Provider<MyPlanManager> myPlanManagerProvider;
    private final Provider<SchedulesAndWaitTimesWrapper> schedulesAndWaitTimesWrapperProvider;

    public FinderDetailMapViewModel_Factory(Provider<Context> provider, Provider<StickyEventBus> provider2, Provider<FacilityDAO> provider3, Provider<FacilityStatusRule> provider4, Provider<SchedulesAndWaitTimesWrapper> provider5, Provider<FacilityUIManager> provider6, Provider<AssembleUpsellManager> provider7, Provider<ACPUtils> provider8, Provider<AuthenticationManager> provider9, Provider<DCSServiceManager> provider10, Provider<AnalyticsHelper> provider11, Provider<MyPlanManager> provider12) {
        this.contextProvider = provider;
        this.eventBusProvider = provider2;
        this.facilityDAOProvider = provider3;
        this.facilityStatusRuleProvider = provider4;
        this.schedulesAndWaitTimesWrapperProvider = provider5;
        this.facilityUIManagerProvider = provider6;
        this.assembleUpsellManagerProvider = provider7;
        this.acpUtilsProvider = provider8;
        this.authenticationManagerProvider = provider9;
        this.dcsServiceManagerProvider = provider10;
        this.analyticsHelperProvider = provider11;
        this.myPlanManagerProvider = provider12;
    }

    public static FinderDetailMapViewModel_Factory create(Provider<Context> provider, Provider<StickyEventBus> provider2, Provider<FacilityDAO> provider3, Provider<FacilityStatusRule> provider4, Provider<SchedulesAndWaitTimesWrapper> provider5, Provider<FacilityUIManager> provider6, Provider<AssembleUpsellManager> provider7, Provider<ACPUtils> provider8, Provider<AuthenticationManager> provider9, Provider<DCSServiceManager> provider10, Provider<AnalyticsHelper> provider11, Provider<MyPlanManager> provider12) {
        return new FinderDetailMapViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12);
    }

    public static FinderDetailMapViewModel newFinderDetailMapViewModel(Context context, StickyEventBus stickyEventBus, FacilityDAO facilityDAO, FacilityStatusRule facilityStatusRule, SchedulesAndWaitTimesWrapper schedulesAndWaitTimesWrapper, FacilityUIManager facilityUIManager, AssembleUpsellManager assembleUpsellManager, ACPUtils aCPUtils, AuthenticationManager authenticationManager, DCSServiceManager dCSServiceManager, AnalyticsHelper analyticsHelper, MyPlanManager myPlanManager) {
        return new FinderDetailMapViewModel(context, stickyEventBus, facilityDAO, facilityStatusRule, schedulesAndWaitTimesWrapper, facilityUIManager, assembleUpsellManager, aCPUtils, authenticationManager, dCSServiceManager, analyticsHelper, myPlanManager);
    }

    public static FinderDetailMapViewModel provideInstance(Provider<Context> provider, Provider<StickyEventBus> provider2, Provider<FacilityDAO> provider3, Provider<FacilityStatusRule> provider4, Provider<SchedulesAndWaitTimesWrapper> provider5, Provider<FacilityUIManager> provider6, Provider<AssembleUpsellManager> provider7, Provider<ACPUtils> provider8, Provider<AuthenticationManager> provider9, Provider<DCSServiceManager> provider10, Provider<AnalyticsHelper> provider11, Provider<MyPlanManager> provider12) {
        return new FinderDetailMapViewModel(provider.get(), provider2.get(), provider3.get(), provider4.get(), provider5.get(), provider6.get(), provider7.get(), provider8.get(), provider9.get(), provider10.get(), provider11.get(), provider12.get());
    }

    @Override // javax.inject.Provider
    public FinderDetailMapViewModel get() {
        return provideInstance(this.contextProvider, this.eventBusProvider, this.facilityDAOProvider, this.facilityStatusRuleProvider, this.schedulesAndWaitTimesWrapperProvider, this.facilityUIManagerProvider, this.assembleUpsellManagerProvider, this.acpUtilsProvider, this.authenticationManagerProvider, this.dcsServiceManagerProvider, this.analyticsHelperProvider, this.myPlanManagerProvider);
    }
}
