package com.disney.wdpro.opp.dine.cart_loader;

import com.disney.wdpro.opp.dine.common.MvpPresenter;
import com.disney.wdpro.opp.dine.common.OppSession;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public interface CartLoaderPresenter extends MvpPresenter<CartLoaderView> {
    void checkAndShowLoader(OppSession oppSession);

    void setAnimationCycleComplete();

    void setDDPInterstitialAnimationStarted();
}
