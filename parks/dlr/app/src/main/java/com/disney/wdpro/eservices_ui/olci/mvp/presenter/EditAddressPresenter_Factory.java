package com.disney.wdpro.eservices_ui.olci.mvp.presenter;

import com.disney.wdpro.eservices_ui.olci.mvp.model.EditAddressModel;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class EditAddressPresenter_Factory implements tk0.e<EditAddressPresenter> {
    private final j<EditAddressModel> modelProvider;

    private EditAddressPresenter_Factory(j<EditAddressModel> jVar) {
        this.modelProvider = jVar;
    }

    public static EditAddressPresenter_Factory create(j<EditAddressModel> jVar) {
        return new EditAddressPresenter_Factory(jVar);
    }

    public static EditAddressPresenter newInstance(EditAddressModel editAddressModel) {
        return new EditAddressPresenter(editAddressModel);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public EditAddressPresenter m259get() {
        return newInstance((EditAddressModel) this.modelProvider.get());
    }
}
