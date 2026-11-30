package com.disney.wdpro.transportation.car_finder_ui.data.remote.service;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.x;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes29.dex */
public final class GuestParkingServiceImpl_Factory implements e<GuestParkingServiceImpl> {
    private final j<AuthenticationManager> authManagerProvider;
    private final j<x> clientProvider;
    private final j<GuestParkingEnvironment> environmentProvider;

    private GuestParkingServiceImpl_Factory(j<AuthenticationManager> jVar, j<x> jVar2, j<GuestParkingEnvironment> jVar3) {
        this.authManagerProvider = jVar;
        this.clientProvider = jVar2;
        this.environmentProvider = jVar3;
    }

    public static GuestParkingServiceImpl_Factory create(j<AuthenticationManager> jVar, j<x> jVar2, j<GuestParkingEnvironment> jVar3) {
        return new GuestParkingServiceImpl_Factory(jVar, jVar2, jVar3);
    }

    public static GuestParkingServiceImpl newInstance(AuthenticationManager authenticationManager, x xVar, GuestParkingEnvironment guestParkingEnvironment) {
        return new GuestParkingServiceImpl(authenticationManager, xVar, guestParkingEnvironment);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GuestParkingServiceImpl m74get() {
        return newInstance((AuthenticationManager) this.authManagerProvider.get(), (x) this.clientProvider.get(), (GuestParkingEnvironment) this.environmentProvider.get());
    }
}
