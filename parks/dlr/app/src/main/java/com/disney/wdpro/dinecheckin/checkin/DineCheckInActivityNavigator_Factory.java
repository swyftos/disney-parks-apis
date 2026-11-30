package com.disney.wdpro.dinecheckin.checkin;

import com.disney.wdpro.dinecheckin.walkup.NavigatorProvider;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DineCheckInActivityNavigator_Factory implements tk0.e<DineCheckInActivityNavigator> {
    private final j<CheckInActivity> activityProvider;
    private final j<NavigatorProvider> navigatorProvider;

    private DineCheckInActivityNavigator_Factory(j<NavigatorProvider> jVar, j<CheckInActivity> jVar2) {
        this.navigatorProvider = jVar;
        this.activityProvider = jVar2;
    }

    public static DineCheckInActivityNavigator_Factory create(j<NavigatorProvider> jVar, j<CheckInActivity> jVar2) {
        return new DineCheckInActivityNavigator_Factory(jVar, jVar2);
    }

    public static DineCheckInActivityNavigator newInstance(NavigatorProvider navigatorProvider, CheckInActivity checkInActivity) {
        return new DineCheckInActivityNavigator(navigatorProvider, checkInActivity);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DineCheckInActivityNavigator m8get() {
        return newInstance((NavigatorProvider) this.navigatorProvider.get(), (CheckInActivity) this.activityProvider.get());
    }
}
