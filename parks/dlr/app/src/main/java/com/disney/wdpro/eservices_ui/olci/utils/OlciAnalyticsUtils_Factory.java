package com.disney.wdpro.eservices_ui.olci.utils;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class OlciAnalyticsUtils_Factory implements e<OlciAnalyticsUtils> {
    private final j<k> analyticsHelperProvider;
    private final j<DateTimeUtils> dateTimeUtilsProvider;

    private OlciAnalyticsUtils_Factory(j<k> jVar, j<DateTimeUtils> jVar2) {
        this.analyticsHelperProvider = jVar;
        this.dateTimeUtilsProvider = jVar2;
    }

    public static OlciAnalyticsUtils_Factory create(j<k> jVar, j<DateTimeUtils> jVar2) {
        return new OlciAnalyticsUtils_Factory(jVar, jVar2);
    }

    public static OlciAnalyticsUtils newInstance(k kVar, DateTimeUtils dateTimeUtils) {
        return new OlciAnalyticsUtils(kVar, dateTimeUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OlciAnalyticsUtils m357get() {
        return newInstance((k) this.analyticsHelperProvider.get(), (DateTimeUtils) this.dateTimeUtilsProvider.get());
    }
}
