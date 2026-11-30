package com.disney.wdpro.sag.purchases.di;

import com.disney.wdpro.sag.common.NavigationProvider;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class PastPurchasesModule_ProvideNavigatorFactory implements e<NavigationProvider> {
    private final PastPurchasesModule module;

    private PastPurchasesModule_ProvideNavigatorFactory(PastPurchasesModule pastPurchasesModule) {
        this.module = pastPurchasesModule;
    }

    public static PastPurchasesModule_ProvideNavigatorFactory create(PastPurchasesModule pastPurchasesModule) {
        return new PastPurchasesModule_ProvideNavigatorFactory(pastPurchasesModule);
    }

    public static NavigationProvider provideNavigator(PastPurchasesModule pastPurchasesModule) {
        return (NavigationProvider) i.e(pastPurchasesModule.provideNavigator());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public NavigationProvider m276get() {
        return provideNavigator(this.module);
    }
}
