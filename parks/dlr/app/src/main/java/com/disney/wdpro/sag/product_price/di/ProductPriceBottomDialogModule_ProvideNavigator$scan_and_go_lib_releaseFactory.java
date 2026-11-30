package com.disney.wdpro.sag.product_price.di;

import com.disney.wdpro.sag.common.NavigationProvider;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ProductPriceBottomDialogModule_ProvideNavigator$scan_and_go_lib_releaseFactory implements e<NavigationProvider> {
    private final ProductPriceBottomDialogModule module;

    private ProductPriceBottomDialogModule_ProvideNavigator$scan_and_go_lib_releaseFactory(ProductPriceBottomDialogModule productPriceBottomDialogModule) {
        this.module = productPriceBottomDialogModule;
    }

    public static ProductPriceBottomDialogModule_ProvideNavigator$scan_and_go_lib_releaseFactory create(ProductPriceBottomDialogModule productPriceBottomDialogModule) {
        return new ProductPriceBottomDialogModule_ProvideNavigator$scan_and_go_lib_releaseFactory(productPriceBottomDialogModule);
    }

    public static NavigationProvider provideNavigator$scan_and_go_lib_release(ProductPriceBottomDialogModule productPriceBottomDialogModule) {
        return (NavigationProvider) i.e(productPriceBottomDialogModule.provideNavigator$scan_and_go_lib_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public NavigationProvider m272get() {
        return provideNavigator$scan_and_go_lib_release(this.module);
    }
}
