package com.disney.wdpro.eservices_ui.olci.mvp.presenter;

import com.disney.wdpro.eservices_ui.olci.mvp.model.PinsModel;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.PinsAdapter;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class PinsPresenter_Factory implements tk0.e<PinsPresenter> {
    private final j<PinsAdapter> adapterProvider;
    private final j<PinsModel> modelProvider;

    private PinsPresenter_Factory(j<PinsModel> jVar, j<PinsAdapter> jVar2) {
        this.modelProvider = jVar;
        this.adapterProvider = jVar2;
    }

    public static PinsPresenter_Factory create(j<PinsModel> jVar, j<PinsAdapter> jVar2) {
        return new PinsPresenter_Factory(jVar, jVar2);
    }

    public static PinsPresenter newInstance(PinsModel pinsModel, PinsAdapter pinsAdapter) {
        return new PinsPresenter(pinsModel, pinsAdapter);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PinsPresenter m265get() {
        return newInstance((PinsModel) this.modelProvider.get(), (PinsAdapter) this.adapterProvider.get());
    }
}
