package com.disney.wdpro.dine.mvvm.common.adapter.reservation;

import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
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
    public ReservationContactDA m297get() {
        return newInstance((ReservationContactDA.InputDataChangeListener) this.inputDataChangeListenerProvider.get());
    }
}
