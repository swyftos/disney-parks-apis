package com.disney.wdpro.transportation.car_finder_ui.util;

import com.disney.wdpro.analytics.o;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class CarLocatorNewRelicUtils_Factory implements tk0.e<CarLocatorNewRelicUtils> {
    private final j<com.disney.wdpro.httpclient.authentication.f> authManagerProvider;
    private final j<o> crashHelperProvider;

    private CarLocatorNewRelicUtils_Factory(j<o> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2) {
        this.crashHelperProvider = jVar;
        this.authManagerProvider = jVar2;
    }

    public static CarLocatorNewRelicUtils_Factory create(j<o> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2) {
        return new CarLocatorNewRelicUtils_Factory(jVar, jVar2);
    }

    public static CarLocatorNewRelicUtils newInstance(o oVar, com.disney.wdpro.httpclient.authentication.f fVar) {
        return new CarLocatorNewRelicUtils(oVar, fVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CarLocatorNewRelicUtils m96get() {
        return newInstance((o) this.crashHelperProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authManagerProvider.get());
    }
}
