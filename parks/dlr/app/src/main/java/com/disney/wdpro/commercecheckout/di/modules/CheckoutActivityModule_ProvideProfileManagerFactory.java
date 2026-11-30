package com.disney.wdpro.commercecheckout.di.modules;

import com.disney.wdpro.commercecheckout.ui.managers.ProfileManager;
import com.disney.wdpro.commercecheckout.ui.managers.ProfileManagerImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class CheckoutActivityModule_ProvideProfileManagerFactory implements e<ProfileManager> {
    private final CheckoutActivityModule module;
    private final j<ProfileManagerImpl> profileManagerProvider;
    private final j<ProxyFactory> proxyFactoryProvider;

    private CheckoutActivityModule_ProvideProfileManagerFactory(CheckoutActivityModule checkoutActivityModule, j<ProxyFactory> jVar, j<ProfileManagerImpl> jVar2) {
        this.module = checkoutActivityModule;
        this.proxyFactoryProvider = jVar;
        this.profileManagerProvider = jVar2;
    }

    public static CheckoutActivityModule_ProvideProfileManagerFactory create(CheckoutActivityModule checkoutActivityModule, j<ProxyFactory> jVar, j<ProfileManagerImpl> jVar2) {
        return new CheckoutActivityModule_ProvideProfileManagerFactory(checkoutActivityModule, jVar, jVar2);
    }

    public static ProfileManager provideProfileManager(CheckoutActivityModule checkoutActivityModule, ProxyFactory proxyFactory, ProfileManagerImpl profileManagerImpl) {
        return (ProfileManager) i.e(checkoutActivityModule.provideProfileManager(proxyFactory, profileManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ProfileManager m21get() {
        return provideProfileManager(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (ProfileManagerImpl) this.profileManagerProvider.get());
    }
}
