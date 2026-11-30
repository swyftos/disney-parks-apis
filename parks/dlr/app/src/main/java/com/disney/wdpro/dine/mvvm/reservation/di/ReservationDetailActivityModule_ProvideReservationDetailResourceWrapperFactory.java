package com.disney.wdpro.dine.mvvm.reservation.di;

import com.disney.wdpro.dine.mvvm.reservation.detail.resources.ReservationDetailResourceWrapper;
import com.disney.wdpro.dine.mvvm.reservation.detail.resources.ReservationDetailResourceWrapperImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ReservationDetailActivityModule_ProvideReservationDetailResourceWrapperFactory implements e<ReservationDetailResourceWrapper> {
    private final j<ReservationDetailResourceWrapperImpl> implProvider;
    private final ReservationDetailActivityModule module;

    private ReservationDetailActivityModule_ProvideReservationDetailResourceWrapperFactory(ReservationDetailActivityModule reservationDetailActivityModule, j<ReservationDetailResourceWrapperImpl> jVar) {
        this.module = reservationDetailActivityModule;
        this.implProvider = jVar;
    }

    public static ReservationDetailActivityModule_ProvideReservationDetailResourceWrapperFactory create(ReservationDetailActivityModule reservationDetailActivityModule, j<ReservationDetailResourceWrapperImpl> jVar) {
        return new ReservationDetailActivityModule_ProvideReservationDetailResourceWrapperFactory(reservationDetailActivityModule, jVar);
    }

    public static ReservationDetailResourceWrapper provideReservationDetailResourceWrapper(ReservationDetailActivityModule reservationDetailActivityModule, ReservationDetailResourceWrapperImpl reservationDetailResourceWrapperImpl) {
        return (ReservationDetailResourceWrapper) i.e(reservationDetailActivityModule.provideReservationDetailResourceWrapper(reservationDetailResourceWrapperImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReservationDetailResourceWrapper m432get() {
        return provideReservationDetailResourceWrapper(this.module, (ReservationDetailResourceWrapperImpl) this.implProvider.get());
    }
}
