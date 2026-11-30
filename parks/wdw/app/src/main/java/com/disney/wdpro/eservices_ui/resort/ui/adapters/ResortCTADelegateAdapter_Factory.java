package com.disney.wdpro.eservices_ui.resort.ui.adapters;

import com.disney.wdpro.eservices_ui.resort.mvp.presenter.ResortCTAPresenter;
import com.disney.wdpro.eservices_ui.resort.ui.ctas.provider.ResortCTAProvider;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortCTADelegateAdapter_Factory implements jm0.e<ResortCTADelegateAdapter> {
    private final jm0.j<ResortCTAPresenter> resortCTAPresenterProvider;
    private final jm0.j<ResortCTAProvider> resortCTAProvider;

    private ResortCTADelegateAdapter_Factory(jm0.j<ResortCTAProvider> jVar, jm0.j<ResortCTAPresenter> jVar2) {
        this.resortCTAProvider = jVar;
        this.resortCTAPresenterProvider = jVar2;
    }

    public static ResortCTADelegateAdapter_Factory create(jm0.j<ResortCTAProvider> jVar, jm0.j<ResortCTAPresenter> jVar2) {
        return new ResortCTADelegateAdapter_Factory(jVar, jVar2);
    }

    public static ResortCTADelegateAdapter newInstance(ResortCTAProvider resortCTAProvider, ResortCTAPresenter resortCTAPresenter) {
        return new ResortCTADelegateAdapter(resortCTAProvider, resortCTAPresenter);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResortCTADelegateAdapter m377get() {
        return newInstance((ResortCTAProvider) this.resortCTAProvider.get(), (ResortCTAPresenter) this.resortCTAPresenterProvider.get());
    }
}
