package com.disney.wdpro.sag.product_price;

import com.disney.wdpro.fnb.commons.k;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ProductPriceBottomDialogFragment_MembersInjector implements sk0.b<ProductPriceBottomDialogFragment> {
    private final j<k<ProductPriceBottomDialogViewModel>> viewModelFactoryProvider;

    private ProductPriceBottomDialogFragment_MembersInjector(j<k<ProductPriceBottomDialogViewModel>> jVar) {
        this.viewModelFactoryProvider = jVar;
    }

    public static sk0.b<ProductPriceBottomDialogFragment> create(j<k<ProductPriceBottomDialogViewModel>> jVar) {
        return new ProductPriceBottomDialogFragment_MembersInjector(jVar);
    }

    public static void injectViewModelFactory(ProductPriceBottomDialogFragment productPriceBottomDialogFragment, k<ProductPriceBottomDialogViewModel> kVar) {
        productPriceBottomDialogFragment.viewModelFactory = kVar;
    }

    public void injectMembers(ProductPriceBottomDialogFragment productPriceBottomDialogFragment) {
        injectViewModelFactory(productPriceBottomDialogFragment, (k) this.viewModelFactoryProvider.get());
    }
}
