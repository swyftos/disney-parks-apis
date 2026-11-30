package com.disney.wdpro.dine.mvvm.reservation.detail.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.ReservationInfoAccessibilityDA;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.ReservationInfoDA;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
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
    public c<?, ?> m485get() {
        return provideDineReservationDetailsDA(this.module, (ReservationInfoDA) this.delegateAdapterProvider.get(), (ReservationInfoAccessibilityDA) this.accessibilityDelegateAdapterProvider.get());
    }
}
