package com.disney.wdpro.transportation.car_finder_ui.data.remote;

import com.disney.wdpro.transportation.car_finder_ui.data.remote.service.GuestParkingService;
import com.disney.wdpro.transportation.car_finder_ui.util.Executor;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class GuestParkingDetailRepositoryImpl_Factory implements e<GuestParkingDetailRepositoryImpl> {
    private final j<Executor> executorProvider;
    private final j<GuestParkingService> guestParkingServiceProvider;

    private GuestParkingDetailRepositoryImpl_Factory(j<GuestParkingService> jVar, j<Executor> jVar2) {
        this.guestParkingServiceProvider = jVar;
        this.executorProvider = jVar2;
    }

    public static GuestParkingDetailRepositoryImpl_Factory create(j<GuestParkingService> jVar, j<Executor> jVar2) {
        return new GuestParkingDetailRepositoryImpl_Factory(jVar, jVar2);
    }

    public static GuestParkingDetailRepositoryImpl newInstance(GuestParkingService guestParkingService, Executor executor) {
        return new GuestParkingDetailRepositoryImpl(guestParkingService, executor);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GuestParkingDetailRepositoryImpl m66get() {
        return newInstance((GuestParkingService) this.guestParkingServiceProvider.get(), (Executor) this.executorProvider.get());
    }
}
