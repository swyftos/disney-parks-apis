package com.disney.wdpro.dine.di;

import com.disney.wdpro.dine.service.manager.cms.DineCMSApiClient;
import com.disney.wdpro.dine.service.manager.cms.DineCMSApiClientImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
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
    public DineCMSApiClient m112get() {
        return provideDineCMSApiClient(this.module, (DineCMSApiClientImpl) this.implProvider.get());
    }
}
