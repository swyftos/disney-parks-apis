package com.disney.wdpro.eservices_ui.resort.config;

import com.disney.wdpro.eservices_ui.resort.ui.adapters.ReservationInfoAdapter;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortDetailModule_ProvideReservationInfoAdaptersFactory implements e<com.disney.wdpro.commons.adapter.c> {
    private final ResortDetailModule module;
    private final j<ReservationInfoAdapter> reservationInfoAdapterProvider;

    private ResortDetailModule_ProvideReservationInfoAdaptersFactory(ResortDetailModule resortDetailModule, j<ReservationInfoAdapter> jVar) {
        this.module = resortDetailModule;
        this.reservationInfoAdapterProvider = jVar;
    }

    public static ResortDetailModule_ProvideReservationInfoAdaptersFactory create(ResortDetailModule resortDetailModule, j<ReservationInfoAdapter> jVar) {
        return new ResortDetailModule_ProvideReservationInfoAdaptersFactory(resortDetailModule, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c provideReservationInfoAdapters(ResortDetailModule resortDetailModule, ReservationInfoAdapter reservationInfoAdapter) {
        return (com.disney.wdpro.commons.adapter.c) i.e(resortDetailModule.provideReservationInfoAdapters(reservationInfoAdapter));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c m298get() {
        return provideReservationInfoAdapters(this.module, (ReservationInfoAdapter) this.reservationInfoAdapterProvider.get());
    }
}
