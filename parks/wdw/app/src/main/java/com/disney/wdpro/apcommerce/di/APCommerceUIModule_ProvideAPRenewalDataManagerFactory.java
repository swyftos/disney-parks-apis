package com.disney.wdpro.apcommerce.di;

import com.disney.wdpro.apcommerce.ui.managers.APRenewalDataManager;
import com.disney.wdpro.apcommerce.ui.managers.APRenewalDataManagerImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class APCommerceUIModule_ProvideAPRenewalDataManagerFactory implements e<APRenewalDataManager> {
    private final j<APRenewalDataManagerImpl> apRenewalDataManagerProvider;
    private final APCommerceUIModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private APCommerceUIModule_ProvideAPRenewalDataManagerFactory(APCommerceUIModule aPCommerceUIModule, j<ProxyFactory> jVar, j<APRenewalDataManagerImpl> jVar2) {
        this.module = aPCommerceUIModule;
        this.proxyFactoryProvider = jVar;
        this.apRenewalDataManagerProvider = jVar2;
    }

    public static APCommerceUIModule_ProvideAPRenewalDataManagerFactory create(APCommerceUIModule aPCommerceUIModule, j<ProxyFactory> jVar, j<APRenewalDataManagerImpl> jVar2) {
        return new APCommerceUIModule_ProvideAPRenewalDataManagerFactory(aPCommerceUIModule, jVar, jVar2);
    }

    public static APRenewalDataManager provideAPRenewalDataManager(APCommerceUIModule aPCommerceUIModule, ProxyFactory proxyFactory, APRenewalDataManagerImpl aPRenewalDataManagerImpl) {
        return (APRenewalDataManager) i.e(aPCommerceUIModule.provideAPRenewalDataManager(proxyFactory, aPRenewalDataManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public APRenewalDataManager m74get() {
        return provideAPRenewalDataManager(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (APRenewalDataManagerImpl) this.apRenewalDataManagerProvider.get());
    }
}
