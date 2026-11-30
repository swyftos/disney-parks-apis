package com.disney.wdpro.reservation_mods.utils;

import com.disney.wdpro.analytics.k;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes26.dex */
public final class CancelReservationAnalyticsUtils_Factory implements e<CancelReservationAnalyticsUtils> {
    private final j<k> analyticsHelperProvider;

    private CancelReservationAnalyticsUtils_Factory(j<k> jVar) {
        this.analyticsHelperProvider = jVar;
    }

    public static CancelReservationAnalyticsUtils_Factory create(j<k> jVar) {
        return new CancelReservationAnalyticsUtils_Factory(jVar);
    }

    public static CancelReservationAnalyticsUtils newInstance(k kVar) {
        return new CancelReservationAnalyticsUtils(kVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CancelReservationAnalyticsUtils m106get() {
        return newInstance((k) this.analyticsHelperProvider.get());
    }
}
