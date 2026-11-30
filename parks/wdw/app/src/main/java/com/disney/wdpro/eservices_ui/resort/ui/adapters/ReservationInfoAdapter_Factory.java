package com.disney.wdpro.eservices_ui.resort.ui.adapters;

import com.disney.wdpro.eservices_ui.resort.mvp.presenter.ReservationInfoAdapterPresenter;

/* JADX INFO: loaded from: classes3.dex */
public final class ReservationInfoAdapter_Factory implements jm0.e<ReservationInfoAdapter> {
    private final jm0.j<ReservationInfoAdapterPresenter> presenterProvider;

    private ReservationInfoAdapter_Factory(jm0.j<ReservationInfoAdapterPresenter> jVar) {
        this.presenterProvider = jVar;
    }

    public static ReservationInfoAdapter_Factory create(jm0.j<ReservationInfoAdapterPresenter> jVar) {
        return new ReservationInfoAdapter_Factory(jVar);
    }

    public static ReservationInfoAdapter newInstance(ReservationInfoAdapterPresenter reservationInfoAdapterPresenter) {
        return new ReservationInfoAdapter(reservationInfoAdapterPresenter);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReservationInfoAdapter m373get() {
        return newInstance((ReservationInfoAdapterPresenter) this.presenterProvider.get());
    }
}
