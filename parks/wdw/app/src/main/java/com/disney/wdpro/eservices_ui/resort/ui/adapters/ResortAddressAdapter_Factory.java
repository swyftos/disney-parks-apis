package com.disney.wdpro.eservices_ui.resort.ui.adapters;

import com.disney.wdpro.eservices_ui.resort.mvp.presenter.ResortAddressAdapterPresenter;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortAddressAdapter_Factory implements jm0.e<ResortAddressAdapter> {
    private final jm0.j<ResortAddressAdapterPresenter> presenterProvider;

    private ResortAddressAdapter_Factory(jm0.j<ResortAddressAdapterPresenter> jVar) {
        this.presenterProvider = jVar;
    }

    public static ResortAddressAdapter_Factory create(jm0.j<ResortAddressAdapterPresenter> jVar) {
        return new ResortAddressAdapter_Factory(jVar);
    }

    public static ResortAddressAdapter newInstance(ResortAddressAdapterPresenter resortAddressAdapterPresenter) {
        return new ResortAddressAdapter(resortAddressAdapterPresenter);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResortAddressAdapter m375get() {
        return newInstance((ResortAddressAdapterPresenter) this.presenterProvider.get());
    }
}
