package com.disney.wdpro.dine.mvvm.reservation.detail.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dinecheckin.checkin.interactor.adapter.ReservationDetailCheckInSectionDelegateAdapter;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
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
    public c<?, ?> m498get() {
        return provideReservationDetailCheckInViewBinder(this.module, (ReservationDetailCheckInSectionDelegateAdapter) this.delegateAdapterProvider.get());
    }
}
