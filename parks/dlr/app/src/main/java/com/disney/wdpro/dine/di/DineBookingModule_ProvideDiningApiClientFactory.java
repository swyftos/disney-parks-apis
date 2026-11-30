package com.disney.wdpro.dine.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.service.business.dining.DiningApiClient;
import com.disney.wdpro.service.business.dining.DiningApiClientImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineBookingModule_ProvideDiningApiClientFactory implements e<DiningApiClient> {
    private final j<DiningApiClientImpl> diningApiClientProvider;
    private final DineBookingModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private DineBookingModule_ProvideDiningApiClientFactory(DineBookingModule dineBookingModule, j<ProxyFactory> jVar, j<DiningApiClientImpl> jVar2) {
        this.module = dineBookingModule;
        this.proxyFactoryProvider = jVar;
        this.diningApiClientProvider = jVar2;
    }

    public static DineBookingModule_ProvideDiningApiClientFactory create(DineBookingModule dineBookingModule, j<ProxyFactory> jVar, j<DiningApiClientImpl> jVar2) {
        return new DineBookingModule_ProvideDiningApiClientFactory(dineBookingModule, jVar, jVar2);
    }

    public static DiningApiClient provideDiningApiClient(DineBookingModule dineBookingModule, ProxyFactory proxyFactory, DiningApiClientImpl diningApiClientImpl) {
        return (DiningApiClient) i.e(dineBookingModule.provideDiningApiClient(proxyFactory, diningApiClientImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DiningApiClient m78get() {
        return provideDiningApiClient(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (DiningApiClientImpl) this.diningApiClientProvider.get());
    }
}
