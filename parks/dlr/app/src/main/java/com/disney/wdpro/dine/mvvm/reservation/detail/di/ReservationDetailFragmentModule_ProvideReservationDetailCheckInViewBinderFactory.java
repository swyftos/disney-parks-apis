package com.disney.wdpro.dine.mvvm.reservation.detail.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dinecheckin.checkin.interactor.adapter.ReservationDetailCheckInSectionDelegateAdapter;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ReservationDetailFragmentModule_ProvideReservationDetailCheckInViewBinderFactory implements e<c<?, ?>> {
    private final j<ReservationDetailCheckInSectionDelegateAdapter> delegateAdapterProvider;
    private final ReservationDetailFragmentModule module;

    private ReservationDetailFragmentModule_ProvideReservationDetailCheckInViewBinderFactory(ReservationDetailFragmentModule reservationDetailFragmentModule, j<ReservationDetailCheckInSectionDelegateAdapter> jVar) {
        this.module = reservationDetailFragmentModule;
        this.delegateAdapterProvider = jVar;
    }

    public static ReservationDetailFragmentModule_ProvideReservationDetailCheckInViewBinderFactory create(ReservationDetailFragmentModule reservationDetailFragmentModule, j<ReservationDetailCheckInSectionDelegateAdapter> jVar) {
        return new ReservationDetailFragmentModule_ProvideReservationDetailCheckInViewBinderFactory(reservationDetailFragmentModule, jVar);
    }

    public static c<?, ?> provideReservationDetailCheckInViewBinder(ReservationDetailFragmentModule reservationDetailFragmentModule, ReservationDetailCheckInSectionDelegateAdapter reservationDetailCheckInSectionDelegateAdapter) {
        return (c) i.e(reservationDetailFragmentModule.provideReservationDetailCheckInViewBinder(reservationDetailCheckInSectionDelegateAdapter));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m423get() {
        return provideReservationDetailCheckInViewBinder(this.module, (ReservationDetailCheckInSectionDelegateAdapter) this.delegateAdapterProvider.get());
    }
}
