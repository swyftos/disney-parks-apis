package com.disney.wdpro.dine.mvvm.reservation.detail.adapter;

import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ReservationPartyDA_Factory implements tk0.e<ReservationPartyDA> {
    private final j<ReservationPartyDA.ActionsListener> actionsListenerProvider;

    private ReservationPartyDA_Factory(j<ReservationPartyDA.ActionsListener> jVar) {
        this.actionsListenerProvider = jVar;
    }

    public static ReservationPartyDA_Factory create(j<ReservationPartyDA.ActionsListener> jVar) {
        return new ReservationPartyDA_Factory(jVar);
    }

    public static ReservationPartyDA newInstance(ReservationPartyDA.ActionsListener actionsListener) {
        return new ReservationPartyDA(actionsListener);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReservationPartyDA m392get() {
        return newInstance((ReservationPartyDA.ActionsListener) this.actionsListenerProvider.get());
    }
}
