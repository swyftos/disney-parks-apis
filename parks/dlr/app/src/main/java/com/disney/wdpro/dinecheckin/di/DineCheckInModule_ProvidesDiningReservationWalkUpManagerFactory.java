package com.disney.wdpro.dinecheckin.di;

import com.disney.wdpro.dinecheckin.service.manager.DiningReservationWalkUpManager;
import com.disney.wdpro.dinecheckin.service.manager.DiningReservationWalkUpManagerImpl;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DineCheckInModule_ProvidesDiningReservationWalkUpManagerFactory implements tk0.e<DiningReservationWalkUpManager> {
    private final j<DiningReservationWalkUpManagerImpl> implProvider;
    private final DineCheckInModule module;

    private DineCheckInModule_ProvidesDiningReservationWalkUpManagerFactory(DineCheckInModule dineCheckInModule, j<DiningReservationWalkUpManagerImpl> jVar) {
        this.module = dineCheckInModule;
        this.implProvider = jVar;
    }

    public static DineCheckInModule_ProvidesDiningReservationWalkUpManagerFactory create(DineCheckInModule dineCheckInModule, j<DiningReservationWalkUpManagerImpl> jVar) {
        return new DineCheckInModule_ProvidesDiningReservationWalkUpManagerFactory(dineCheckInModule, jVar);
    }

    public static DiningReservationWalkUpManager providesDiningReservationWalkUpManager(DineCheckInModule dineCheckInModule, DiningReservationWalkUpManagerImpl diningReservationWalkUpManagerImpl) {
        return (DiningReservationWalkUpManager) i.e(dineCheckInModule.providesDiningReservationWalkUpManager(diningReservationWalkUpManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DiningReservationWalkUpManager m116get() {
        return providesDiningReservationWalkUpManager(this.module, (DiningReservationWalkUpManagerImpl) this.implProvider.get());
    }
}
