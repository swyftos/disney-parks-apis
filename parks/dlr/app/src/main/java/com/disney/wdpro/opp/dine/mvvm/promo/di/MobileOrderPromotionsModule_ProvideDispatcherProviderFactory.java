package com.disney.wdpro.opp.dine.mvvm.promo.di;

import tk0.e;
import tk0.i;
import yp.b;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderPromotionsModule_ProvideDispatcherProviderFactory implements e<b> {
    private final MobileOrderPromotionsModule module;

    private MobileOrderPromotionsModule_ProvideDispatcherProviderFactory(MobileOrderPromotionsModule mobileOrderPromotionsModule) {
        this.module = mobileOrderPromotionsModule;
    }

    public static MobileOrderPromotionsModule_ProvideDispatcherProviderFactory create(MobileOrderPromotionsModule mobileOrderPromotionsModule) {
        return new MobileOrderPromotionsModule_ProvideDispatcherProviderFactory(mobileOrderPromotionsModule);
    }

    public static b provideDispatcherProvider(MobileOrderPromotionsModule mobileOrderPromotionsModule) {
        return (b) i.e(mobileOrderPromotionsModule.provideDispatcherProvider());
    }

    public b get() {
        return provideDispatcherProvider(this.module);
    }
}
