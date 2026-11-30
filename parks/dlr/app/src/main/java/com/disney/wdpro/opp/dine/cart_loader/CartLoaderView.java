package com.disney.wdpro.opp.dine.cart_loader;

import com.disney.wdpro.opp.dine.common.buy_flow.BuyFlowView;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public interface CartLoaderView extends BuyFlowView {
    void displayCartSize(int i, boolean z);

    void goToCartScreen();

    void goToCartScreenFadeOutAnimation(boolean z);

    void navigateOneStepBack();

    void showInterstitial();

    void showLoader();
}
