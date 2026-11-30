package com.disney.wdpro.opp.dine.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.opp.dine.service.manager.OrderPlatformInitializer;
import com.disney.wdpro.opp.dine.service.manager.OrderPlatformInitializerImpl;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineModule_ProvideOrderPlatformInitializerFactory implements tk0.e<OrderPlatformInitializer> {
    private final tk0.j<OrderPlatformInitializerImpl> implProvider;
    private final OppDineModule module;
    private final tk0.j<ProxyFactory> proxyFactoryProvider;

    private OppDineModule_ProvideOrderPlatformInitializerFactory(OppDineModule oppDineModule, tk0.j<ProxyFactory> jVar, tk0.j<OrderPlatformInitializerImpl> jVar2) {
        this.module = oppDineModule;
        this.proxyFactoryProvider = jVar;
        this.implProvider = jVar2;
    }

    public static OppDineModule_ProvideOrderPlatformInitializerFactory create(OppDineModule oppDineModule, tk0.j<ProxyFactory> jVar, tk0.j<OrderPlatformInitializerImpl> jVar2) {
        return new OppDineModule_ProvideOrderPlatformInitializerFactory(oppDineModule, jVar, jVar2);
    }

    public static OrderPlatformInitializer provideOrderPlatformInitializer(OppDineModule oppDineModule, ProxyFactory proxyFactory, OrderPlatformInitializerImpl orderPlatformInitializerImpl) {
        return (OrderPlatformInitializer) tk0.i.e(oppDineModule.provideOrderPlatformInitializer(proxyFactory, orderPlatformInitializerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrderPlatformInitializer m1268get() {
        return provideOrderPlatformInitializer(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (OrderPlatformInitializerImpl) this.implProvider.get());
    }
}
