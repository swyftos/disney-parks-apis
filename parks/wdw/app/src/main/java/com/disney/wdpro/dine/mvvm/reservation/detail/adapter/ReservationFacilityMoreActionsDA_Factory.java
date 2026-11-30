package com.disney.wdpro.dine.mvvm.reservation.detail.adapter;

import com.disney.wdpro.support.views.CTASection;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class ReservationFacilityMoreActionsDA_Factory implements jm0.e<ReservationFacilityMoreActionsDA> {
    private final j<CTASection.c> ctaListenerProvider;

    private ReservationFacilityMoreActionsDA_Factory(j<CTASection.c> jVar) {
        this.ctaListenerProvider = jVar;
    }

    public static ReservationFacilityMoreActionsDA_Factory create(j<CTASection.c> jVar) {
        return new ReservationFacilityMoreActionsDA_Factory(jVar);
    }

    public static ReservationFacilityMoreActionsDA newInstance(CTASection.c cVar) {
        return new ReservationFacilityMoreActionsDA(cVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReservationFacilityMoreActionsDA m463get() {
        return newInstance((CTASection.c) this.ctaListenerProvider.get());
    }
}
