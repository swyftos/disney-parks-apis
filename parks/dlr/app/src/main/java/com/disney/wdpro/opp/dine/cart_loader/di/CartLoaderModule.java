package com.disney.wdpro.opp.dine.cart_loader.di;

import com.disney.wdpro.opp.dine.cart_loader.CartLoaderPresenter;
import com.disney.wdpro.opp.dine.cart_loader.CartLoaderPresenterImpl;
import com.disney.wdpro.opp.dine.monitoring.cart.MobileOrderCartEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.cart.MobileOrderCartEventRecorderImpl;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class CartLoaderModule {
    CartLoaderPresenter provideCartLoaderPresenter(CartLoaderPresenterImpl cartLoaderPresenterImpl) {
        return cartLoaderPresenterImpl;
    }

    public MobileOrderCartEventRecorder provideMobileOrderCartEventRecorder(MobileOrderCartEventRecorderImpl mobileOrderCartEventRecorderImpl) {
        return mobileOrderCartEventRecorderImpl;
    }
}
