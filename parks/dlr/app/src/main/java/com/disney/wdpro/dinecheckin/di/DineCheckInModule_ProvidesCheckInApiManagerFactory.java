package com.disney.wdpro.dinecheckin.di;

import com.disney.wdpro.dinecheckin.service.manager.CheckInApiManager;
import com.disney.wdpro.dinecheckin.service.manager.CheckInApiManagerImpl;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DineCheckInModule_ProvidesCheckInApiManagerFactory implements tk0.e<CheckInApiManager> {
    private final j<CheckInApiManagerImpl> implProvider;
    private final DineCheckInModule module;

    private DineCheckInModule_ProvidesCheckInApiManagerFactory(DineCheckInModule dineCheckInModule, j<CheckInApiManagerImpl> jVar) {
        this.module = dineCheckInModule;
        this.implProvider = jVar;
    }

    public static DineCheckInModule_ProvidesCheckInApiManagerFactory create(DineCheckInModule dineCheckInModule, j<CheckInApiManagerImpl> jVar) {
        return new DineCheckInModule_ProvidesCheckInApiManagerFactory(dineCheckInModule, jVar);
    }

    public static CheckInApiManager providesCheckInApiManager(DineCheckInModule dineCheckInModule, CheckInApiManagerImpl checkInApiManagerImpl) {
        return (CheckInApiManager) i.e(dineCheckInModule.providesCheckInApiManager(checkInApiManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CheckInApiManager m114get() {
        return providesCheckInApiManager(this.module, (CheckInApiManagerImpl) this.implProvider.get());
    }
}
