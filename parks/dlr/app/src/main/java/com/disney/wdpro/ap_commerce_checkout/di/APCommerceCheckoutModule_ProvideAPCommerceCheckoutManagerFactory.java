package com.disney.wdpro.ap_commerce_checkout.di;

import com.disney.wdpro.ap_commerce_checkout.APCommerceCheckoutManager;
import com.disney.wdpro.ap_commerce_checkout.APCommerceCheckoutManagerImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class APCommerceCheckoutModule_ProvideAPCommerceCheckoutManagerFactory implements e<APCommerceCheckoutManager> {
    private final j<APCommerceCheckoutManagerImpl> implProvider;
    private final APCommerceCheckoutModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private APCommerceCheckoutModule_ProvideAPCommerceCheckoutManagerFactory(APCommerceCheckoutModule aPCommerceCheckoutModule, j<ProxyFactory> jVar, j<APCommerceCheckoutManagerImpl> jVar2) {
        this.module = aPCommerceCheckoutModule;
        this.proxyFactoryProvider = jVar;
        this.implProvider = jVar2;
    }

    public static APCommerceCheckoutModule_ProvideAPCommerceCheckoutManagerFactory create(APCommerceCheckoutModule aPCommerceCheckoutModule, j<ProxyFactory> jVar, j<APCommerceCheckoutManagerImpl> jVar2) {
        return new APCommerceCheckoutModule_ProvideAPCommerceCheckoutManagerFactory(aPCommerceCheckoutModule, jVar, jVar2);
    }

    public static APCommerceCheckoutManager provideAPCommerceCheckoutManager(APCommerceCheckoutModule aPCommerceCheckoutModule, ProxyFactory proxyFactory, APCommerceCheckoutManagerImpl aPCommerceCheckoutManagerImpl) {
        return (APCommerceCheckoutManager) i.e(aPCommerceCheckoutModule.provideAPCommerceCheckoutManager(proxyFactory, aPCommerceCheckoutManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public APCommerceCheckoutManager m9get() {
        return provideAPCommerceCheckoutManager(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (APCommerceCheckoutManagerImpl) this.implProvider.get());
    }
}
