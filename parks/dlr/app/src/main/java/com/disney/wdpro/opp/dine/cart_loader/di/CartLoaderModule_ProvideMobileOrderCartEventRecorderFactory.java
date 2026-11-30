package com.disney.wdpro.opp.dine.cart_loader.di;

import com.disney.wdpro.opp.dine.monitoring.cart.MobileOrderCartEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.cart.MobileOrderCartEventRecorderImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class CartLoaderModule_ProvideMobileOrderCartEventRecorderFactory implements e<MobileOrderCartEventRecorder> {
    private final j<MobileOrderCartEventRecorderImpl> implProvider;
    private final CartLoaderModule module;

    private CartLoaderModule_ProvideMobileOrderCartEventRecorderFactory(CartLoaderModule cartLoaderModule, j<MobileOrderCartEventRecorderImpl> jVar) {
        this.module = cartLoaderModule;
        this.implProvider = jVar;
    }

    public static CartLoaderModule_ProvideMobileOrderCartEventRecorderFactory create(CartLoaderModule cartLoaderModule, j<MobileOrderCartEventRecorderImpl> jVar) {
        return new CartLoaderModule_ProvideMobileOrderCartEventRecorderFactory(cartLoaderModule, jVar);
    }

    public static MobileOrderCartEventRecorder provideMobileOrderCartEventRecorder(CartLoaderModule cartLoaderModule, MobileOrderCartEventRecorderImpl mobileOrderCartEventRecorderImpl) {
        return (MobileOrderCartEventRecorder) i.e(cartLoaderModule.provideMobileOrderCartEventRecorder(mobileOrderCartEventRecorderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderCartEventRecorder m995get() {
        return provideMobileOrderCartEventRecorder(this.module, (MobileOrderCartEventRecorderImpl) this.implProvider.get());
    }
}
