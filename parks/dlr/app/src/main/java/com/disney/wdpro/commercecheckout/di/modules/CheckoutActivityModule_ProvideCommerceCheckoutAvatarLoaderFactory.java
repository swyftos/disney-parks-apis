package com.disney.wdpro.commercecheckout.di.modules;

import com.disney.wdpro.commercecheckout.util.CommerceCheckoutAvatarLoader;
import com.disney.wdpro.commercecheckout.util.CommerceCheckoutAvatarLoaderImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class CheckoutActivityModule_ProvideCommerceCheckoutAvatarLoaderFactory implements e<CommerceCheckoutAvatarLoader> {
    private final j<CommerceCheckoutAvatarLoaderImpl> avatarLoaderProvider;
    private final CheckoutActivityModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private CheckoutActivityModule_ProvideCommerceCheckoutAvatarLoaderFactory(CheckoutActivityModule checkoutActivityModule, j<ProxyFactory> jVar, j<CommerceCheckoutAvatarLoaderImpl> jVar2) {
        this.module = checkoutActivityModule;
        this.proxyFactoryProvider = jVar;
        this.avatarLoaderProvider = jVar2;
    }

    public static CheckoutActivityModule_ProvideCommerceCheckoutAvatarLoaderFactory create(CheckoutActivityModule checkoutActivityModule, j<ProxyFactory> jVar, j<CommerceCheckoutAvatarLoaderImpl> jVar2) {
        return new CheckoutActivityModule_ProvideCommerceCheckoutAvatarLoaderFactory(checkoutActivityModule, jVar, jVar2);
    }

    public static CommerceCheckoutAvatarLoader provideCommerceCheckoutAvatarLoader(CheckoutActivityModule checkoutActivityModule, ProxyFactory proxyFactory, CommerceCheckoutAvatarLoaderImpl commerceCheckoutAvatarLoaderImpl) {
        return (CommerceCheckoutAvatarLoader) i.e(checkoutActivityModule.provideCommerceCheckoutAvatarLoader(proxyFactory, commerceCheckoutAvatarLoaderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CommerceCheckoutAvatarLoader m10get() {
        return provideCommerceCheckoutAvatarLoader(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (CommerceCheckoutAvatarLoaderImpl) this.avatarLoaderProvider.get());
    }
}
