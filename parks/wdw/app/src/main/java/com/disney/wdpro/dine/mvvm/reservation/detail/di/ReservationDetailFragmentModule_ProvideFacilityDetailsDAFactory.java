package com.disney.wdpro.dine.mvvm.reservation.detail.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.FacilityDetailsDA;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.FacilityDetailsAccessibilityDA;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class ReservationDetailFragmentModule_ProvideFacilityDetailsDAFactory implements e<c<?, ?>> {
    private final j<FacilityDetailsAccessibilityDA> accessibilityDelegateAdapterProvider;
    private final j<FacilityDetailsDA> delegateAdapterProvider;
    private final ReservationDetailFragmentModule module;

    private ReservationDetailFragmentModule_ProvideFacilityDetailsDAFactory(ReservationDetailFragmentModule reservationDetailFragmentModule, j<FacilityDetailsDA> jVar, j<FacilityDetailsAccessibilityDA> jVar2) {
        this.module = reservationDetailFragmentModule;
        this.delegateAdapterProvider = jVar;
        this.accessibilityDelegateAdapterProvider = jVar2;
    }

    public static ReservationDetailFragmentModule_ProvideFacilityDetailsDAFactory create(ReservationDetailFragmentModule reservationDetailFragmentModule, j<FacilityDetailsDA> jVar, j<FacilityDetailsAccessibilityDA> jVar2) {
        return new ReservationDetailFragmentModule_ProvideFacilityDetailsDAFactory(reservationDetailFragmentModule, jVar, jVar2);
    }

    public static c<?, ?> provideFacilityDetailsDA(ReservationDetailFragmentModule reservationDetailFragmentModule, FacilityDetailsDA facilityDetailsDA, FacilityDetailsAccessibilityDA facilityDetailsAccessibilityDA) {
        return (c) i.e(reservationDetailFragmentModule.provideFacilityDetailsDA(facilityDetailsDA, facilityDetailsAccessibilityDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m488get() {
        return provideFacilityDetailsDA(this.module, (FacilityDetailsDA) this.delegateAdapterProvider.get(), (FacilityDetailsAccessibilityDA) this.accessibilityDelegateAdapterProvider.get());
    }
}
