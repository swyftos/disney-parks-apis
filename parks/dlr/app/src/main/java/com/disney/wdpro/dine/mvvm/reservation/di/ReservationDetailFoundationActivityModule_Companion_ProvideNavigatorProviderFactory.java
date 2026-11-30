package com.disney.wdpro.dine.mvvm.reservation.di;

import com.disney.wdpro.dine.mvvm.common.navigation.NavigatorProvider;
import com.disney.wdpro.dine.mvvm.reservation.ReservationDetailFoundationActivity;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ReservationDetailFoundationActivityModule_Companion_ProvideNavigatorProviderFactory implements e<NavigatorProvider> {
    private final j<ReservationDetailFoundationActivity> activityProvider;

    private ReservationDetailFoundationActivityModule_Companion_ProvideNavigatorProviderFactory(j<ReservationDetailFoundationActivity> jVar) {
        this.activityProvider = jVar;
    }

    public static ReservationDetailFoundationActivityModule_Companion_ProvideNavigatorProviderFactory create(j<ReservationDetailFoundationActivity> jVar) {
        return new ReservationDetailFoundationActivityModule_Companion_ProvideNavigatorProviderFactory(jVar);
    }

    public static NavigatorProvider provideNavigatorProvider(ReservationDetailFoundationActivity reservationDetailFoundationActivity) {
        return (NavigatorProvider) i.e(ReservationDetailFoundationActivityModule.INSTANCE.provideNavigatorProvider(reservationDetailFoundationActivity));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public NavigatorProvider m434get() {
        return provideNavigatorProvider((ReservationDetailFoundationActivity) this.activityProvider.get());
    }
}
