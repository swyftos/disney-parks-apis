package com.disney.wdpro.commerce_hybrid_ui.park_reservations.managers;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes35.dex */
public final class ParkReservationsDataManagerImpl_Factory implements e<ParkReservationsDataManagerImpl> {
    private final j<AuthenticationManager> authenticationManagerProvider;

    private ParkReservationsDataManagerImpl_Factory(j<AuthenticationManager> jVar) {
        this.authenticationManagerProvider = jVar;
    }

    public static ParkReservationsDataManagerImpl_Factory create(j<AuthenticationManager> jVar) {
        return new ParkReservationsDataManagerImpl_Factory(jVar);
    }

    public static ParkReservationsDataManagerImpl newInstance(AuthenticationManager authenticationManager) {
        return new ParkReservationsDataManagerImpl(authenticationManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ParkReservationsDataManagerImpl m30get() {
        return newInstance((AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
