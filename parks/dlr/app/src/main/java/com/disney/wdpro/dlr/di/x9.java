package com.disney.wdpro.dlr.di;

import com.disney.wdpro.eservices_ui.commons.business.ResortCardsApiClient;
import com.disney.wdpro.eservices_ui.commons.business.ResortCardsApiClientImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class x9 implements tk0.e<ResortCardsApiClient> {
    private final t9 module;
    private final tk0.j<ProxyFactory> proxyFactoryProvider;
    private final tk0.j<ResortCardsApiClientImpl> resortCardsApiClientProvider;

    private x9(t9 t9Var, tk0.j<ProxyFactory> jVar, tk0.j<ResortCardsApiClientImpl> jVar2) {
        this.module = t9Var;
        this.proxyFactoryProvider = jVar;
        this.resortCardsApiClientProvider = jVar2;
    }

    public static x9 a(t9 t9Var, tk0.j<ProxyFactory> jVar, tk0.j<ResortCardsApiClientImpl> jVar2) {
        return new x9(t9Var, jVar, jVar2);
    }

    public static ResortCardsApiClient c(t9 t9Var, ProxyFactory proxyFactory, ResortCardsApiClientImpl resortCardsApiClientImpl) {
        return (ResortCardsApiClient) tk0.i.e(t9Var.d(proxyFactory, resortCardsApiClientImpl));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ResortCardsApiClient get() {
        return c(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (ResortCardsApiClientImpl) this.resortCardsApiClientProvider.get());
    }
}
