package com.disney.wdpro.commerce_hybrid_ui.park_reservations.managers;

import com.disney.wdpro.httpclient.authentication.f;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class ParkReservationsDataManagerImpl_Factory implements e<ParkReservationsDataManagerImpl> {
    private final j<f> authenticationManagerProvider;

    private ParkReservationsDataManagerImpl_Factory(j<f> jVar) {
        this.authenticationManagerProvider = jVar;
    }

    public static ParkReservationsDataManagerImpl_Factory create(j<f> jVar) {
        return new ParkReservationsDataManagerImpl_Factory(jVar);
    }

    public static ParkReservationsDataManagerImpl newInstance(f fVar) {
        return new ParkReservationsDataManagerImpl(fVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ParkReservationsDataManagerImpl m41get() {
        return newInstance((f) this.authenticationManagerProvider.get());
    }
}
