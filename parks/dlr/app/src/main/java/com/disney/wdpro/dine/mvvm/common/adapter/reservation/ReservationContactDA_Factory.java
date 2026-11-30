package com.disney.wdpro.dine.mvvm.common.adapter.reservation;

import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ReservationContactDA_Factory implements e<ReservationContactDA> {
    private final j<ReservationContactDA.InputDataChangeListener> inputDataChangeListenerProvider;

    private ReservationContactDA_Factory(j<ReservationContactDA.InputDataChangeListener> jVar) {
        this.inputDataChangeListenerProvider = jVar;
    }

    public static ReservationContactDA_Factory create(j<ReservationContactDA.InputDataChangeListener> jVar) {
        return new ReservationContactDA_Factory(jVar);
    }

    public static ReservationContactDA newInstance(ReservationContactDA.InputDataChangeListener inputDataChangeListener) {
        return new ReservationContactDA(inputDataChangeListener);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReservationContactDA m236get() {
        return newInstance((ReservationContactDA.InputDataChangeListener) this.inputDataChangeListenerProvider.get());
    }
}
