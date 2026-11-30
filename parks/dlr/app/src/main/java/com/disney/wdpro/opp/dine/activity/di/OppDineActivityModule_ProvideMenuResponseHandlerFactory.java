package com.disney.wdpro.opp.dine.activity.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.opp.dine.launcher.handler.MobileOrderMenuHandler;
import com.disney.wdpro.opp.dine.launcher.handler.MobileOrderMenuHandlerImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineActivityModule_ProvideMenuResponseHandlerFactory implements e<MobileOrderMenuHandler> {
    private final j<MobileOrderMenuHandlerImpl> implProvider;
    private final OppDineActivityModule module;
    private final j<ProxyFactory> proxyProvider;

    private OppDineActivityModule_ProvideMenuResponseHandlerFactory(OppDineActivityModule oppDineActivityModule, j<ProxyFactory> jVar, j<MobileOrderMenuHandlerImpl> jVar2) {
        this.module = oppDineActivityModule;
        this.proxyProvider = jVar;
        this.implProvider = jVar2;
    }

    public static OppDineActivityModule_ProvideMenuResponseHandlerFactory create(OppDineActivityModule oppDineActivityModule, j<ProxyFactory> jVar, j<MobileOrderMenuHandlerImpl> jVar2) {
        return new OppDineActivityModule_ProvideMenuResponseHandlerFactory(oppDineActivityModule, jVar, jVar2);
    }

    public static MobileOrderMenuHandler provideMenuResponseHandler(OppDineActivityModule oppDineActivityModule, ProxyFactory proxyFactory, MobileOrderMenuHandlerImpl mobileOrderMenuHandlerImpl) {
        return (MobileOrderMenuHandler) i.e(oppDineActivityModule.provideMenuResponseHandler(proxyFactory, mobileOrderMenuHandlerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderMenuHandler m977get() {
        return provideMenuResponseHandler(this.module, (ProxyFactory) this.proxyProvider.get(), (MobileOrderMenuHandlerImpl) this.implProvider.get());
    }
}
