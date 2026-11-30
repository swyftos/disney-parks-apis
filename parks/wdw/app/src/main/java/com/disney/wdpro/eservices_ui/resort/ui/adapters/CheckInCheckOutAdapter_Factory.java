package com.disney.wdpro.eservices_ui.resort.ui.adapters;

import com.disney.wdpro.eservices_ui.resort.mvp.presenter.CheckInCheckOutAdapterPresenter;

/* JADX INFO: loaded from: classes3.dex */
public final class CheckInCheckOutAdapter_Factory implements jm0.e<CheckInCheckOutAdapter> {
    private final jm0.j<CheckInCheckOutAdapterPresenter> presenterProvider;

    private CheckInCheckOutAdapter_Factory(jm0.j<CheckInCheckOutAdapterPresenter> jVar) {
        this.presenterProvider = jVar;
    }

    public static CheckInCheckOutAdapter_Factory create(jm0.j<CheckInCheckOutAdapterPresenter> jVar) {
        return new CheckInCheckOutAdapter_Factory(jVar);
    }

    public static CheckInCheckOutAdapter newInstance(CheckInCheckOutAdapterPresenter checkInCheckOutAdapterPresenter) {
        return new CheckInCheckOutAdapter(checkInCheckOutAdapterPresenter);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CheckInCheckOutAdapter m367get() {
        return newInstance((CheckInCheckOutAdapterPresenter) this.presenterProvider.get());
    }
}
