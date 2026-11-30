package com.disney.wdpro.dinecheckin.contact;

import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import com.disney.wdpro.dinecheckin.model.CheckInSession;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class QuestionnaireContactViewModel_Factory implements e<QuestionnaireContactViewModel> {
    private final j<CheckInSession> checkInSessionProvider;
    private final j<DineCheckInCopyProvider> copyProvider;

    private QuestionnaireContactViewModel_Factory(j<CheckInSession> jVar, j<DineCheckInCopyProvider> jVar2) {
        this.checkInSessionProvider = jVar;
        this.copyProvider = jVar2;
    }

    public static QuestionnaireContactViewModel_Factory create(j<CheckInSession> jVar, j<DineCheckInCopyProvider> jVar2) {
        return new QuestionnaireContactViewModel_Factory(jVar, jVar2);
    }

    public static QuestionnaireContactViewModel newInstance(CheckInSession checkInSession, DineCheckInCopyProvider dineCheckInCopyProvider) {
        return new QuestionnaireContactViewModel(checkInSession, dineCheckInCopyProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public QuestionnaireContactViewModel m32get() {
        return newInstance((CheckInSession) this.checkInSessionProvider.get(), (DineCheckInCopyProvider) this.copyProvider.get());
    }
}
