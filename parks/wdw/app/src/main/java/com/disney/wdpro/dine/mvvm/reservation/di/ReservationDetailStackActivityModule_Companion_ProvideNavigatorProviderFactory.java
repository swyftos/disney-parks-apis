package com.disney.wdpro.dine.mvvm.reservation.di;

import com.disney.wdpro.dine.mvvm.common.navigation.NavigatorProvider;
import com.disney.wdpro.dine.mvvm.reservation.ReservationDetailStackActivity;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class ReservationDetailStackActivityModule_Companion_ProvideNavigatorProviderFactory implements e<NavigatorProvider> {
    private final j<ReservationDetailStackActivity> activityProvider;

    private ReservationDetailStackActivityModule_Companion_ProvideNavigatorProviderFactory(j<ReservationDetailStackActivity> jVar) {
        this.activityProvider = jVar;
    }

    public static ReservationDetailStackActivityModule_Companion_ProvideNavigatorProviderFactory create(j<ReservationDetailStackActivity> jVar) {
        return new ReservationDetailStackActivityModule_Companion_ProvideNavigatorProviderFactory(jVar);
    }

    public static NavigatorProvider provideNavigatorProvider(ReservationDetailStackActivity reservationDetailStackActivity) {
        return (NavigatorProvider) i.e(ReservationDetailStackActivityModule.INSTANCE.provideNavigatorProvider(reservationDetailStackActivity));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public NavigatorProvider m511get() {
        return provideNavigatorProvider((ReservationDetailStackActivity) this.activityProvider.get());
    }
}
