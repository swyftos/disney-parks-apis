package com.disney.wdpro.dine.di;

import com.disney.wdpro.dine.service.manager.DineFacilityManager;
import com.disney.wdpro.dine.service.manager.DineFacilityManagerImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineBookingModule_ProvidesDineFacilityManagerFactory implements e<DineFacilityManager> {
    private final j<DineFacilityManagerImpl> dineFacilityManagerProvider;
    private final DineBookingModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private DineBookingModule_ProvidesDineFacilityManagerFactory(DineBookingModule dineBookingModule, j<ProxyFactory> jVar, j<DineFacilityManagerImpl> jVar2) {
        this.module = dineBookingModule;
        this.proxyFactoryProvider = jVar;
        this.dineFacilityManagerProvider = jVar2;
    }

    public static DineBookingModule_ProvidesDineFacilityManagerFactory create(DineBookingModule dineBookingModule, j<ProxyFactory> jVar, j<DineFacilityManagerImpl> jVar2) {
        return new DineBookingModule_ProvidesDineFacilityManagerFactory(dineBookingModule, jVar, jVar2);
    }

    public static DineFacilityManager providesDineFacilityManager(DineBookingModule dineBookingModule, ProxyFactory proxyFactory, DineFacilityManagerImpl dineFacilityManagerImpl) {
        return (DineFacilityManager) i.e(dineBookingModule.providesDineFacilityManager(proxyFactory, dineFacilityManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DineFacilityManager m87get() {
        return providesDineFacilityManager(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (DineFacilityManagerImpl) this.dineFacilityManagerProvider.get());
    }
}
