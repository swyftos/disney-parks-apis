package com.disney.wdpro.eservices_ui.olci.mvp.model;

import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.olci.utils.NotificationAnalyticsUtils;
import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import com.disney.wdpro.eservices_ui.olci.utils.ParsingUtils;
import com.disney.wdpro.eservices_ui.olci.utils.ValidationUtils;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class EditNotificationsModel_Factory implements e<EditNotificationsModel> {
    private final j<OlciAnalyticsUtils> analyticsUtilsProvider;
    private final j<DateTimeUtils> dateTimeUtilsProvider;
    private final j<NotificationAnalyticsUtils> notificationUtilsProvider;
    private final j<ParsingUtils> parsingUtilsProvider;
    private final j<ValidationUtils> validationUtilsProvider;

    private EditNotificationsModel_Factory(j<ValidationUtils> jVar, j<DateTimeUtils> jVar2, j<OlciAnalyticsUtils> jVar3, j<NotificationAnalyticsUtils> jVar4, j<ParsingUtils> jVar5) {
        this.validationUtilsProvider = jVar;
        this.dateTimeUtilsProvider = jVar2;
        this.analyticsUtilsProvider = jVar3;
        this.notificationUtilsProvider = jVar4;
        this.parsingUtilsProvider = jVar5;
    }

    public static EditNotificationsModel_Factory create(j<ValidationUtils> jVar, j<DateTimeUtils> jVar2, j<OlciAnalyticsUtils> jVar3, j<NotificationAnalyticsUtils> jVar4, j<ParsingUtils> jVar5) {
        return new EditNotificationsModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static EditNotificationsModel newInstance(ValidationUtils validationUtils, DateTimeUtils dateTimeUtils, OlciAnalyticsUtils olciAnalyticsUtils, NotificationAnalyticsUtils notificationAnalyticsUtils, ParsingUtils parsingUtils) {
        return new EditNotificationsModel(validationUtils, dateTimeUtils, olciAnalyticsUtils, notificationAnalyticsUtils, parsingUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public EditNotificationsModel m251get() {
        return newInstance((ValidationUtils) this.validationUtilsProvider.get(), (DateTimeUtils) this.dateTimeUtilsProvider.get(), (OlciAnalyticsUtils) this.analyticsUtilsProvider.get(), (NotificationAnalyticsUtils) this.notificationUtilsProvider.get(), (ParsingUtils) this.parsingUtilsProvider.get());
    }
}
