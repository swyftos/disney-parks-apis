package com.disney.wdpro.commercecheckout.di.modules;

import com.disney.wdpro.commercecheckout.ui.managers.DirtyWordCheckManager;
import com.disney.wdpro.commercecheckout.ui.managers.DirtyWordCheckManagerImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class CheckoutActivityModule_ProvideDirtyWordCheckManagerFactory implements e<DirtyWordCheckManager> {
    private final j<DirtyWordCheckManagerImpl> dirtyWordCheckManagerProvider;
    private final CheckoutActivityModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private CheckoutActivityModule_ProvideDirtyWordCheckManagerFactory(CheckoutActivityModule checkoutActivityModule, j<ProxyFactory> jVar, j<DirtyWordCheckManagerImpl> jVar2) {
        this.module = checkoutActivityModule;
        this.proxyFactoryProvider = jVar;
        this.dirtyWordCheckManagerProvider = jVar2;
    }

    public static CheckoutActivityModule_ProvideDirtyWordCheckManagerFactory create(CheckoutActivityModule checkoutActivityModule, j<ProxyFactory> jVar, j<DirtyWordCheckManagerImpl> jVar2) {
        return new CheckoutActivityModule_ProvideDirtyWordCheckManagerFactory(checkoutActivityModule, jVar, jVar2);
    }

    public static DirtyWordCheckManager provideDirtyWordCheckManager(CheckoutActivityModule checkoutActivityModule, ProxyFactory proxyFactory, DirtyWordCheckManagerImpl dirtyWordCheckManagerImpl) {
        return (DirtyWordCheckManager) i.e(checkoutActivityModule.provideDirtyWordCheckManager(proxyFactory, dirtyWordCheckManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DirtyWordCheckManager m14get() {
        return provideDirtyWordCheckManager(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (DirtyWordCheckManagerImpl) this.dirtyWordCheckManagerProvider.get());
    }
}
