package com.disney.wdpro.transportation.car_finder_ui.data.remote.service;

import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.httpclient.y;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class GuestParkingServiceImpl_Factory implements e<GuestParkingServiceImpl> {
    private final j<f> authManagerProvider;
    private final j<y> clientProvider;
    private final j<GuestParkingEnvironment> environmentProvider;

    private GuestParkingServiceImpl_Factory(j<f> jVar, j<y> jVar2, j<GuestParkingEnvironment> jVar3) {
        this.authManagerProvider = jVar;
        this.clientProvider = jVar2;
        this.environmentProvider = jVar3;
    }

    public static GuestParkingServiceImpl_Factory create(j<f> jVar, j<y> jVar2, j<GuestParkingEnvironment> jVar3) {
        return new GuestParkingServiceImpl_Factory(jVar, jVar2, jVar3);
    }

    public static GuestParkingServiceImpl newInstance(f fVar, y yVar, GuestParkingEnvironment guestParkingEnvironment) {
        return new GuestParkingServiceImpl(fVar, yVar, guestParkingEnvironment);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GuestParkingServiceImpl m67get() {
        return newInstance((f) this.authManagerProvider.get(), (y) this.clientProvider.get(), (GuestParkingEnvironment) this.environmentProvider.get());
    }
}
