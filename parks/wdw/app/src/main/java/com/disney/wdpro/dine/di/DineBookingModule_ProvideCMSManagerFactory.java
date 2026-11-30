package com.disney.wdpro.dine.di;

import com.disney.wdpro.dine.service.manager.cms.DineCMSManager;
import com.disney.wdpro.dine.service.manager.cms.DineCMSManagerImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class DineBookingModule_ProvideCMSManagerFactory implements e<DineCMSManager> {
    private final j<DineCMSManagerImpl> dineCMSManagerImplProvider;
    private final DineBookingModule module;

    private DineBookingModule_ProvideCMSManagerFactory(DineBookingModule dineBookingModule, j<DineCMSManagerImpl> jVar) {
        this.module = dineBookingModule;
        this.dineCMSManagerImplProvider = jVar;
    }

    public static DineBookingModule_ProvideCMSManagerFactory create(DineBookingModule dineBookingModule, j<DineCMSManagerImpl> jVar) {
        return new DineBookingModule_ProvideCMSManagerFactory(dineBookingModule, jVar);
    }

    public static DineCMSManager provideCMSManager(DineBookingModule dineBookingModule, DineCMSManagerImpl dineCMSManagerImpl) {
        return (DineCMSManager) i.e(dineBookingModule.provideCMSManager(dineCMSManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DineCMSManager m106get() {
        return provideCMSManager(this.module, (DineCMSManagerImpl) this.dineCMSManagerImplProvider.get());
    }
}
