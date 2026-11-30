package com.disney.wdpro.dine.mvvm.reservation.detail.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.reservation.detail.adapter.ReservationFacilityMoreActionsDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ReservationDetailFragmentModule_ProvideReservationFacilityMoreActionsDAFactory implements e<c<?, ?>> {
    private final ReservationDetailFragmentModule module;
    private final j<ReservationFacilityMoreActionsDA> reservationFacilityMoreActionsDAProvider;

    private ReservationDetailFragmentModule_ProvideReservationFacilityMoreActionsDAFactory(ReservationDetailFragmentModule reservationDetailFragmentModule, j<ReservationFacilityMoreActionsDA> jVar) {
        this.module = reservationDetailFragmentModule;
        this.reservationFacilityMoreActionsDAProvider = jVar;
    }

    public static ReservationDetailFragmentModule_ProvideReservationFacilityMoreActionsDAFactory create(ReservationDetailFragmentModule reservationDetailFragmentModule, j<ReservationFacilityMoreActionsDA> jVar) {
        return new ReservationDetailFragmentModule_ProvideReservationFacilityMoreActionsDAFactory(reservationDetailFragmentModule, jVar);
    }

    public static c<?, ?> provideReservationFacilityMoreActionsDA(ReservationDetailFragmentModule reservationDetailFragmentModule, ReservationFacilityMoreActionsDA reservationFacilityMoreActionsDA) {
        return (c) i.e(reservationDetailFragmentModule.provideReservationFacilityMoreActionsDA(reservationFacilityMoreActionsDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m424get() {
        return provideReservationFacilityMoreActionsDA(this.module, (ReservationFacilityMoreActionsDA) this.reservationFacilityMoreActionsDAProvider.get());
    }
}
