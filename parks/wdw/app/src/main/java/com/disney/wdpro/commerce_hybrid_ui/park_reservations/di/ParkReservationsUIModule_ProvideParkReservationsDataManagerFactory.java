package com.disney.wdpro.commerce_hybrid_ui.park_reservations.di;

import com.disney.wdpro.commerce_hybrid_ui.park_reservations.managers.ParkReservationsDataManager;
import com.disney.wdpro.commerce_hybrid_ui.park_reservations.managers.ParkReservationsDataManagerImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes35.dex */
public final class ParkReservationsUIModule_ProvideParkReservationsDataManagerFactory implements e<ParkReservationsDataManager> {
    private final ParkReservationsUIModule module;
    private final j<ParkReservationsDataManagerImpl> parkReservationsDataManagerProvider;
    private final j<ProxyFactory> proxyFactoryProvider;

    private ParkReservationsUIModule_ProvideParkReservationsDataManagerFactory(ParkReservationsUIModule parkReservationsUIModule, j<ProxyFactory> jVar, j<ParkReservationsDataManagerImpl> jVar2) {
        this.module = parkReservationsUIModule;
        this.proxyFactoryProvider = jVar;
        this.parkReservationsDataManagerProvider = jVar2;
    }

    public static ParkReservationsUIModule_ProvideParkReservationsDataManagerFactory create(ParkReservationsUIModule parkReservationsUIModule, j<ProxyFactory> jVar, j<ParkReservationsDataManagerImpl> jVar2) {
        return new ParkReservationsUIModule_ProvideParkReservationsDataManagerFactory(parkReservationsUIModule, jVar, jVar2);
    }

    public static ParkReservationsDataManager provideParkReservationsDataManager(ParkReservationsUIModule parkReservationsUIModule, ProxyFactory proxyFactory, ParkReservationsDataManagerImpl parkReservationsDataManagerImpl) {
        return (ParkReservationsDataManager) i.e(parkReservationsUIModule.provideParkReservationsDataManager(proxyFactory, parkReservationsDataManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ParkReservationsDataManager m28get() {
        return provideParkReservationsDataManager(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (ParkReservationsDataManagerImpl) this.parkReservationsDataManagerProvider.get());
    }
}
