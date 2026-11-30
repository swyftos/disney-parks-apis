package com.disney.wdpro.dinecheckin.checkin.interactor.adapter;

import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class ReservationDetailCheckInSectionDelegateAdapter_Factory implements e<ReservationDetailCheckInSectionDelegateAdapter> {
    private final j<ReservationDetailCheckInSectionDelegateAdapter.ActionsListener> actionsListenerProvider;

    private ReservationDetailCheckInSectionDelegateAdapter_Factory(j<ReservationDetailCheckInSectionDelegateAdapter.ActionsListener> jVar) {
        this.actionsListenerProvider = jVar;
    }

    public static ReservationDetailCheckInSectionDelegateAdapter_Factory create(j<ReservationDetailCheckInSectionDelegateAdapter.ActionsListener> jVar) {
        return new ReservationDetailCheckInSectionDelegateAdapter_Factory(jVar);
    }

    public static ReservationDetailCheckInSectionDelegateAdapter newInstance(ReservationDetailCheckInSectionDelegateAdapter.ActionsListener actionsListener) {
        return new ReservationDetailCheckInSectionDelegateAdapter(actionsListener);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReservationDetailCheckInSectionDelegateAdapter m21get() {
        return newInstance((ReservationDetailCheckInSectionDelegateAdapter.ActionsListener) this.actionsListenerProvider.get());
    }
}
