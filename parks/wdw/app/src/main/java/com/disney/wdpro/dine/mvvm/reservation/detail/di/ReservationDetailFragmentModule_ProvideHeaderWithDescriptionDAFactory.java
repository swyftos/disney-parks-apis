package com.disney.wdpro.dine.mvvm.reservation.detail.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.HeaderWithDescriptionAccessibilityDA;
import com.disney.wdpro.dine.mvvm.common.adapter.HeaderWithDescriptionDA;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class ReservationDetailFragmentModule_ProvideHeaderWithDescriptionDAFactory implements e<c<?, ?>> {
    private final j<HeaderWithDescriptionAccessibilityDA> accessibilityDelegateAdapterProvider;
    private final j<HeaderWithDescriptionDA> headerWithDescriptionDAProvider;
    private final ReservationDetailFragmentModule module;

    private ReservationDetailFragmentModule_ProvideHeaderWithDescriptionDAFactory(ReservationDetailFragmentModule reservationDetailFragmentModule, j<HeaderWithDescriptionDA> jVar, j<HeaderWithDescriptionAccessibilityDA> jVar2) {
        this.module = reservationDetailFragmentModule;
        this.headerWithDescriptionDAProvider = jVar;
        this.accessibilityDelegateAdapterProvider = jVar2;
    }

    public static ReservationDetailFragmentModule_ProvideHeaderWithDescriptionDAFactory create(ReservationDetailFragmentModule reservationDetailFragmentModule, j<HeaderWithDescriptionDA> jVar, j<HeaderWithDescriptionAccessibilityDA> jVar2) {
        return new ReservationDetailFragmentModule_ProvideHeaderWithDescriptionDAFactory(reservationDetailFragmentModule, jVar, jVar2);
    }

    public static c<?, ?> provideHeaderWithDescriptionDA(ReservationDetailFragmentModule reservationDetailFragmentModule, HeaderWithDescriptionDA headerWithDescriptionDA, HeaderWithDescriptionAccessibilityDA headerWithDescriptionAccessibilityDA) {
        return (c) i.e(reservationDetailFragmentModule.provideHeaderWithDescriptionDA(headerWithDescriptionDA, headerWithDescriptionAccessibilityDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m491get() {
        return provideHeaderWithDescriptionDA(this.module, (HeaderWithDescriptionDA) this.headerWithDescriptionDAProvider.get(), (HeaderWithDescriptionAccessibilityDA) this.accessibilityDelegateAdapterProvider.get());
    }
}
