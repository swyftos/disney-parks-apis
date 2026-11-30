package com.disney.wdpro.commerce_hybrid_ui.calendar.di;

import com.disney.wdpro.commerce_hybrid_ui.calendar.managers.CommerceCalendarHybridDataManager;
import com.disney.wdpro.commerce_hybrid_ui.calendar.managers.CommerceCalendarHybridDataManagerImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class CommerceCalendarHybridUIModule_ProvideCommerceCalendarHybridDataManagerFactory implements e<CommerceCalendarHybridDataManager> {
    private final j<CommerceCalendarHybridDataManagerImpl> commerceCalendarHybridDataManagerProvider;
    private final CommerceCalendarHybridUIModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private CommerceCalendarHybridUIModule_ProvideCommerceCalendarHybridDataManagerFactory(CommerceCalendarHybridUIModule commerceCalendarHybridUIModule, j<ProxyFactory> jVar, j<CommerceCalendarHybridDataManagerImpl> jVar2) {
        this.module = commerceCalendarHybridUIModule;
        this.proxyFactoryProvider = jVar;
        this.commerceCalendarHybridDataManagerProvider = jVar2;
    }

    public static CommerceCalendarHybridUIModule_ProvideCommerceCalendarHybridDataManagerFactory create(CommerceCalendarHybridUIModule commerceCalendarHybridUIModule, j<ProxyFactory> jVar, j<CommerceCalendarHybridDataManagerImpl> jVar2) {
        return new CommerceCalendarHybridUIModule_ProvideCommerceCalendarHybridDataManagerFactory(commerceCalendarHybridUIModule, jVar, jVar2);
    }

    public static CommerceCalendarHybridDataManager provideCommerceCalendarHybridDataManager(CommerceCalendarHybridUIModule commerceCalendarHybridUIModule, ProxyFactory proxyFactory, CommerceCalendarHybridDataManagerImpl commerceCalendarHybridDataManagerImpl) {
        return (CommerceCalendarHybridDataManager) i.e(commerceCalendarHybridUIModule.provideCommerceCalendarHybridDataManager(proxyFactory, commerceCalendarHybridDataManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CommerceCalendarHybridDataManager m32get() {
        return provideCommerceCalendarHybridDataManager(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (CommerceCalendarHybridDataManagerImpl) this.commerceCalendarHybridDataManagerProvider.get());
    }
}
