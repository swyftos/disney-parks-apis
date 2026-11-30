package com.disney.wdpro.dinecheckin.checkin;

import com.disney.wdpro.commons.n;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dinecheckin.analytics.CheckInEventHelper;
import com.disney.wdpro.dinecheckin.analytics.MixedAnalyticsHelper;
import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import com.disney.wdpro.dinecheckin.model.CheckInSession;
import com.disney.wdpro.dinecheckin.monitoring.partymix.DineCheckInQuestionnaireEventRecorder;
import com.disney.wdpro.dinecheckin.resources.DateTimeResourceWrapper;
import com.disney.wdpro.dinecheckin.service.manager.CheckInApiManager;
import com.disney.wdpro.dinecheckin.service.manager.DineWalkUpListDataStorageManager;
import com.disney.wdpro.dinecheckin.service.manager.DiningReservationWalkUpManager;
import tk0.j;
import yn.z;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DineCheckInActivityViewModel_Factory implements tk0.e<DineCheckInActivityViewModel> {
    private final j<n> appConfigurationProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<CheckInApiManager> checkInApiManagerProvider;
    private final j<CheckInSession> checkInSessionProvider;
    private final j<DineCheckInCopyProvider> copyProvider;
    private final j<DateTimeResourceWrapper> dateTimeResourceWrapperProvider;
    private final j<DineWalkUpListDataStorageManager> dineWalkUpListDataStorageManagerProvider;
    private final j<CheckInEventHelper> eventHelperProvider;
    private final j<z> mealPeriodRepositoryProvider;
    private final j<MixedAnalyticsHelper> mixedAnalyticsHelperProvider;
    private final j<DineCheckInActivityNavigator> navigatorProvider;
    private final j<DineCheckInQuestionnaireEventRecorder> questionnaireEventRecorderProvider;
    private final j<com.disney.wdpro.facilityui.manager.n> syncFacilityManagerProvider;
    private final j<x> timeProvider;
    private final j<DiningReservationWalkUpManager> walkUpManagerProvider;

    private DineCheckInActivityViewModel_Factory(j<DineCheckInActivityNavigator> jVar, j<CheckInEventHelper> jVar2, j<CheckInSession> jVar3, j<CheckInApiManager> jVar4, j<DateTimeResourceWrapper> jVar5, j<DiningReservationWalkUpManager> jVar6, j<com.disney.wdpro.httpclient.authentication.f> jVar7, j<com.disney.wdpro.facilityui.manager.n> jVar8, j<z> jVar9, j<x> jVar10, j<MixedAnalyticsHelper> jVar11, j<n> jVar12, j<DineWalkUpListDataStorageManager> jVar13, j<DineCheckInQuestionnaireEventRecorder> jVar14, j<DineCheckInCopyProvider> jVar15) {
        this.navigatorProvider = jVar;
        this.eventHelperProvider = jVar2;
        this.checkInSessionProvider = jVar3;
        this.checkInApiManagerProvider = jVar4;
        this.dateTimeResourceWrapperProvider = jVar5;
        this.walkUpManagerProvider = jVar6;
        this.authenticationManagerProvider = jVar7;
        this.syncFacilityManagerProvider = jVar8;
        this.mealPeriodRepositoryProvider = jVar9;
        this.timeProvider = jVar10;
        this.mixedAnalyticsHelperProvider = jVar11;
        this.appConfigurationProvider = jVar12;
        this.dineWalkUpListDataStorageManagerProvider = jVar13;
        this.questionnaireEventRecorderProvider = jVar14;
        this.copyProvider = jVar15;
    }

    public static DineCheckInActivityViewModel_Factory create(j<DineCheckInActivityNavigator> jVar, j<CheckInEventHelper> jVar2, j<CheckInSession> jVar3, j<CheckInApiManager> jVar4, j<DateTimeResourceWrapper> jVar5, j<DiningReservationWalkUpManager> jVar6, j<com.disney.wdpro.httpclient.authentication.f> jVar7, j<com.disney.wdpro.facilityui.manager.n> jVar8, j<z> jVar9, j<x> jVar10, j<MixedAnalyticsHelper> jVar11, j<n> jVar12, j<DineWalkUpListDataStorageManager> jVar13, j<DineCheckInQuestionnaireEventRecorder> jVar14, j<DineCheckInCopyProvider> jVar15) {
        return new DineCheckInActivityViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15);
    }

    public static DineCheckInActivityViewModel newInstance(DineCheckInActivityNavigator dineCheckInActivityNavigator, CheckInEventHelper checkInEventHelper, CheckInSession checkInSession, CheckInApiManager checkInApiManager, DateTimeResourceWrapper dateTimeResourceWrapper, DiningReservationWalkUpManager diningReservationWalkUpManager, com.disney.wdpro.httpclient.authentication.f fVar, com.disney.wdpro.facilityui.manager.n nVar, z zVar, x xVar, MixedAnalyticsHelper mixedAnalyticsHelper, n nVar2, DineWalkUpListDataStorageManager dineWalkUpListDataStorageManager, DineCheckInQuestionnaireEventRecorder dineCheckInQuestionnaireEventRecorder, DineCheckInCopyProvider dineCheckInCopyProvider) {
        return new DineCheckInActivityViewModel(dineCheckInActivityNavigator, checkInEventHelper, checkInSession, checkInApiManager, dateTimeResourceWrapper, diningReservationWalkUpManager, fVar, nVar, zVar, xVar, mixedAnalyticsHelper, nVar2, dineWalkUpListDataStorageManager, dineCheckInQuestionnaireEventRecorder, dineCheckInCopyProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DineCheckInActivityViewModel m9get() {
        return newInstance((DineCheckInActivityNavigator) this.navigatorProvider.get(), (CheckInEventHelper) this.eventHelperProvider.get(), (CheckInSession) this.checkInSessionProvider.get(), (CheckInApiManager) this.checkInApiManagerProvider.get(), (DateTimeResourceWrapper) this.dateTimeResourceWrapperProvider.get(), (DiningReservationWalkUpManager) this.walkUpManagerProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (com.disney.wdpro.facilityui.manager.n) this.syncFacilityManagerProvider.get(), (z) this.mealPeriodRepositoryProvider.get(), (x) this.timeProvider.get(), (MixedAnalyticsHelper) this.mixedAnalyticsHelperProvider.get(), (n) this.appConfigurationProvider.get(), (DineWalkUpListDataStorageManager) this.dineWalkUpListDataStorageManagerProvider.get(), (DineCheckInQuestionnaireEventRecorder) this.questionnaireEventRecorderProvider.get(), (DineCheckInCopyProvider) this.copyProvider.get());
    }
}
