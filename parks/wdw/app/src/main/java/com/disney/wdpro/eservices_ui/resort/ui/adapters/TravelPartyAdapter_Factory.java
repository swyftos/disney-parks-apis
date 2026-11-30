package com.disney.wdpro.eservices_ui.resort.ui.adapters;

import com.disney.wdpro.eservices_ui.resort.mvp.presenter.TravelPartyAdapterPresenter;

/* JADX INFO: loaded from: classes3.dex */
public final class TravelPartyAdapter_Factory implements jm0.e<TravelPartyAdapter> {
    private final jm0.j<TravelPartyAdapterPresenter> presenterProvider;

    private TravelPartyAdapter_Factory(jm0.j<TravelPartyAdapterPresenter> jVar) {
        this.presenterProvider = jVar;
    }

    public static TravelPartyAdapter_Factory create(jm0.j<TravelPartyAdapterPresenter> jVar) {
        return new TravelPartyAdapter_Factory(jVar);
    }

    public static TravelPartyAdapter newInstance(TravelPartyAdapterPresenter travelPartyAdapterPresenter) {
        return new TravelPartyAdapter(travelPartyAdapterPresenter);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TravelPartyAdapter m385get() {
        return newInstance((TravelPartyAdapterPresenter) this.presenterProvider.get());
    }
}
