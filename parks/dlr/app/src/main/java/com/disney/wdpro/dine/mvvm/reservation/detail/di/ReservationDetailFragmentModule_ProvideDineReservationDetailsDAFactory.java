package com.disney.wdpro.dine.mvvm.reservation.detail.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.ReservationInfoAccessibilityDA;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.ReservationInfoDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ReservationDetailFragmentModule_ProvideDineReservationDetailsDAFactory implements e<c<?, ?>> {
    private final j<ReservationInfoAccessibilityDA> accessibilityDelegateAdapterProvider;
    private final j<ReservationInfoDA> delegateAdapterProvider;
    private final ReservationDetailFragmentModule module;

    private ReservationDetailFragmentModule_ProvideDineReservationDetailsDAFactory(ReservationDetailFragmentModule reservationDetailFragmentModule, j<ReservationInfoDA> jVar, j<ReservationInfoAccessibilityDA> jVar2) {
        this.module = reservationDetailFragmentModule;
        this.delegateAdapterProvider = jVar;
        this.accessibilityDelegateAdapterProvider = jVar2;
    }

    public static ReservationDetailFragmentModule_ProvideDineReservationDetailsDAFactory create(ReservationDetailFragmentModule reservationDetailFragmentModule, j<ReservationInfoDA> jVar, j<ReservationInfoAccessibilityDA> jVar2) {
        return new ReservationDetailFragmentModule_ProvideDineReservationDetailsDAFactory(reservationDetailFragmentModule, jVar, jVar2);
    }

    public static c<?, ?> provideDineReservationDetailsDA(ReservationDetailFragmentModule reservationDetailFragmentModule, ReservationInfoDA reservationInfoDA, ReservationInfoAccessibilityDA reservationInfoAccessibilityDA) {
        return (c) i.e(reservationDetailFragmentModule.provideDineReservationDetailsDA(reservationInfoDA, reservationInfoAccessibilityDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m410get() {
        return provideDineReservationDetailsDA(this.module, (ReservationInfoDA) this.delegateAdapterProvider.get(), (ReservationInfoAccessibilityDA) this.accessibilityDelegateAdapterProvider.get());
    }
}
