package com.disney.wdpro.dinecheckin.di;

import com.disney.wdpro.dinecheckin.service.manager.DineWalkUpListDataStorageManager;
import com.disney.wdpro.dinecheckin.service.manager.DineWalkUpListDataStorageManagerImpl;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DineCheckInModule_ProvidesDineWalkUpListDataStorageManagerFactory implements tk0.e<DineWalkUpListDataStorageManager> {
    private final j<DineWalkUpListDataStorageManagerImpl> implProvider;
    private final DineCheckInModule module;

    private DineCheckInModule_ProvidesDineWalkUpListDataStorageManagerFactory(DineCheckInModule dineCheckInModule, j<DineWalkUpListDataStorageManagerImpl> jVar) {
        this.module = dineCheckInModule;
        this.implProvider = jVar;
    }

    public static DineCheckInModule_ProvidesDineWalkUpListDataStorageManagerFactory create(DineCheckInModule dineCheckInModule, j<DineWalkUpListDataStorageManagerImpl> jVar) {
        return new DineCheckInModule_ProvidesDineWalkUpListDataStorageManagerFactory(dineCheckInModule, jVar);
    }

    public static DineWalkUpListDataStorageManager providesDineWalkUpListDataStorageManager(DineCheckInModule dineCheckInModule, DineWalkUpListDataStorageManagerImpl dineWalkUpListDataStorageManagerImpl) {
        return (DineWalkUpListDataStorageManager) i.e(dineCheckInModule.providesDineWalkUpListDataStorageManager(dineWalkUpListDataStorageManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DineWalkUpListDataStorageManager m115get() {
        return providesDineWalkUpListDataStorageManager(this.module, (DineWalkUpListDataStorageManagerImpl) this.implProvider.get());
    }
}
