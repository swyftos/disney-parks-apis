package com.disney.wdpro.dine.mvvm.reservation;

import com.disney.wdpro.dine.mvvm.common.navigation.NavigatorProvider;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class ReservationDetailActivityViewModel_Factory implements e<ReservationDetailActivityViewModel> {
    private final j<NavigatorProvider> navigatorProvider;

    private ReservationDetailActivityViewModel_Factory(j<NavigatorProvider> jVar) {
        this.navigatorProvider = jVar;
    }

    public static ReservationDetailActivityViewModel_Factory create(j<NavigatorProvider> jVar) {
        return new ReservationDetailActivityViewModel_Factory(jVar);
    }

    public static ReservationDetailActivityViewModel newInstance(NavigatorProvider navigatorProvider) {
        return new ReservationDetailActivityViewModel(navigatorProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReservationDetailActivityViewModel m440get() {
        return newInstance((NavigatorProvider) this.navigatorProvider.get());
    }
}
