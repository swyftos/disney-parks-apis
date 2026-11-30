package com.disney.wdpro.opp.dine.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.opp.dine.common.order.OrdersDataProcessingManager;
import com.disney.wdpro.opp.dine.common.order.OrdersDataProcessingManagerImpl;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineModule_ProvideOrdersDataProcessingManagerFactory implements tk0.e<OrdersDataProcessingManager> {
    private final tk0.j<OrdersDataProcessingManagerImpl> implProvider;
    private final OppDineModule module;
    private final tk0.j<ProxyFactory> proxyFactoryProvider;

    private OppDineModule_ProvideOrdersDataProcessingManagerFactory(OppDineModule oppDineModule, tk0.j<ProxyFactory> jVar, tk0.j<OrdersDataProcessingManagerImpl> jVar2) {
        this.module = oppDineModule;
        this.proxyFactoryProvider = jVar;
        this.implProvider = jVar2;
    }

    public static OppDineModule_ProvideOrdersDataProcessingManagerFactory create(OppDineModule oppDineModule, tk0.j<ProxyFactory> jVar, tk0.j<OrdersDataProcessingManagerImpl> jVar2) {
        return new OppDineModule_ProvideOrdersDataProcessingManagerFactory(oppDineModule, jVar, jVar2);
    }

    public static OrdersDataProcessingManager provideOrdersDataProcessingManager(OppDineModule oppDineModule, ProxyFactory proxyFactory, OrdersDataProcessingManagerImpl ordersDataProcessingManagerImpl) {
        return (OrdersDataProcessingManager) tk0.i.e(oppDineModule.provideOrdersDataProcessingManager(proxyFactory, ordersDataProcessingManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrdersDataProcessingManager m1270get() {
        return provideOrdersDataProcessingManager(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (OrdersDataProcessingManagerImpl) this.implProvider.get());
    }
}
