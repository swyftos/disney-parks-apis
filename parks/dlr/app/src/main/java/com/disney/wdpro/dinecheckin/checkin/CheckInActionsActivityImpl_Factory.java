package com.disney.wdpro.dinecheckin.checkin;

import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class CheckInActionsActivityImpl_Factory implements tk0.e<CheckInActionsActivityImpl> {
    private final j<CheckInActivity> activityProvider;

    private CheckInActionsActivityImpl_Factory(j<CheckInActivity> jVar) {
        this.activityProvider = jVar;
    }

    public static CheckInActionsActivityImpl_Factory create(j<CheckInActivity> jVar) {
        return new CheckInActionsActivityImpl_Factory(jVar);
    }

    public static CheckInActionsActivityImpl newInstance(CheckInActivity checkInActivity) {
        return new CheckInActionsActivityImpl(checkInActivity);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CheckInActionsActivityImpl m7get() {
        return newInstance((CheckInActivity) this.activityProvider.get());
    }
}
