package com.disney.wdpro.dine.mvvm.reservation.detail.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.ExpandableHeaderAccessibilityDA;
import com.disney.wdpro.dine.mvvm.common.adapter.ExpandableHeaderDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ReservationDetailFragmentModule_ProvideExpandableHeaderDAFactory implements e<c<?, ?>> {
    private final j<ExpandableHeaderAccessibilityDA> expandableHeaderAccessibilityDAProvider;
    private final j<ExpandableHeaderDA> expandableHeaderDAProvider;
    private final ReservationDetailFragmentModule module;

    private ReservationDetailFragmentModule_ProvideExpandableHeaderDAFactory(ReservationDetailFragmentModule reservationDetailFragmentModule, j<ExpandableHeaderDA> jVar, j<ExpandableHeaderAccessibilityDA> jVar2) {
        this.module = reservationDetailFragmentModule;
        this.expandableHeaderDAProvider = jVar;
        this.expandableHeaderAccessibilityDAProvider = jVar2;
    }

    public static ReservationDetailFragmentModule_ProvideExpandableHeaderDAFactory create(ReservationDetailFragmentModule reservationDetailFragmentModule, j<ExpandableHeaderDA> jVar, j<ExpandableHeaderAccessibilityDA> jVar2) {
        return new ReservationDetailFragmentModule_ProvideExpandableHeaderDAFactory(reservationDetailFragmentModule, jVar, jVar2);
    }

    public static c<?, ?> provideExpandableHeaderDA(ReservationDetailFragmentModule reservationDetailFragmentModule, ExpandableHeaderDA expandableHeaderDA, ExpandableHeaderAccessibilityDA expandableHeaderAccessibilityDA) {
        return (c) i.e(reservationDetailFragmentModule.provideExpandableHeaderDA(expandableHeaderDA, expandableHeaderAccessibilityDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m411get() {
        return provideExpandableHeaderDA(this.module, (ExpandableHeaderDA) this.expandableHeaderDAProvider.get(), (ExpandableHeaderAccessibilityDA) this.expandableHeaderAccessibilityDAProvider.get());
    }
}
