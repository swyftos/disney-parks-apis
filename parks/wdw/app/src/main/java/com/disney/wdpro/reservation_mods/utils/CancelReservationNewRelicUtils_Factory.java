package com.disney.wdpro.reservation_mods.utils;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes26.dex */
public final class CancelReservationNewRelicUtils_Factory implements e<CancelReservationNewRelicUtils> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<o> crashHelperProvider;

    private CancelReservationNewRelicUtils_Factory(j<o> jVar, j<AuthenticationManager> jVar2) {
        this.crashHelperProvider = jVar;
        this.authenticationManagerProvider = jVar2;
    }

    public static CancelReservationNewRelicUtils_Factory create(j<o> jVar, j<AuthenticationManager> jVar2) {
        return new CancelReservationNewRelicUtils_Factory(jVar, jVar2);
    }

    public static CancelReservationNewRelicUtils newInstance(o oVar, AuthenticationManager authenticationManager) {
        return new CancelReservationNewRelicUtils(oVar, authenticationManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CancelReservationNewRelicUtils m107get() {
        return newInstance((o) this.crashHelperProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
