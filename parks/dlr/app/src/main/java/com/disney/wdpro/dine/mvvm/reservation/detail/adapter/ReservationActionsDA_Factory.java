package com.disney.wdpro.dine.mvvm.reservation.detail.adapter;

import com.disney.wdpro.support.views.CTASection;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ReservationActionsDA_Factory implements tk0.e<ReservationActionsDA> {
    private final j<CTASection.c> ctaListenerProvider;

    private ReservationActionsDA_Factory(j<CTASection.c> jVar) {
        this.ctaListenerProvider = jVar;
    }

    public static ReservationActionsDA_Factory create(j<CTASection.c> jVar) {
        return new ReservationActionsDA_Factory(jVar);
    }

    public static ReservationActionsDA newInstance(CTASection.c cVar) {
        return new ReservationActionsDA(cVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReservationActionsDA m386get() {
        return newInstance((CTASection.c) this.ctaListenerProvider.get());
    }
}
