package com.disney.wdpro.dine.mvvm.reservation.di;

import com.disney.wdpro.dine.mvvm.reservation.navigator.ReservationDetailActivityNavigator;
import com.disney.wdpro.dine.mvvm.reservation.navigator.ReservationDetailActivityNavigatorImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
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
    public ReservationDetailActivityNavigator m506get() {
        return provideReservationDetailNavigator(this.module, (ReservationDetailActivityNavigatorImpl) this.reservationActivityNavigatorProvider.get());
    }
}
