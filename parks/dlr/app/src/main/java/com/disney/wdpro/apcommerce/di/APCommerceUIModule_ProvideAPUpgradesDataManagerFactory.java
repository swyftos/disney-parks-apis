package com.disney.wdpro.apcommerce.di;

import com.disney.wdpro.apcommerce.ui.managers.APUpgradesDataManager;
import com.disney.wdpro.apcommerce.ui.managers.APUpgradesDataManagerImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class APCommerceUIModule_ProvideAPUpgradesDataManagerFactory implements e<APUpgradesDataManager> {
    private final j<APUpgradesDataManagerImpl> apUpgradesDataManagerProvider;
    private final APCommerceUIModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private APCommerceUIModule_ProvideAPUpgradesDataManagerFactory(APCommerceUIModule aPCommerceUIModule, j<ProxyFactory> jVar, j<APUpgradesDataManagerImpl> jVar2) {
        this.module = aPCommerceUIModule;
        this.proxyFactoryProvider = jVar;
        this.apUpgradesDataManagerProvider = jVar2;
    }

    public static APCommerceUIModule_ProvideAPUpgradesDataManagerFactory create(APCommerceUIModule aPCommerceUIModule, j<ProxyFactory> jVar, j<APUpgradesDataManagerImpl> jVar2) {
        return new APCommerceUIModule_ProvideAPUpgradesDataManagerFactory(aPCommerceUIModule, jVar, jVar2);
    }

    public static APUpgradesDataManager provideAPUpgradesDataManager(APCommerceUIModule aPCommerceUIModule, ProxyFactory proxyFactory, APUpgradesDataManagerImpl aPUpgradesDataManagerImpl) {
        return (APUpgradesDataManager) i.e(aPCommerceUIModule.provideAPUpgradesDataManager(proxyFactory, aPUpgradesDataManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public APUpgradesDataManager m200get() {
        return provideAPUpgradesDataManager(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (APUpgradesDataManagerImpl) this.apUpgradesDataManagerProvider.get());
    }
}
