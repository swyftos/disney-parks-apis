package com.disney.wdpro.eservices_ui.olci.mvp.model;

import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import com.disney.wdpro.eservices_ui.olci.utils.ValidationUtils;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class EditArrivalModel_Factory implements e<EditArrivalModel> {
    private final j<OlciAnalyticsUtils> analyticsUtilsProvider;
    private final j<DateTimeUtils> dateTimeUtilsProvider;
    private final j<ValidationUtils> validationUtilsProvider;

    private EditArrivalModel_Factory(j<ValidationUtils> jVar, j<DateTimeUtils> jVar2, j<OlciAnalyticsUtils> jVar3) {
        this.validationUtilsProvider = jVar;
        this.dateTimeUtilsProvider = jVar2;
        this.analyticsUtilsProvider = jVar3;
    }

    public static EditArrivalModel_Factory create(j<ValidationUtils> jVar, j<DateTimeUtils> jVar2, j<OlciAnalyticsUtils> jVar3) {
        return new EditArrivalModel_Factory(jVar, jVar2, jVar3);
    }

    public static EditArrivalModel newInstance(ValidationUtils validationUtils, DateTimeUtils dateTimeUtils, OlciAnalyticsUtils olciAnalyticsUtils) {
        return new EditArrivalModel(validationUtils, dateTimeUtils, olciAnalyticsUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public EditArrivalModel m250get() {
        return newInstance((ValidationUtils) this.validationUtilsProvider.get(), (DateTimeUtils) this.dateTimeUtilsProvider.get(), (OlciAnalyticsUtils) this.analyticsUtilsProvider.get());
    }
}
