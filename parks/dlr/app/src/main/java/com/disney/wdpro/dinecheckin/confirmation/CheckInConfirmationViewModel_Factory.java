package com.disney.wdpro.dinecheckin.confirmation;

import com.disney.wdpro.dinecheckin.analytics.MixedAnalyticsHelper;
import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import com.disney.wdpro.dinecheckin.common.use_cases.GetWalkUpWaitTimeTextUseCase;
import com.disney.wdpro.dinecheckin.model.CheckInSession;
import com.disney.wdpro.dinecheckin.monitoring.confirmation.DineCheckInConfirmationEventRecorder;
import com.disney.wdpro.dinecheckin.resources.DateTimeResourceWrapper;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class CheckInConfirmationViewModel_Factory implements tk0.e<CheckInConfirmationViewModel> {
    private final j<CheckInSession> checkInSessionProvider;
    private final j<DineCheckInCopyProvider> copyProvider;
    private final j<DateTimeResourceWrapper> dateTimeResourceWrapperProvider;
    private final j<DineCheckInConfirmationEventRecorder> eventRecorderProvider;
    private final j<GetWalkUpWaitTimeTextUseCase> getWalkUpWaitTimeTextUseCaseProvider;
    private final j<MixedAnalyticsHelper> mixedAnalyticsHelperProvider;

    private CheckInConfirmationViewModel_Factory(j<CheckInSession> jVar, j<DateTimeResourceWrapper> jVar2, j<MixedAnalyticsHelper> jVar3, j<DineCheckInConfirmationEventRecorder> jVar4, j<DineCheckInCopyProvider> jVar5, j<GetWalkUpWaitTimeTextUseCase> jVar6) {
        this.checkInSessionProvider = jVar;
        this.dateTimeResourceWrapperProvider = jVar2;
        this.mixedAnalyticsHelperProvider = jVar3;
        this.eventRecorderProvider = jVar4;
        this.copyProvider = jVar5;
        this.getWalkUpWaitTimeTextUseCaseProvider = jVar6;
    }

    public static CheckInConfirmationViewModel_Factory create(j<CheckInSession> jVar, j<DateTimeResourceWrapper> jVar2, j<MixedAnalyticsHelper> jVar3, j<DineCheckInConfirmationEventRecorder> jVar4, j<DineCheckInCopyProvider> jVar5, j<GetWalkUpWaitTimeTextUseCase> jVar6) {
        return new CheckInConfirmationViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static CheckInConfirmationViewModel newInstance(CheckInSession checkInSession, DateTimeResourceWrapper dateTimeResourceWrapper, MixedAnalyticsHelper mixedAnalyticsHelper, DineCheckInConfirmationEventRecorder dineCheckInConfirmationEventRecorder, DineCheckInCopyProvider dineCheckInCopyProvider, GetWalkUpWaitTimeTextUseCase getWalkUpWaitTimeTextUseCase) {
        return new CheckInConfirmationViewModel(checkInSession, dateTimeResourceWrapper, mixedAnalyticsHelper, dineCheckInConfirmationEventRecorder, dineCheckInCopyProvider, getWalkUpWaitTimeTextUseCase);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CheckInConfirmationViewModel m30get() {
        return newInstance((CheckInSession) this.checkInSessionProvider.get(), (DateTimeResourceWrapper) this.dateTimeResourceWrapperProvider.get(), (MixedAnalyticsHelper) this.mixedAnalyticsHelperProvider.get(), (DineCheckInConfirmationEventRecorder) this.eventRecorderProvider.get(), (DineCheckInCopyProvider) this.copyProvider.get(), (GetWalkUpWaitTimeTextUseCase) this.getWalkUpWaitTimeTextUseCaseProvider.get());
    }
}
