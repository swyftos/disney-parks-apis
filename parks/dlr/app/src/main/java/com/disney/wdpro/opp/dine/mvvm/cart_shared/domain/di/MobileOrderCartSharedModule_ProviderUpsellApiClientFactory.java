package com.disney.wdpro.opp.dine.mvvm.cart_shared.domain.di;

import com.disney.wdpro.opp.dine.mvvm.cart_shared.data.api.upsell.CartUpsellApi;
import com.disney.wdpro.opp.dine.mvvm.cart_shared.data.api.upsell.CartUpsellApiImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderCartSharedModule_ProviderUpsellApiClientFactory implements e<CartUpsellApi> {
    private final j<CartUpsellApiImpl> implProvider;
    private final MobileOrderCartSharedModule module;

    private MobileOrderCartSharedModule_ProviderUpsellApiClientFactory(MobileOrderCartSharedModule mobileOrderCartSharedModule, j<CartUpsellApiImpl> jVar) {
        this.module = mobileOrderCartSharedModule;
        this.implProvider = jVar;
    }

    public static MobileOrderCartSharedModule_ProviderUpsellApiClientFactory create(MobileOrderCartSharedModule mobileOrderCartSharedModule, j<CartUpsellApiImpl> jVar) {
        return new MobileOrderCartSharedModule_ProviderUpsellApiClientFactory(mobileOrderCartSharedModule, jVar);
    }

    public static CartUpsellApi providerUpsellApiClient(MobileOrderCartSharedModule mobileOrderCartSharedModule, CartUpsellApiImpl cartUpsellApiImpl) {
        return (CartUpsellApi) i.e(mobileOrderCartSharedModule.providerUpsellApiClient(cartUpsellApiImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CartUpsellApi m75get() {
        return providerUpsellApiClient(this.module, (CartUpsellApiImpl) this.implProvider.get());
    }
}
