package com.disney.wdpro.eservices_ui.olci.mvp.presenter;

import com.disney.wdpro.eservices_ui.olci.mvp.model.EditArrivalModel;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class EditArrivalPresenter_Factory implements tk0.e<EditArrivalPresenter> {
    private final j<EditArrivalModel> modelProvider;

    private EditArrivalPresenter_Factory(j<EditArrivalModel> jVar) {
        this.modelProvider = jVar;
    }

    public static EditArrivalPresenter_Factory create(j<EditArrivalModel> jVar) {
        return new EditArrivalPresenter_Factory(jVar);
    }

    public static EditArrivalPresenter newInstance(EditArrivalModel editArrivalModel) {
        return new EditArrivalPresenter(editArrivalModel);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public EditArrivalPresenter m260get() {
        return newInstance((EditArrivalModel) this.modelProvider.get());
    }
}
