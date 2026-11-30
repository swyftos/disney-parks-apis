package com.disney.wdpro.reservation_mods.hybrid;

import com.disney.wdpro.reservation_mods.utils.CancelReservationAnalyticsUtils;
import com.google.gson.Gson;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes26.dex */
public final class WebAnalyticsPlugin_Factory implements e<WebAnalyticsPlugin> {
    private final j<CancelReservationAnalyticsUtils> analyticsUtilsProvider;
    private final j<Gson> gsonProvider;

    private WebAnalyticsPlugin_Factory(j<CancelReservationAnalyticsUtils> jVar, j<Gson> jVar2) {
        this.analyticsUtilsProvider = jVar;
        this.gsonProvider = jVar2;
    }

    public static WebAnalyticsPlugin_Factory create(j<CancelReservationAnalyticsUtils> jVar, j<Gson> jVar2) {
        return new WebAnalyticsPlugin_Factory(jVar, jVar2);
    }

    public static WebAnalyticsPlugin newInstance(CancelReservationAnalyticsUtils cancelReservationAnalyticsUtils, Gson gson) {
        return new WebAnalyticsPlugin(cancelReservationAnalyticsUtils, gson);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WebAnalyticsPlugin m102get() {
        return newInstance((CancelReservationAnalyticsUtils) this.analyticsUtilsProvider.get(), (Gson) this.gsonProvider.get());
    }
}
