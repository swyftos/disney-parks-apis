package com.disney.wdpro.sag.checkout.di;

import com.disney.wdpro.sag.common.NavigationProvider;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class CheckoutModule_ProvideNavigatorFactory implements e<NavigationProvider> {
    private final CheckoutModule module;

    private CheckoutModule_ProvideNavigatorFactory(CheckoutModule checkoutModule) {
        this.module = checkoutModule;
    }

    public static CheckoutModule_ProvideNavigatorFactory create(CheckoutModule checkoutModule) {
        return new CheckoutModule_ProvideNavigatorFactory(checkoutModule);
    }

    public static NavigationProvider provideNavigator(CheckoutModule checkoutModule) {
        return (NavigationProvider) i.e(checkoutModule.provideNavigator());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public NavigationProvider m142get() {
        return provideNavigator(this.module);
    }
}
