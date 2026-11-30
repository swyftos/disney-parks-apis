package com.disney.wdpro.dine.mvvm.reservation.di;

import com.disney.wdpro.dine.mvvm.reservation.navigator.ReservationDetailActivityNavigator;
import com.disney.wdpro.dine.mvvm.reservation.navigator.ReservationDetailActivityNavigatorImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ReservationDetailActivityModule_ProvideReservationDetailNavigatorFactory implements e<ReservationDetailActivityNavigator> {
    private final ReservationDetailActivityModule module;
    private final j<ReservationDetailActivityNavigatorImpl> reservationActivityNavigatorProvider;

    private ReservationDetailActivityModule_ProvideReservationDetailNavigatorFactory(ReservationDetailActivityModule reservationDetailActivityModule, j<ReservationDetailActivityNavigatorImpl> jVar) {
        this.module = reservationDetailActivityModule;
        this.reservationActivityNavigatorProvider = jVar;
    }

    public static ReservationDetailActivityModule_ProvideReservationDetailNavigatorFactory create(ReservationDetailActivityModule reservationDetailActivityModule, j<ReservationDetailActivityNavigatorImpl> jVar) {
        return new ReservationDetailActivityModule_ProvideReservationDetailNavigatorFactory(reservationDetailActivityModule, jVar);
    }

    public static ReservationDetailActivityNavigator provideReservationDetailNavigator(ReservationDetailActivityModule reservationDetailActivityModule, ReservationDetailActivityNavigatorImpl reservationDetailActivityNavigatorImpl) {
        return (ReservationDetailActivityNavigator) i.e(reservationDetailActivityModule.provideReservationDetailNavigator(reservationDetailActivityNavigatorImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReservationDetailActivityNavigator m431get() {
        return provideReservationDetailNavigator(this.module, (ReservationDetailActivityNavigatorImpl) this.reservationActivityNavigatorProvider.get());
    }
}
