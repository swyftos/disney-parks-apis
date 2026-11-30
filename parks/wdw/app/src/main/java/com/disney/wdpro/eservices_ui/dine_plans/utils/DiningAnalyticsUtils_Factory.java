package com.disney.wdpro.eservices_ui.dine_plans.utils;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes37.dex */
public final class DiningAnalyticsUtils_Factory implements e<DiningAnalyticsUtils> {
    private final j<k> analyticsHelperProvider;
    private final j<DateTimeUtils> dateTimeUtilsProvider;

    private DiningAnalyticsUtils_Factory(j<k> jVar, j<DateTimeUtils> jVar2) {
        this.analyticsHelperProvider = jVar;
        this.dateTimeUtilsProvider = jVar2;
    }

    public static DiningAnalyticsUtils_Factory create(j<k> jVar, j<DateTimeUtils> jVar2) {
        return new DiningAnalyticsUtils_Factory(jVar, jVar2);
    }

    public static DiningAnalyticsUtils newInstance(k kVar, DateTimeUtils dateTimeUtils) {
        return new DiningAnalyticsUtils(kVar, dateTimeUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DiningAnalyticsUtils m25get() {
        return newInstance((k) this.analyticsHelperProvider.get(), (DateTimeUtils) this.dateTimeUtilsProvider.get());
    }
}
