package com.disney.wdpro.sag.price_checker.di;

import com.disney.wdpro.sag.common.NavigationProvider;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class PriceCheckerStartModule_ProvideNavigator$scan_and_go_lib_releaseFactory implements e<NavigationProvider> {
    private final PriceCheckerStartModule module;

    private PriceCheckerStartModule_ProvideNavigator$scan_and_go_lib_releaseFactory(PriceCheckerStartModule priceCheckerStartModule) {
        this.module = priceCheckerStartModule;
    }

    public static PriceCheckerStartModule_ProvideNavigator$scan_and_go_lib_releaseFactory create(PriceCheckerStartModule priceCheckerStartModule) {
        return new PriceCheckerStartModule_ProvideNavigator$scan_and_go_lib_releaseFactory(priceCheckerStartModule);
    }

    public static NavigationProvider provideNavigator$scan_and_go_lib_release(PriceCheckerStartModule priceCheckerStartModule) {
        return (NavigationProvider) i.e(priceCheckerStartModule.provideNavigator$scan_and_go_lib_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public NavigationProvider m269get() {
        return provideNavigator$scan_and_go_lib_release(this.module);
    }
}
