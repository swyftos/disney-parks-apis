package com.disney.wdpro.eservices_ui.olci.mvp.presenter;

import com.disney.wdpro.eservices_ui.olci.mvp.model.EditNotificationsModel;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class EditNotificationsPresenter_Factory implements jm0.e<EditNotificationsPresenter> {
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
    public EditNotificationsPresenter m164get() {
        return newInstance((EditNotificationsModel) this.modelProvider.get());
    }
}
