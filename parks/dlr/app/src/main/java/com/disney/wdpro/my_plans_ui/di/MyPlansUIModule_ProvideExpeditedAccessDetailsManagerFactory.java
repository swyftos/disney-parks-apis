package com.disney.wdpro.my_plans_ui.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManager;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class MyPlansUIModule_ProvideExpeditedAccessDetailsManagerFactory implements tk0.e<EADetailsManager> {
    private final j<EADetailsManagerImpl> expeditedAccessDetailsManagerProvider;
    private final MyPlansUIModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private MyPlansUIModule_ProvideExpeditedAccessDetailsManagerFactory(MyPlansUIModule myPlansUIModule, j<ProxyFactory> jVar, j<EADetailsManagerImpl> jVar2) {
        this.module = myPlansUIModule;
        this.proxyFactoryProvider = jVar;
        this.expeditedAccessDetailsManagerProvider = jVar2;
    }

    public static MyPlansUIModule_ProvideExpeditedAccessDetailsManagerFactory create(MyPlansUIModule myPlansUIModule, j<ProxyFactory> jVar, j<EADetailsManagerImpl> jVar2) {
        return new MyPlansUIModule_ProvideExpeditedAccessDetailsManagerFactory(myPlansUIModule, jVar, jVar2);
    }

    public static EADetailsManager provideExpeditedAccessDetailsManager(MyPlansUIModule myPlansUIModule, ProxyFactory proxyFactory, EADetailsManagerImpl eADetailsManagerImpl) {
        return (EADetailsManager) i.e(myPlansUIModule.provideExpeditedAccessDetailsManager(proxyFactory, eADetailsManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public EADetailsManager m253get() {
        return provideExpeditedAccessDetailsManager(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (EADetailsManagerImpl) this.expeditedAccessDetailsManagerProvider.get());
    }
}
