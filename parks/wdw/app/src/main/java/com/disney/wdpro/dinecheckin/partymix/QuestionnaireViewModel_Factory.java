package com.disney.wdpro.dinecheckin.partymix;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.dinecheckin.DineCheckInConfiguration;
import com.disney.wdpro.dinecheckin.analytics.MixedAnalyticsHelper;
import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import com.disney.wdpro.dinecheckin.common.use_cases.GetWalkUpWaitTimeTextUseCase;
import com.disney.wdpro.dinecheckin.model.CheckInSession;
import com.disney.wdpro.dinecheckin.monitoring.partymix.DineCheckInQuestionnaireEventRecorder;
import com.disney.wdpro.dinecheckin.resources.DateTimeResourceWrapper;
import com.disney.wdpro.service.business.DestinationCode;

/* JADX INFO: loaded from: classes36.dex */
public final class QuestionnaireViewModel_Factory implements jm0.e<QuestionnaireViewModel> {
    private final jm0.j<CheckInSession> checkInSessionProvider;
    private final jm0.j<DineCheckInConfiguration> configurationProvider;
    private final jm0.j<DineCheckInCopyProvider> copyProvider;
    private final jm0.j<DateTimeResourceWrapper> dateTimeResourceWrapperProvider;
    private final jm0.j<DestinationCode> destinationCodeProvider;
    private final jm0.j<DineCheckInQuestionnaireEventRecorder> eventRecorderProvider;
    private final jm0.j<GetWalkUpWaitTimeTextUseCase> getWalkUpWaitTimeTextUseCaseProvider;
    private final jm0.j<MixedAnalyticsHelper> mixedAnalyticsHelperProvider;
    private final jm0.j<x> timeProvider;

    private QuestionnaireViewModel_Factory(jm0.j<CheckInSession> jVar, jm0.j<DateTimeResourceWrapper> jVar2, jm0.j<MixedAnalyticsHelper> jVar3, jm0.j<DineCheckInCopyProvider> jVar4, jm0.j<x> jVar5, jm0.j<DestinationCode> jVar6, jm0.j<DineCheckInQuestionnaireEventRecorder> jVar7, jm0.j<DineCheckInConfiguration> jVar8, jm0.j<GetWalkUpWaitTimeTextUseCase> jVar9) {
        this.checkInSessionProvider = jVar;
        this.dateTimeResourceWrapperProvider = jVar2;
        this.mixedAnalyticsHelperProvider = jVar3;
        this.copyProvider = jVar4;
        this.timeProvider = jVar5;
        this.destinationCodeProvider = jVar6;
        this.eventRecorderProvider = jVar7;
        this.configurationProvider = jVar8;
        this.getWalkUpWaitTimeTextUseCaseProvider = jVar9;
    }

    public static QuestionnaireViewModel_Factory create(jm0.j<CheckInSession> jVar, jm0.j<DateTimeResourceWrapper> jVar2, jm0.j<MixedAnalyticsHelper> jVar3, jm0.j<DineCheckInCopyProvider> jVar4, jm0.j<x> jVar5, jm0.j<DestinationCode> jVar6, jm0.j<DineCheckInQuestionnaireEventRecorder> jVar7, jm0.j<DineCheckInConfiguration> jVar8, jm0.j<GetWalkUpWaitTimeTextUseCase> jVar9) {
        return new QuestionnaireViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static QuestionnaireViewModel newInstance(CheckInSession checkInSession, DateTimeResourceWrapper dateTimeResourceWrapper, MixedAnalyticsHelper mixedAnalyticsHelper, DineCheckInCopyProvider dineCheckInCopyProvider, x xVar, DestinationCode destinationCode, DineCheckInQuestionnaireEventRecorder dineCheckInQuestionnaireEventRecorder, DineCheckInConfiguration dineCheckInConfiguration, GetWalkUpWaitTimeTextUseCase getWalkUpWaitTimeTextUseCase) {
        return new QuestionnaireViewModel(checkInSession, dateTimeResourceWrapper, mixedAnalyticsHelper, dineCheckInCopyProvider, xVar, destinationCode, dineCheckInQuestionnaireEventRecorder, dineCheckInConfiguration, getWalkUpWaitTimeTextUseCase);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public QuestionnaireViewModel m150get() {
        return newInstance((CheckInSession) this.checkInSessionProvider.get(), (DateTimeResourceWrapper) this.dateTimeResourceWrapperProvider.get(), (MixedAnalyticsHelper) this.mixedAnalyticsHelperProvider.get(), (DineCheckInCopyProvider) this.copyProvider.get(), (x) this.timeProvider.get(), (DestinationCode) this.destinationCodeProvider.get(), (DineCheckInQuestionnaireEventRecorder) this.eventRecorderProvider.get(), (DineCheckInConfiguration) this.configurationProvider.get(), (GetWalkUpWaitTimeTextUseCase) this.getWalkUpWaitTimeTextUseCaseProvider.get());
    }
}
