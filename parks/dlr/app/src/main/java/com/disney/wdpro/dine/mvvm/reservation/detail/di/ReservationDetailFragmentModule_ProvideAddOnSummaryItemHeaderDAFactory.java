package com.disney.wdpro.dine.mvvm.reservation.detail.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductHeaderAccessibilityDA;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductHeaderDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ReservationDetailFragmentModule_ProvideAddOnSummaryItemHeaderDAFactory implements e<c<?, ?>> {
    private final j<AddOnSummaryProductHeaderAccessibilityDA> accessibilityDAProvider;
    private final j<AddOnSummaryProductHeaderDA> addOnSummaryProductHeaderDAProvider;
    private final ReservationDetailFragmentModule module;

    private ReservationDetailFragmentModule_ProvideAddOnSummaryItemHeaderDAFactory(ReservationDetailFragmentModule reservationDetailFragmentModule, j<AddOnSummaryProductHeaderDA> jVar, j<AddOnSummaryProductHeaderAccessibilityDA> jVar2) {
        this.module = reservationDetailFragmentModule;
        this.addOnSummaryProductHeaderDAProvider = jVar;
        this.accessibilityDAProvider = jVar2;
    }

    public static ReservationDetailFragmentModule_ProvideAddOnSummaryItemHeaderDAFactory create(ReservationDetailFragmentModule reservationDetailFragmentModule, j<AddOnSummaryProductHeaderDA> jVar, j<AddOnSummaryProductHeaderAccessibilityDA> jVar2) {
        return new ReservationDetailFragmentModule_ProvideAddOnSummaryItemHeaderDAFactory(reservationDetailFragmentModule, jVar, jVar2);
    }

    public static c<?, ?> provideAddOnSummaryItemHeaderDA(ReservationDetailFragmentModule reservationDetailFragmentModule, AddOnSummaryProductHeaderDA addOnSummaryProductHeaderDA, AddOnSummaryProductHeaderAccessibilityDA addOnSummaryProductHeaderAccessibilityDA) {
        return (c) i.e(reservationDetailFragmentModule.provideAddOnSummaryItemHeaderDA(addOnSummaryProductHeaderDA, addOnSummaryProductHeaderAccessibilityDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m405get() {
        return provideAddOnSummaryItemHeaderDA(this.module, (AddOnSummaryProductHeaderDA) this.addOnSummaryProductHeaderDAProvider.get(), (AddOnSummaryProductHeaderAccessibilityDA) this.accessibilityDAProvider.get());
    }
}
