package com.disney.wdpro.sag.purchases.di;

import com.disney.wdpro.sag.common.NavigationProvider;
import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes27.dex */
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
    public NavigationProvider m177get() {
        return provideNavigator(this.module);
    }
}
