package com.disney.wdpro.my_plans_ui.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.my_plans_ui.manager.MyPlansManager;
import com.disney.wdpro.my_plans_ui.manager.MyPlansManagerImpl;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class MyPlansUIModule_ProvideMyPlansManagerFactory implements tk0.e<MyPlansManager> {
    private final MyPlansUIModule module;
    private final j<MyPlansManagerImpl> myPlansManagerProvider;
    private final j<ProxyFactory> proxyFactoryProvider;

    private MyPlansUIModule_ProvideMyPlansManagerFactory(MyPlansUIModule myPlansUIModule, j<ProxyFactory> jVar, j<MyPlansManagerImpl> jVar2) {
        this.module = myPlansUIModule;
        this.proxyFactoryProvider = jVar;
        this.myPlansManagerProvider = jVar2;
    }

    public static MyPlansUIModule_ProvideMyPlansManagerFactory create(MyPlansUIModule myPlansUIModule, j<ProxyFactory> jVar, j<MyPlansManagerImpl> jVar2) {
        return new MyPlansUIModule_ProvideMyPlansManagerFactory(myPlansUIModule, jVar, jVar2);
    }

    public static MyPlansManager provideMyPlansManager(MyPlansUIModule myPlansUIModule, ProxyFactory proxyFactory, MyPlansManagerImpl myPlansManagerImpl) {
        return (MyPlansManager) i.e(myPlansUIModule.provideMyPlansManager(proxyFactory, myPlansManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MyPlansManager m263get() {
        return provideMyPlansManager(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (MyPlansManagerImpl) this.myPlansManagerProvider.get());
    }
}
