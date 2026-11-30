package com.disney.wdpro.dine.di;

import com.disney.wdpro.dine.service.manager.cms.DineCMSApiClient;
import com.disney.wdpro.dine.service.manager.cms.DineCMSApiClientImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineBookingModule_ProvideDineCMSApiClientFactory implements e<DineCMSApiClient> {
    private final j<DineCMSApiClientImpl> implProvider;
    private final DineBookingModule module;

    private DineBookingModule_ProvideDineCMSApiClientFactory(DineBookingModule dineBookingModule, j<DineCMSApiClientImpl> jVar) {
        this.module = dineBookingModule;
        this.implProvider = jVar;
    }

    public static DineBookingModule_ProvideDineCMSApiClientFactory create(DineBookingModule dineBookingModule, j<DineCMSApiClientImpl> jVar) {
        return new DineBookingModule_ProvideDineCMSApiClientFactory(dineBookingModule, jVar);
    }

    public static DineCMSApiClient provideDineCMSApiClient(DineBookingModule dineBookingModule, DineCMSApiClientImpl dineCMSApiClientImpl) {
        return (DineCMSApiClient) i.e(dineBookingModule.provideDineCMSApiClient(dineCMSApiClientImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DineCMSApiClient m76get() {
        return provideDineCMSApiClient(this.module, (DineCMSApiClientImpl) this.implProvider.get());
    }
}
