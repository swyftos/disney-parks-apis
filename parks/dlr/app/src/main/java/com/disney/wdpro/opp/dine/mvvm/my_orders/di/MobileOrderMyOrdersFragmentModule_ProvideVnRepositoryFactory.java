package com.disney.wdpro.opp.dine.mvvm.my_orders.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.opp.dine.mvvm.commons.repository.VnRepository;
import com.disney.wdpro.opp.dine.mvvm.commons.repository.VnRepositoryImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderMyOrdersFragmentModule_ProvideVnRepositoryFactory implements e<VnRepository> {
    private final j<VnRepositoryImpl> implProvider;
    private final MobileOrderMyOrdersFragmentModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private MobileOrderMyOrdersFragmentModule_ProvideVnRepositoryFactory(MobileOrderMyOrdersFragmentModule mobileOrderMyOrdersFragmentModule, j<ProxyFactory> jVar, j<VnRepositoryImpl> jVar2) {
        this.module = mobileOrderMyOrdersFragmentModule;
        this.proxyFactoryProvider = jVar;
        this.implProvider = jVar2;
    }

    public static MobileOrderMyOrdersFragmentModule_ProvideVnRepositoryFactory create(MobileOrderMyOrdersFragmentModule mobileOrderMyOrdersFragmentModule, j<ProxyFactory> jVar, j<VnRepositoryImpl> jVar2) {
        return new MobileOrderMyOrdersFragmentModule_ProvideVnRepositoryFactory(mobileOrderMyOrdersFragmentModule, jVar, jVar2);
    }

    public static VnRepository provideVnRepository(MobileOrderMyOrdersFragmentModule mobileOrderMyOrdersFragmentModule, ProxyFactory proxyFactory, VnRepositoryImpl vnRepositoryImpl) {
        return (VnRepository) i.e(mobileOrderMyOrdersFragmentModule.provideVnRepository(proxyFactory, vnRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VnRepository m240get() {
        return provideVnRepository(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (VnRepositoryImpl) this.implProvider.get());
    }
}
