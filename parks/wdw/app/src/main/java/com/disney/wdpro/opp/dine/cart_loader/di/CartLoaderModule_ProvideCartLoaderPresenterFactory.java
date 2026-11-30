package com.disney.wdpro.opp.dine.cart_loader.di;

import com.disney.wdpro.opp.dine.cart_loader.CartLoaderPresenter;
import com.disney.wdpro.opp.dine.cart_loader.CartLoaderPresenterImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes14.dex */
public final class CartLoaderModule_ProvideCartLoaderPresenterFactory implements e<CartLoaderPresenter> {
    private final j<CartLoaderPresenterImpl> implProvider;
    private final CartLoaderModule module;

    private CartLoaderModule_ProvideCartLoaderPresenterFactory(CartLoaderModule cartLoaderModule, j<CartLoaderPresenterImpl> jVar) {
        this.module = cartLoaderModule;
        this.implProvider = jVar;
    }

    public static CartLoaderModule_ProvideCartLoaderPresenterFactory create(CartLoaderModule cartLoaderModule, j<CartLoaderPresenterImpl> jVar) {
        return new CartLoaderModule_ProvideCartLoaderPresenterFactory(cartLoaderModule, jVar);
    }

    public static CartLoaderPresenter provideCartLoaderPresenter(CartLoaderModule cartLoaderModule, CartLoaderPresenterImpl cartLoaderPresenterImpl) {
        return (CartLoaderPresenter) i.e(cartLoaderModule.provideCartLoaderPresenter(cartLoaderPresenterImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CartLoaderPresenter m994get() {
        return provideCartLoaderPresenter(this.module, (CartLoaderPresenterImpl) this.implProvider.get());
    }
}
