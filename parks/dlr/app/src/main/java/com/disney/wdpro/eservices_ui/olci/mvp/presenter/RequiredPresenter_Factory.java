package com.disney.wdpro.eservices_ui.olci.mvp.presenter;

import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import com.disney.wdpro.eservices_ui.olci.mvp.model.RequiredModel;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.required.RequiredAdapter;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class RequiredPresenter_Factory implements tk0.e<RequiredPresenter> {
    private final j<AccessManager> accessManagerProvider;
    private final j<RequiredAdapter> adapterProvider;
    private final j<RequiredModel> modelProvider;

    private RequiredPresenter_Factory(j<RequiredModel> jVar, j<RequiredAdapter> jVar2, j<AccessManager> jVar3) {
        this.modelProvider = jVar;
        this.adapterProvider = jVar2;
        this.accessManagerProvider = jVar3;
    }

    public static RequiredPresenter_Factory create(j<RequiredModel> jVar, j<RequiredAdapter> jVar2, j<AccessManager> jVar3) {
        return new RequiredPresenter_Factory(jVar, jVar2, jVar3);
    }

    public static RequiredPresenter newInstance(RequiredModel requiredModel, RequiredAdapter requiredAdapter, AccessManager accessManager) {
        return new RequiredPresenter(requiredModel, requiredAdapter, accessManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RequiredPresenter m266get() {
        return newInstance((RequiredModel) this.modelProvider.get(), (RequiredAdapter) this.adapterProvider.get(), (AccessManager) this.accessManagerProvider.get());
    }
}
