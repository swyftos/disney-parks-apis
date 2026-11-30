package com.disney.wdpro.opp.dine.mvvm.router.presentation.di;

import tk0.e;
import tk0.i;
import yp.b;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderRouterActivityModule_ProvideDispatcherProviderFactory implements e<b> {
    private final MobileOrderRouterActivityModule module;

    private MobileOrderRouterActivityModule_ProvideDispatcherProviderFactory(MobileOrderRouterActivityModule mobileOrderRouterActivityModule) {
        this.module = mobileOrderRouterActivityModule;
    }

    public static MobileOrderRouterActivityModule_ProvideDispatcherProviderFactory create(MobileOrderRouterActivityModule mobileOrderRouterActivityModule) {
        return new MobileOrderRouterActivityModule_ProvideDispatcherProviderFactory(mobileOrderRouterActivityModule);
    }

    public static b provideDispatcherProvider(MobileOrderRouterActivityModule mobileOrderRouterActivityModule) {
        return (b) i.e(mobileOrderRouterActivityModule.provideDispatcherProvider());
    }

    public b get() {
        return provideDispatcherProvider(this.module);
    }
}
