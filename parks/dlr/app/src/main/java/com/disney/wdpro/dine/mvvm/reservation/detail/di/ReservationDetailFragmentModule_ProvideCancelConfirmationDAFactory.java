package com.disney.wdpro.dine.mvvm.reservation.detail.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.reservation.detail.adapter.CancelConfirmationAccessibilityDA;
import com.disney.wdpro.dine.mvvm.reservation.detail.adapter.CancelConfirmationDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ReservationDetailFragmentModule_ProvideCancelConfirmationDAFactory implements e<c<?, ?>> {
    private final j<CancelConfirmationAccessibilityDA> accessibilityDelegateAdapterProvider;
    private final j<CancelConfirmationDA> delegateAdapterProvider;
    private final ReservationDetailFragmentModule module;

    private ReservationDetailFragmentModule_ProvideCancelConfirmationDAFactory(ReservationDetailFragmentModule reservationDetailFragmentModule, j<CancelConfirmationDA> jVar, j<CancelConfirmationAccessibilityDA> jVar2) {
        this.module = reservationDetailFragmentModule;
        this.delegateAdapterProvider = jVar;
        this.accessibilityDelegateAdapterProvider = jVar2;
    }

    public static ReservationDetailFragmentModule_ProvideCancelConfirmationDAFactory create(ReservationDetailFragmentModule reservationDetailFragmentModule, j<CancelConfirmationDA> jVar, j<CancelConfirmationAccessibilityDA> jVar2) {
        return new ReservationDetailFragmentModule_ProvideCancelConfirmationDAFactory(reservationDetailFragmentModule, jVar, jVar2);
    }

    public static c<?, ?> provideCancelConfirmationDA(ReservationDetailFragmentModule reservationDetailFragmentModule, CancelConfirmationDA cancelConfirmationDA, CancelConfirmationAccessibilityDA cancelConfirmationAccessibilityDA) {
        return (c) i.e(reservationDetailFragmentModule.provideCancelConfirmationDA(cancelConfirmationDA, cancelConfirmationAccessibilityDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m408get() {
        return provideCancelConfirmationDA(this.module, (CancelConfirmationDA) this.delegateAdapterProvider.get(), (CancelConfirmationAccessibilityDA) this.accessibilityDelegateAdapterProvider.get());
    }
}
