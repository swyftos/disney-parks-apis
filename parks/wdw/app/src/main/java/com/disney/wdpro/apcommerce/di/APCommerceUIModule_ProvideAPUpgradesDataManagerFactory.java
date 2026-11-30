package com.disney.wdpro.apcommerce.di;

import com.disney.wdpro.apcommerce.ui.managers.APUpgradesDataManager;
import com.disney.wdpro.apcommerce.ui.managers.APUpgradesDataManagerImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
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
    public APUpgradesDataManager m76get() {
        return provideAPUpgradesDataManager(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (APUpgradesDataManagerImpl) this.apUpgradesDataManagerProvider.get());
    }
}
