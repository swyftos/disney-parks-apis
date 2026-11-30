package com.disney.wdpro.eservices_ui.olci.mvp.presenter;

import com.disney.wdpro.eservices_ui.olci.mvp.model.EditNotificationsModel;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class EditNotificationsPresenter_Factory implements tk0.e<EditNotificationsPresenter> {
    private final j<EditNotificationsModel> modelProvider;

    private EditNotificationsPresenter_Factory(j<EditNotificationsModel> jVar) {
        this.modelProvider = jVar;
    }

    public static EditNotificationsPresenter_Factory create(j<EditNotificationsModel> jVar) {
        return new EditNotificationsPresenter_Factory(jVar);
    }

    public static EditNotificationsPresenter newInstance(EditNotificationsModel editNotificationsModel) {
        return new EditNotificationsPresenter(editNotificationsModel);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public EditNotificationsPresenter m262get() {
        return newInstance((EditNotificationsModel) this.modelProvider.get());
    }
}
