package com.disney.wdpro.dinecheckin.common.use_cases;

import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import com.disney.wdpro.dinecheckin.model.CheckInSession;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class GetWalkUpWaitTimeTextUseCase_Factory implements e<GetWalkUpWaitTimeTextUseCase> {
    private final j<CheckInSession> checkInSessionProvider;
    private final j<DineCheckInCopyProvider> copyProvider;

    private GetWalkUpWaitTimeTextUseCase_Factory(j<DineCheckInCopyProvider> jVar, j<CheckInSession> jVar2) {
        this.copyProvider = jVar;
        this.checkInSessionProvider = jVar2;
    }

    public static GetWalkUpWaitTimeTextUseCase_Factory create(j<DineCheckInCopyProvider> jVar, j<CheckInSession> jVar2) {
        return new GetWalkUpWaitTimeTextUseCase_Factory(jVar, jVar2);
    }

    public static GetWalkUpWaitTimeTextUseCase newInstance(DineCheckInCopyProvider dineCheckInCopyProvider, CheckInSession checkInSession) {
        return new GetWalkUpWaitTimeTextUseCase(dineCheckInCopyProvider, checkInSession);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GetWalkUpWaitTimeTextUseCase m28get() {
        return newInstance((DineCheckInCopyProvider) this.copyProvider.get(), (CheckInSession) this.checkInSessionProvider.get());
    }
}
