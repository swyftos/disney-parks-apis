package com.disney.wdpro.eservices_ui.olci.utils;

import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class QRValidationUtils_Factory implements e<QRValidationUtils> {
    private final j<DateTimeUtils> dateTimeUtilsProvider;

    private QRValidationUtils_Factory(j<DateTimeUtils> jVar) {
        this.dateTimeUtilsProvider = jVar;
    }

    public static QRValidationUtils_Factory create(j<DateTimeUtils> jVar) {
        return new QRValidationUtils_Factory(jVar);
    }

    public static QRValidationUtils newInstance(DateTimeUtils dateTimeUtils) {
        return new QRValidationUtils(dateTimeUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public QRValidationUtils m360get() {
        return newInstance((DateTimeUtils) this.dateTimeUtilsProvider.get());
    }
}
