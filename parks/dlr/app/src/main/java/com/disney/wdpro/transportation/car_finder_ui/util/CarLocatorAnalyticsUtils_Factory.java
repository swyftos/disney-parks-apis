package com.disney.wdpro.transportation.car_finder_ui.util;

import com.disney.wdpro.analytics.k;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class CarLocatorAnalyticsUtils_Factory implements tk0.e<CarLocatorAnalyticsUtils> {
    private final j<k> analyticsHelperProvider;

    private CarLocatorAnalyticsUtils_Factory(j<k> jVar) {
        this.analyticsHelperProvider = jVar;
    }

    public static CarLocatorAnalyticsUtils_Factory create(j<k> jVar) {
        return new CarLocatorAnalyticsUtils_Factory(jVar);
    }

    public static CarLocatorAnalyticsUtils newInstance(k kVar) {
        return new CarLocatorAnalyticsUtils(kVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CarLocatorAnalyticsUtils m95get() {
        return newInstance((k) this.analyticsHelperProvider.get());
    }
}
