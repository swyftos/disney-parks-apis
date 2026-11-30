package com.disney.wdpro.dine.mvvm.reservation.detail.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryHeaderAccessibilityDA;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryHeaderDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ReservationDetailFragmentModule_ProvideAddOnSummaryHeaderDAFactory implements e<c<?, ?>> {
    private final j<AddOnSummaryHeaderAccessibilityDA> accessibilityDAProvider;
    private final j<AddOnSummaryHeaderDA> addOnSummaryHeaderDAProvider;
    private final ReservationDetailFragmentModule module;

    private ReservationDetailFragmentModule_ProvideAddOnSummaryHeaderDAFactory(ReservationDetailFragmentModule reservationDetailFragmentModule, j<AddOnSummaryHeaderDA> jVar, j<AddOnSummaryHeaderAccessibilityDA> jVar2) {
        this.module = reservationDetailFragmentModule;
        this.addOnSummaryHeaderDAProvider = jVar;
        this.accessibilityDAProvider = jVar2;
    }

    public static ReservationDetailFragmentModule_ProvideAddOnSummaryHeaderDAFactory create(ReservationDetailFragmentModule reservationDetailFragmentModule, j<AddOnSummaryHeaderDA> jVar, j<AddOnSummaryHeaderAccessibilityDA> jVar2) {
        return new ReservationDetailFragmentModule_ProvideAddOnSummaryHeaderDAFactory(reservationDetailFragmentModule, jVar, jVar2);
    }

    public static c<?, ?> provideAddOnSummaryHeaderDA(ReservationDetailFragmentModule reservationDetailFragmentModule, AddOnSummaryHeaderDA addOnSummaryHeaderDA, AddOnSummaryHeaderAccessibilityDA addOnSummaryHeaderAccessibilityDA) {
        return (c) i.e(reservationDetailFragmentModule.provideAddOnSummaryHeaderDA(addOnSummaryHeaderDA, addOnSummaryHeaderAccessibilityDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m403get() {
        return provideAddOnSummaryHeaderDA(this.module, (AddOnSummaryHeaderDA) this.addOnSummaryHeaderDAProvider.get(), (AddOnSummaryHeaderAccessibilityDA) this.accessibilityDAProvider.get());
    }
}
