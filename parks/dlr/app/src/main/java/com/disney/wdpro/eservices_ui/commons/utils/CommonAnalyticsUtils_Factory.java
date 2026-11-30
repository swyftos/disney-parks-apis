package com.disney.wdpro.eservices_ui.commons.utils;

import com.disney.wdpro.analytics.k;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class CommonAnalyticsUtils_Factory implements e<CommonAnalyticsUtils> {
    private final j<k> analyticsHelperProvider;
    private final j<DateTimeUtils> dateTimeUtilsProvider;

    private CommonAnalyticsUtils_Factory(j<DateTimeUtils> jVar, j<k> jVar2) {
        this.dateTimeUtilsProvider = jVar;
        this.analyticsHelperProvider = jVar2;
    }

    public static CommonAnalyticsUtils_Factory create(j<DateTimeUtils> jVar, j<k> jVar2) {
        return new CommonAnalyticsUtils_Factory(jVar, jVar2);
    }

    public static CommonAnalyticsUtils newInstance(DateTimeUtils dateTimeUtils, k kVar) {
        return new CommonAnalyticsUtils(dateTimeUtils, kVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CommonAnalyticsUtils m43get() {
        return newInstance((DateTimeUtils) this.dateTimeUtilsProvider.get(), (k) this.analyticsHelperProvider.get());
    }
}
