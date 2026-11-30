package com.disney.wdpro.dine.mvvm.reservation.detail.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.reservation.detail.adapter.FacetDescriptionAccessibilityDA;
import com.disney.wdpro.dine.mvvm.reservation.detail.adapter.FacetDescriptionDA;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class ReservationDetailFragmentModule_ProvideFacetDescriptionDAFactory implements e<c<?, ?>> {
    private final j<FacetDescriptionAccessibilityDA> accessibilityDelegateAdapterProvider;
    private final j<FacetDescriptionDA> delegateAdapterProvider;
    private final ReservationDetailFragmentModule module;

    private ReservationDetailFragmentModule_ProvideFacetDescriptionDAFactory(ReservationDetailFragmentModule reservationDetailFragmentModule, j<FacetDescriptionDA> jVar, j<FacetDescriptionAccessibilityDA> jVar2) {
        this.module = reservationDetailFragmentModule;
        this.delegateAdapterProvider = jVar;
        this.accessibilityDelegateAdapterProvider = jVar2;
    }

    public static ReservationDetailFragmentModule_ProvideFacetDescriptionDAFactory create(ReservationDetailFragmentModule reservationDetailFragmentModule, j<FacetDescriptionDA> jVar, j<FacetDescriptionAccessibilityDA> jVar2) {
        return new ReservationDetailFragmentModule_ProvideFacetDescriptionDAFactory(reservationDetailFragmentModule, jVar, jVar2);
    }

    public static c<?, ?> provideFacetDescriptionDA(ReservationDetailFragmentModule reservationDetailFragmentModule, FacetDescriptionDA facetDescriptionDA, FacetDescriptionAccessibilityDA facetDescriptionAccessibilityDA) {
        return (c) i.e(reservationDetailFragmentModule.provideFacetDescriptionDA(facetDescriptionDA, facetDescriptionAccessibilityDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m487get() {
        return provideFacetDescriptionDA(this.module, (FacetDescriptionDA) this.delegateAdapterProvider.get(), (FacetDescriptionAccessibilityDA) this.accessibilityDelegateAdapterProvider.get());
    }
}
