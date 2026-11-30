package com.disney.wdpro.dinecheckin.precheckin.common;

import com.disney.wdpro.dinecheckin.walkup.NavigatorProvider;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DinePreCheckInActivityNavigator_Factory implements e<DinePreCheckInActivityNavigator> {
    private final j<DinePreCheckInActivity> activityProvider;
    private final j<NavigatorProvider> navigatorProvider;

    private DinePreCheckInActivityNavigator_Factory(j<NavigatorProvider> jVar, j<DinePreCheckInActivity> jVar2) {
        this.navigatorProvider = jVar;
        this.activityProvider = jVar2;
    }

    public static DinePreCheckInActivityNavigator_Factory create(j<NavigatorProvider> jVar, j<DinePreCheckInActivity> jVar2) {
        return new DinePreCheckInActivityNavigator_Factory(jVar, jVar2);
    }

    public static DinePreCheckInActivityNavigator newInstance(NavigatorProvider navigatorProvider, DinePreCheckInActivity dinePreCheckInActivity) {
        return new DinePreCheckInActivityNavigator(navigatorProvider, dinePreCheckInActivity);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DinePreCheckInActivityNavigator m151get() {
        return newInstance((NavigatorProvider) this.navigatorProvider.get(), (DinePreCheckInActivity) this.activityProvider.get());
    }
}
