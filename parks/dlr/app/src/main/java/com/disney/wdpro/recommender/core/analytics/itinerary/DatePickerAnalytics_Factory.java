package com.disney.wdpro.recommender.core.analytics.itinerary;

import com.disney.wdpro.analytics.k;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class DatePickerAnalytics_Factory implements e<DatePickerAnalytics> {
    private final j<k> analyticsHelperProvider;

    private DatePickerAnalytics_Factory(j<k> jVar) {
        this.analyticsHelperProvider = jVar;
    }

    public static DatePickerAnalytics_Factory create(j<k> jVar) {
        return new DatePickerAnalytics_Factory(jVar);
    }

    public static DatePickerAnalytics newInstance(k kVar) {
        return new DatePickerAnalytics(kVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DatePickerAnalytics m44get() {
        return newInstance((k) this.analyticsHelperProvider.get());
    }
}
