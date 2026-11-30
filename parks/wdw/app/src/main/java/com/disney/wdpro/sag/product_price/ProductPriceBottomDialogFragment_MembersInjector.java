package com.disney.wdpro.sag.product_price;

import com.disney.wdpro.fnb.commons.k;
import jm0.j;

/* JADX INFO: loaded from: classes27.dex */
public final class ProductPriceBottomDialogFragment_MembersInjector implements im0.b<ProductPriceBottomDialogFragment> {
    private final j<k<ProductPriceBottomDialogViewModel>> viewModelFactoryProvider;

    private ProductPriceBottomDialogFragment_MembersInjector(j<k<ProductPriceBottomDialogViewModel>> jVar) {
        this.viewModelFactoryProvider = jVar;
    }

    public static im0.b<ProductPriceBottomDialogFragment> create(j<k<ProductPriceBottomDialogViewModel>> jVar) {
        return new ProductPriceBottomDialogFragment_MembersInjector(jVar);
    }

    public static void injectViewModelFactory(ProductPriceBottomDialogFragment productPriceBottomDialogFragment, k<ProductPriceBottomDialogViewModel> kVar) {
        productPriceBottomDialogFragment.viewModelFactory = kVar;
    }

    public void injectMembers(ProductPriceBottomDialogFragment productPriceBottomDialogFragment) {
        injectViewModelFactory(productPriceBottomDialogFragment, (k) this.viewModelFactoryProvider.get());
    }
}
