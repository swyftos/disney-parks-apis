package com.disney.wdpro.facilityui.viewmodels;

import android.content.Context;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.monitor.ReachabilityMonitor;
import com.disney.wdpro.facilityui.fragments.FacilityConfig;
import com.disney.wdpro.facilityui.manager.FacilitySearchManager;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.facilityui.manager.FavoriteManager;
import com.disney.wdpro.facilityui.manager.MyPlanManager;
import com.disney.wdpro.facilityui.model.Property;
import com.disney.wdpro.facilityui.util.WaitTimesUpdateTask;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.support.acp.ACPUtils;
import com.squareup.otto.StickyEventBus;
import dagger.Lazy;
import dagger.internal.DoubleCheck;
import dagger.internal.Factory;
import java.util.List;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FinderViewModel_Factory implements Factory {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<Context> contextProvider;
    private final Provider<FacilityConfig> facilityConfigProvider;
    private final Provider<FacilityUIManager> facilityManagerProvider;
    private final Provider<FacilitySearchManager> facilitySearchManagerProvider;
    private final Provider<FavoriteManager> favoriteManagerProvider;
    private final Provider<MyPlanManager> myPlanManagerProvider;
    private final Provider<List<Property>> propertiesProvider;
    private final Provider<ReachabilityMonitor> reachabilityMonitorProvider;
    private final Provider<WaitTimesUpdateTask> waitTimesUpdateTaskLazyProvider;

    public FinderViewModel_Factory(Provider<Context> provider, Provider<StickyEventBus> provider2, Provider<FacilityUIManager> provider3, Provider<AuthenticationManager> provider4, Provider<FavoriteManager> provider5, Provider<MyPlanManager> provider6, Provider<List<Property>> provider7, Provider<FacilityConfig> provider8, Provider<ACPUtils> provider9, Provider<AnalyticsHelper> provider10, Provider<ReachabilityMonitor> provider11, Provider<WaitTimesUpdateTask> provider12, Provider<FacilitySearchManager> provider13) {
        this.contextProvider = provider;
        this.busProvider = provider2;
        this.facilityManagerProvider = provider3;
        this.authenticationManagerProvider = provider4;
        this.favoriteManagerProvider = provider5;
        this.myPlanManagerProvider = provider6;
        this.propertiesProvider = provider7;
        this.facilityConfigProvider = provider8;
        this.acpUtilsProvider = provider9;
        this.analyticsHelperProvider = provider10;
        this.reachabilityMonitorProvider = provider11;
        this.waitTimesUpdateTaskLazyProvider = provider12;
        this.facilitySearchManagerProvider = provider13;
    }

    public static FinderViewModel_Factory create(Provider<Context> provider, Provider<StickyEventBus> provider2, Provider<FacilityUIManager> provider3, Provider<AuthenticationManager> provider4, Provider<FavoriteManager> provider5, Provider<MyPlanManager> provider6, Provider<List<Property>> provider7, Provider<FacilityConfig> provider8, Provider<ACPUtils> provider9, Provider<AnalyticsHelper> provider10, Provider<ReachabilityMonitor> provider11, Provider<WaitTimesUpdateTask> provider12, Provider<FacilitySearchManager> provider13) {
        return new FinderViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13);
    }

    public static FinderViewModel newFinderViewModel(Context context, StickyEventBus stickyEventBus, FacilityUIManager facilityUIManager, AuthenticationManager authenticationManager, FavoriteManager favoriteManager, MyPlanManager myPlanManager, List<Property> list, FacilityConfig facilityConfig, ACPUtils aCPUtils, AnalyticsHelper analyticsHelper, ReachabilityMonitor reachabilityMonitor, Lazy lazy, FacilitySearchManager facilitySearchManager) {
        return new FinderViewModel(context, stickyEventBus, facilityUIManager, authenticationManager, favoriteManager, myPlanManager, list, facilityConfig, aCPUtils, analyticsHelper, reachabilityMonitor, lazy, facilitySearchManager);
    }

    public static FinderViewModel provideInstance(Provider<Context> provider, Provider<StickyEventBus> provider2, Provider<FacilityUIManager> provider3, Provider<AuthenticationManager> provider4, Provider<FavoriteManager> provider5, Provider<MyPlanManager> provider6, Provider<List<Property>> provider7, Provider<FacilityConfig> provider8, Provider<ACPUtils> provider9, Provider<AnalyticsHelper> provider10, Provider<ReachabilityMonitor> provider11, Provider<WaitTimesUpdateTask> provider12, Provider<FacilitySearchManager> provider13) {
        return new FinderViewModel(provider.get(), provider2.get(), provider3.get(), provider4.get(), provider5.get(), provider6.get(), provider7.get(), provider8.get(), provider9.get(), provider10.get(), provider11.get(), DoubleCheck.lazy(provider12), provider13.get());
    }

    @Override // javax.inject.Provider
    public FinderViewModel get() {
        return provideInstance(this.contextProvider, this.busProvider, this.facilityManagerProvider, this.authenticationManagerProvider, this.favoriteManagerProvider, this.myPlanManagerProvider, this.propertiesProvider, this.facilityConfigProvider, this.acpUtilsProvider, this.analyticsHelperProvider, this.reachabilityMonitorProvider, this.waitTimesUpdateTaskLazyProvider, this.facilitySearchManagerProvider);
    }
}
