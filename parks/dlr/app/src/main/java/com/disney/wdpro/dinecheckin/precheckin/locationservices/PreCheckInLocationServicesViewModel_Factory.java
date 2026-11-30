package com.disney.wdpro.dinecheckin.precheckin.locationservices;

import com.disney.wdpro.dinecheckin.analytics.CheckInAnalyticsHelper;
import com.disney.wdpro.dinecheckin.monitoring.geolocation.DineCheckInGeolocationEventRecorder;
import com.disney.wdpro.dinecheckin.precheckin.common.DinePreCheckInActivityNavigator;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class PreCheckInLocationServicesViewModel_Factory implements e<PreCheckInLocationServicesViewModel> {
    private final j<CheckInAnalyticsHelper> checkInAnalyticsHelperProvider;
    private final j<DineCheckInGeolocationEventRecorder> eventRecorderProvider;
    private final j<DinePreCheckInActivityNavigator> navigatorProvider;

    private PreCheckInLocationServicesViewModel_Factory(j<DinePreCheckInActivityNavigator> jVar, j<CheckInAnalyticsHelper> jVar2, j<DineCheckInGeolocationEventRecorder> jVar3) {
        this.navigatorProvider = jVar;
        this.checkInAnalyticsHelperProvider = jVar2;
        this.eventRecorderProvider = jVar3;
    }

    public static PreCheckInLocationServicesViewModel_Factory create(j<DinePreCheckInActivityNavigator> jVar, j<CheckInAnalyticsHelper> jVar2, j<DineCheckInGeolocationEventRecorder> jVar3) {
        return new PreCheckInLocationServicesViewModel_Factory(jVar, jVar2, jVar3);
    }

    public static PreCheckInLocationServicesViewModel newInstance(DinePreCheckInActivityNavigator dinePreCheckInActivityNavigator, CheckInAnalyticsHelper checkInAnalyticsHelper, DineCheckInGeolocationEventRecorder dineCheckInGeolocationEventRecorder) {
        return new PreCheckInLocationServicesViewModel(dinePreCheckInActivityNavigator, checkInAnalyticsHelper, dineCheckInGeolocationEventRecorder);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PreCheckInLocationServicesViewModel m160get() {
        return newInstance((DinePreCheckInActivityNavigator) this.navigatorProvider.get(), (CheckInAnalyticsHelper) this.checkInAnalyticsHelperProvider.get(), (DineCheckInGeolocationEventRecorder) this.eventRecorderProvider.get());
    }
}
