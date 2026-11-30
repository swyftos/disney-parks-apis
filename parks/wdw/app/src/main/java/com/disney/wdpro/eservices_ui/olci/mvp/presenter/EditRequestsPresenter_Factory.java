package com.disney.wdpro.eservices_ui.olci.mvp.presenter;

import com.disney.wdpro.eservices_ui.olci.mvp.model.EditRequestsModel;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class EditRequestsPresenter_Factory implements jm0.e<EditRequestsPresenter> {
    private final j<EditRequestsModel> modelProvider;

    private EditRequestsPresenter_Factory(j<EditRequestsModel> jVar) {
        this.modelProvider = jVar;
    }

    public static EditRequestsPresenter_Factory create(j<EditRequestsModel> jVar) {
        return new EditRequestsPresenter_Factory(jVar);
    }

    public static EditRequestsPresenter newInstance(EditRequestsModel editRequestsModel) {
        return new EditRequestsPresenter(editRequestsModel);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public EditRequestsPresenter m165get() {
        return newInstance((EditRequestsModel) this.modelProvider.get());
    }
}
