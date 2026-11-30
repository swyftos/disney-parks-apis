package com.disney.wdpro.transportation.car_finder_ui.util;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import jm0.j;

/* JADX INFO: loaded from: classes29.dex */
public final class CarLocatorNewRelicUtils_Factory implements jm0.e<CarLocatorNewRelicUtils> {
    private final j<AuthenticationManager> authManagerProvider;
    private final j<o> crashHelperProvider;

    private CarLocatorNewRelicUtils_Factory(j<o> jVar, j<AuthenticationManager> jVar2) {
        this.crashHelperProvider = jVar;
        this.authManagerProvider = jVar2;
    }

    public static CarLocatorNewRelicUtils_Factory create(j<o> jVar, j<AuthenticationManager> jVar2) {
        return new CarLocatorNewRelicUtils_Factory(jVar, jVar2);
    }

    public static CarLocatorNewRelicUtils newInstance(o oVar, AuthenticationManager authenticationManager) {
        return new CarLocatorNewRelicUtils(oVar, authenticationManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CarLocatorNewRelicUtils m103get() {
        return newInstance((o) this.crashHelperProvider.get(), (AuthenticationManager) this.authManagerProvider.get());
    }
}
