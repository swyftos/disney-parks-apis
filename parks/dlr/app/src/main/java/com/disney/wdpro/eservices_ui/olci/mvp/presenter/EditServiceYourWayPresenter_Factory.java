package com.disney.wdpro.eservices_ui.olci.mvp.presenter;

import com.disney.wdpro.eservices_ui.olci.mvp.model.ServiceYourWayModel;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class EditServiceYourWayPresenter_Factory implements tk0.e<EditServiceYourWayPresenter> {
    private final j<ServiceYourWayModel> modelProvider;

    private EditServiceYourWayPresenter_Factory(j<ServiceYourWayModel> jVar) {
        this.modelProvider = jVar;
    }

    public static EditServiceYourWayPresenter_Factory create(j<ServiceYourWayModel> jVar) {
        return new EditServiceYourWayPresenter_Factory(jVar);
    }

    public static EditServiceYourWayPresenter newInstance(ServiceYourWayModel serviceYourWayModel) {
        return new EditServiceYourWayPresenter(serviceYourWayModel);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public EditServiceYourWayPresenter m264get() {
        return newInstance((ServiceYourWayModel) this.modelProvider.get());
    }
}
