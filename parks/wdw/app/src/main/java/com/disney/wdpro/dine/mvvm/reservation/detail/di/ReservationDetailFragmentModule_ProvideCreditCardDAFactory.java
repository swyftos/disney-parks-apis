package com.disney.wdpro.dine.mvvm.reservation.detail.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.CreditCardAccessibilityDA;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.CreditCardDA;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class ReservationDetailFragmentModule_ProvideCreditCardDAFactory implements e<c<?, ?>> {
    private final j<CreditCardAccessibilityDA> accessibilityDelegateAdapterProvider;
    private final j<CreditCardDA> delegateAdapterProvider;
    private final ReservationDetailFragmentModule module;

    private ReservationDetailFragmentModule_ProvideCreditCardDAFactory(ReservationDetailFragmentModule reservationDetailFragmentModule, j<CreditCardDA> jVar, j<CreditCardAccessibilityDA> jVar2) {
        this.module = reservationDetailFragmentModule;
        this.delegateAdapterProvider = jVar;
        this.accessibilityDelegateAdapterProvider = jVar2;
    }

    public static ReservationDetailFragmentModule_ProvideCreditCardDAFactory create(ReservationDetailFragmentModule reservationDetailFragmentModule, j<CreditCardDA> jVar, j<CreditCardAccessibilityDA> jVar2) {
        return new ReservationDetailFragmentModule_ProvideCreditCardDAFactory(reservationDetailFragmentModule, jVar, jVar2);
    }

    public static c<?, ?> provideCreditCardDA(ReservationDetailFragmentModule reservationDetailFragmentModule, CreditCardDA creditCardDA, CreditCardAccessibilityDA creditCardAccessibilityDA) {
        return (c) i.e(reservationDetailFragmentModule.provideCreditCardDA(creditCardDA, creditCardAccessibilityDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m484get() {
        return provideCreditCardDA(this.module, (CreditCardDA) this.delegateAdapterProvider.get(), (CreditCardAccessibilityDA) this.accessibilityDelegateAdapterProvider.get());
    }
}
