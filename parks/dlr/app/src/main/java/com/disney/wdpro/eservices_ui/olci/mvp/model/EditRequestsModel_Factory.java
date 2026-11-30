package com.disney.wdpro.eservices_ui.olci.mvp.model;

import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class EditRequestsModel_Factory implements e<EditRequestsModel> {
    private final j<OlciAnalyticsUtils> analyticsUtilsProvider;

    private EditRequestsModel_Factory(j<OlciAnalyticsUtils> jVar) {
        this.analyticsUtilsProvider = jVar;
    }

    public static EditRequestsModel_Factory create(j<OlciAnalyticsUtils> jVar) {
        return new EditRequestsModel_Factory(jVar);
    }

    public static EditRequestsModel newInstance(OlciAnalyticsUtils olciAnalyticsUtils) {
        return new EditRequestsModel(olciAnalyticsUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public EditRequestsModel m252get() {
        return newInstance((OlciAnalyticsUtils) this.analyticsUtilsProvider.get());
    }
}
