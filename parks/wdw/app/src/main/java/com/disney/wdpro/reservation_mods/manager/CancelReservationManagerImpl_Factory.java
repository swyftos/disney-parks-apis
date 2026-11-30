package com.disney.wdpro.reservation_mods.manager;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.reservation_mods.ReservationModsConfiguration;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes26.dex */
public final class CancelReservationManagerImpl_Factory implements e<CancelReservationManagerImpl> {
    private final j<AuthenticationManager> authManagerProvider;
    private final j<ReservationModsConfiguration> configurationProvider;

    private CancelReservationManagerImpl_Factory(j<AuthenticationManager> jVar, j<ReservationModsConfiguration> jVar2) {
        this.authManagerProvider = jVar;
        this.configurationProvider = jVar2;
    }

    public static CancelReservationManagerImpl_Factory create(j<AuthenticationManager> jVar, j<ReservationModsConfiguration> jVar2) {
        return new CancelReservationManagerImpl_Factory(jVar, jVar2);
    }

    public static CancelReservationManagerImpl newInstance(AuthenticationManager authenticationManager, ReservationModsConfiguration reservationModsConfiguration) {
        return new CancelReservationManagerImpl(authenticationManager, reservationModsConfiguration);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CancelReservationManagerImpl m104get() {
        return newInstance((AuthenticationManager) this.authManagerProvider.get(), (ReservationModsConfiguration) this.configurationProvider.get());
    }
}
