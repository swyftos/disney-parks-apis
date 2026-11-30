package com.disney.wdpro.dinecheckin.checkin.di;

import com.disney.wdpro.dinecheckin.monitoring.partymix.DineCheckInQuestionnaireEventRecorder;
import com.disney.wdpro.dinecheckin.monitoring.partymix.DineCheckInQuestionnaireEventRecorderImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class CheckInActivityModule_ProvideConfirmationEventRecorderFactory implements e<DineCheckInQuestionnaireEventRecorder> {
    private final j<DineCheckInQuestionnaireEventRecorderImpl> implProvider;
    private final CheckInActivityModule module;

    private CheckInActivityModule_ProvideConfirmationEventRecorderFactory(CheckInActivityModule checkInActivityModule, j<DineCheckInQuestionnaireEventRecorderImpl> jVar) {
        this.module = checkInActivityModule;
        this.implProvider = jVar;
    }

    public static CheckInActivityModule_ProvideConfirmationEventRecorderFactory create(CheckInActivityModule checkInActivityModule, j<DineCheckInQuestionnaireEventRecorderImpl> jVar) {
        return new CheckInActivityModule_ProvideConfirmationEventRecorderFactory(checkInActivityModule, jVar);
    }

    public static DineCheckInQuestionnaireEventRecorder provideConfirmationEventRecorder(CheckInActivityModule checkInActivityModule, DineCheckInQuestionnaireEventRecorderImpl dineCheckInQuestionnaireEventRecorderImpl) {
        return (DineCheckInQuestionnaireEventRecorder) i.e(checkInActivityModule.provideConfirmationEventRecorder(dineCheckInQuestionnaireEventRecorderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DineCheckInQuestionnaireEventRecorder m16get() {
        return provideConfirmationEventRecorder(this.module, (DineCheckInQuestionnaireEventRecorderImpl) this.implProvider.get());
    }
}
