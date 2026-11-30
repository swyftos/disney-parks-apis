package com.disney.wdpro.dine.mvvm.reservation.detail.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductAccessibilityDA;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ReservationDetailFragmentModule_ProvideAddOnSummaryItemDAFactory implements e<c<?, ?>> {
    private final j<AddOnSummaryProductAccessibilityDA> accessibilityDAProvider;
    private final j<AddOnSummaryProductDA> addOnSummaryProductDAProvider;
    private final ReservationDetailFragmentModule module;

    private ReservationDetailFragmentModule_ProvideAddOnSummaryItemDAFactory(ReservationDetailFragmentModule reservationDetailFragmentModule, j<AddOnSummaryProductDA> jVar, j<AddOnSummaryProductAccessibilityDA> jVar2) {
        this.module = reservationDetailFragmentModule;
        this.addOnSummaryProductDAProvider = jVar;
        this.accessibilityDAProvider = jVar2;
    }

    public static ReservationDetailFragmentModule_ProvideAddOnSummaryItemDAFactory create(ReservationDetailFragmentModule reservationDetailFragmentModule, j<AddOnSummaryProductDA> jVar, j<AddOnSummaryProductAccessibilityDA> jVar2) {
        return new ReservationDetailFragmentModule_ProvideAddOnSummaryItemDAFactory(reservationDetailFragmentModule, jVar, jVar2);
    }

    public static c<?, ?> provideAddOnSummaryItemDA(ReservationDetailFragmentModule reservationDetailFragmentModule, AddOnSummaryProductDA addOnSummaryProductDA, AddOnSummaryProductAccessibilityDA addOnSummaryProductAccessibilityDA) {
        return (c) i.e(reservationDetailFragmentModule.provideAddOnSummaryItemDA(addOnSummaryProductDA, addOnSummaryProductAccessibilityDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m404get() {
        return provideAddOnSummaryItemDA(this.module, (AddOnSummaryProductDA) this.addOnSummaryProductDAProvider.get(), (AddOnSummaryProductAccessibilityDA) this.accessibilityDAProvider.get());
    }
}
