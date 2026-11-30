package com.disney.wdpro.dinecheckin.checkin;

import jm0.j;

/* JADX INFO: loaded from: classes36.dex */
public final class CheckInActionsActivityImpl_Factory implements jm0.e<CheckInActionsActivityImpl> {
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
