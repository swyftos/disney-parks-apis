package com.disney.wdpro.dine.mvvm.reservation.detail.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.reservation.detail.adapter.FacetDescriptionAccessibilityDA;
import com.disney.wdpro.dine.mvvm.reservation.detail.adapter.FacetDescriptionDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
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
    public c<?, ?> m412get() {
        return provideFacetDescriptionDA(this.module, (FacetDescriptionDA) this.delegateAdapterProvider.get(), (FacetDescriptionAccessibilityDA) this.accessibilityDelegateAdapterProvider.get());
    }
}
