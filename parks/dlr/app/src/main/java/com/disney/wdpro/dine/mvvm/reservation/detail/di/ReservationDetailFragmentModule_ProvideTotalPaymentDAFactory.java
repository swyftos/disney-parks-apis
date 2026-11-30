package com.disney.wdpro.dine.mvvm.reservation.detail.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.TotalPaymentAccessibilityDA;
import com.disney.wdpro.dine.mvvm.common.adapter.TotalPaymentDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ReservationDetailFragmentModule_ProvideTotalPaymentDAFactory implements e<c<?, ?>> {
    private final j<TotalPaymentAccessibilityDA> accessibilityDelegateAdapterProvider;
    private final j<TotalPaymentDA> delegateAdapterProvider;
    private final ReservationDetailFragmentModule module;

    private ReservationDetailFragmentModule_ProvideTotalPaymentDAFactory(ReservationDetailFragmentModule reservationDetailFragmentModule, j<TotalPaymentDA> jVar, j<TotalPaymentAccessibilityDA> jVar2) {
        this.module = reservationDetailFragmentModule;
        this.delegateAdapterProvider = jVar;
        this.accessibilityDelegateAdapterProvider = jVar2;
    }

    public static ReservationDetailFragmentModule_ProvideTotalPaymentDAFactory create(ReservationDetailFragmentModule reservationDetailFragmentModule, j<TotalPaymentDA> jVar, j<TotalPaymentAccessibilityDA> jVar2) {
        return new ReservationDetailFragmentModule_ProvideTotalPaymentDAFactory(reservationDetailFragmentModule, jVar, jVar2);
    }

    public static c<?, ?> provideTotalPaymentDA(ReservationDetailFragmentModule reservationDetailFragmentModule, TotalPaymentDA totalPaymentDA, TotalPaymentAccessibilityDA totalPaymentAccessibilityDA) {
        return (c) i.e(reservationDetailFragmentModule.provideTotalPaymentDA(totalPaymentDA, totalPaymentAccessibilityDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m428get() {
        return provideTotalPaymentDA(this.module, (TotalPaymentDA) this.delegateAdapterProvider.get(), (TotalPaymentAccessibilityDA) this.accessibilityDelegateAdapterProvider.get());
    }
}
