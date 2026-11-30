package com.disney.wdpro.apcommerce.di;

import com.disney.wdpro.apcommerce.ui.managers.APSalesDataManager;
import com.disney.wdpro.apcommerce.ui.managers.APSalesDataManagerImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class APCommerceUIModule_ProvideAPSalesDataManagerFactory implements e<APSalesDataManager> {
    private final j<APSalesDataManagerImpl> apSalesDataManagerProvider;
    private final APCommerceUIModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private APCommerceUIModule_ProvideAPSalesDataManagerFactory(APCommerceUIModule aPCommerceUIModule, j<ProxyFactory> jVar, j<APSalesDataManagerImpl> jVar2) {
        this.module = aPCommerceUIModule;
        this.proxyFactoryProvider = jVar;
        this.apSalesDataManagerProvider = jVar2;
    }

    public static APCommerceUIModule_ProvideAPSalesDataManagerFactory create(APCommerceUIModule aPCommerceUIModule, j<ProxyFactory> jVar, j<APSalesDataManagerImpl> jVar2) {
        return new APCommerceUIModule_ProvideAPSalesDataManagerFactory(aPCommerceUIModule, jVar, jVar2);
    }

    public static APSalesDataManager provideAPSalesDataManager(APCommerceUIModule aPCommerceUIModule, ProxyFactory proxyFactory, APSalesDataManagerImpl aPSalesDataManagerImpl) {
        return (APSalesDataManager) i.e(aPCommerceUIModule.provideAPSalesDataManager(proxyFactory, aPSalesDataManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public APSalesDataManager m199get() {
        return provideAPSalesDataManager(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (APSalesDataManagerImpl) this.apSalesDataManagerProvider.get());
    }
}
