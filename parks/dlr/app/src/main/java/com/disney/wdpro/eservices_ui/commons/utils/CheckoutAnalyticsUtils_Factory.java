package com.disney.wdpro.eservices_ui.commons.utils;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class CheckoutAnalyticsUtils_Factory implements e<CheckoutAnalyticsUtils> {
    private final j<k> analyticsHelperProvider;
    private final j<DateTimeUtils> dateTimeUtilsProvider;
    private final j<x> timeProvider;

    private CheckoutAnalyticsUtils_Factory(j<k> jVar, j<DateTimeUtils> jVar2, j<x> jVar3) {
        this.analyticsHelperProvider = jVar;
        this.dateTimeUtilsProvider = jVar2;
        this.timeProvider = jVar3;
    }

    public static CheckoutAnalyticsUtils_Factory create(j<k> jVar, j<DateTimeUtils> jVar2, j<x> jVar3) {
        return new CheckoutAnalyticsUtils_Factory(jVar, jVar2, jVar3);
    }

    public static CheckoutAnalyticsUtils newInstance(k kVar, DateTimeUtils dateTimeUtils, x xVar) {
        return new CheckoutAnalyticsUtils(kVar, dateTimeUtils, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CheckoutAnalyticsUtils m42get() {
        return newInstance((k) this.analyticsHelperProvider.get(), (DateTimeUtils) this.dateTimeUtilsProvider.get(), (x) this.timeProvider.get());
    }
}
