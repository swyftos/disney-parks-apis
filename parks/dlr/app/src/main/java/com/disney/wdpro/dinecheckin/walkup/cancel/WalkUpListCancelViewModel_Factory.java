package com.disney.wdpro.dinecheckin.walkup.cancel;

import com.disney.wdpro.commons.n;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dinecheckin.analytics.WalkUpAnalyticsHelper;
import com.disney.wdpro.dinecheckin.common.DispatcherProvider;
import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import com.disney.wdpro.dinecheckin.monitoring.cancel_walk_up.DineCheckInCancelWalkUpEventRecorder;
import com.disney.wdpro.dinecheckin.service.manager.DineWalkUpListDataStorageManager;
import com.disney.wdpro.dinecheckin.service.manager.DiningReservationWalkUpManager;
import com.disney.wdpro.httpclient.authentication.f;
import tk0.e;
import tk0.j;
import yn.z;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class WalkUpListCancelViewModel_Factory implements e<WalkUpListCancelViewModel> {
    private final j<n> appConfigurationProvider;
    private final j<f> authenticationManagerProvider;
    private final j<DineCheckInCopyProvider> copyProvider;
    private final j<DiningReservationWalkUpManager> diningReservationWalkUpManagerProvider;
    private final j<DispatcherProvider> dispatcherProvider;
    private final j<DineCheckInCancelWalkUpEventRecorder> eventRecorderProvider;
    private final j<z> mealPeriodRepositoryProvider;
    private final j<com.disney.wdpro.facilityui.manager.n> syncFacilityManagerProvider;
    private final j<x> timeProvider;
    private final j<WalkUpAnalyticsHelper> walkUpAnalyticsHelperProvider;
    private final j<DineWalkUpListDataStorageManager> walkUpCacheManagerProvider;

    private WalkUpListCancelViewModel_Factory(j<DiningReservationWalkUpManager> jVar, j<DineCheckInCopyProvider> jVar2, j<n> jVar3, j<WalkUpAnalyticsHelper> jVar4, j<com.disney.wdpro.facilityui.manager.n> jVar5, j<z> jVar6, j<x> jVar7, j<f> jVar8, j<DineWalkUpListDataStorageManager> jVar9, j<DispatcherProvider> jVar10, j<DineCheckInCancelWalkUpEventRecorder> jVar11) {
        this.diningReservationWalkUpManagerProvider = jVar;
        this.copyProvider = jVar2;
        this.appConfigurationProvider = jVar3;
        this.walkUpAnalyticsHelperProvider = jVar4;
        this.syncFacilityManagerProvider = jVar5;
        this.mealPeriodRepositoryProvider = jVar6;
        this.timeProvider = jVar7;
        this.authenticationManagerProvider = jVar8;
        this.walkUpCacheManagerProvider = jVar9;
        this.dispatcherProvider = jVar10;
        this.eventRecorderProvider = jVar11;
    }

    public static WalkUpListCancelViewModel_Factory create(j<DiningReservationWalkUpManager> jVar, j<DineCheckInCopyProvider> jVar2, j<n> jVar3, j<WalkUpAnalyticsHelper> jVar4, j<com.disney.wdpro.facilityui.manager.n> jVar5, j<z> jVar6, j<x> jVar7, j<f> jVar8, j<DineWalkUpListDataStorageManager> jVar9, j<DispatcherProvider> jVar10, j<DineCheckInCancelWalkUpEventRecorder> jVar11) {
        return new WalkUpListCancelViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static WalkUpListCancelViewModel newInstance(DiningReservationWalkUpManager diningReservationWalkUpManager, DineCheckInCopyProvider dineCheckInCopyProvider, n nVar, WalkUpAnalyticsHelper walkUpAnalyticsHelper, com.disney.wdpro.facilityui.manager.n nVar2, z zVar, x xVar, f fVar, DineWalkUpListDataStorageManager dineWalkUpListDataStorageManager, DispatcherProvider dispatcherProvider, DineCheckInCancelWalkUpEventRecorder dineCheckInCancelWalkUpEventRecorder) {
        return new WalkUpListCancelViewModel(diningReservationWalkUpManager, dineCheckInCopyProvider, nVar, walkUpAnalyticsHelper, nVar2, zVar, xVar, fVar, dineWalkUpListDataStorageManager, dispatcherProvider, dineCheckInCancelWalkUpEventRecorder);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WalkUpListCancelViewModel m175get() {
        return newInstance((DiningReservationWalkUpManager) this.diningReservationWalkUpManagerProvider.get(), (DineCheckInCopyProvider) this.copyProvider.get(), (n) this.appConfigurationProvider.get(), (WalkUpAnalyticsHelper) this.walkUpAnalyticsHelperProvider.get(), (com.disney.wdpro.facilityui.manager.n) this.syncFacilityManagerProvider.get(), (z) this.mealPeriodRepositoryProvider.get(), (x) this.timeProvider.get(), (f) this.authenticationManagerProvider.get(), (DineWalkUpListDataStorageManager) this.walkUpCacheManagerProvider.get(), (DispatcherProvider) this.dispatcherProvider.get(), (DineCheckInCancelWalkUpEventRecorder) this.eventRecorderProvider.get());
    }
}
