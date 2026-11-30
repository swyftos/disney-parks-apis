package com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.di;

import com.disney.wdpro.ma.support.authentication.MALoginNavigator;
import com.disney.wdpro.ma.support.authentication.MALoginNavigatorImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGeniePlusV2ReviewDetailModule_ProvideLoginNavigator$orion_ui_releaseFactory implements e<MALoginNavigator> {
    private final OrionGeniePlusV2ReviewDetailModule module;
    private final j<MALoginNavigatorImpl> navigatorProvider;

    private OrionGeniePlusV2ReviewDetailModule_ProvideLoginNavigator$orion_ui_releaseFactory(OrionGeniePlusV2ReviewDetailModule orionGeniePlusV2ReviewDetailModule, j<MALoginNavigatorImpl> jVar) {
        this.module = orionGeniePlusV2ReviewDetailModule;
        this.navigatorProvider = jVar;
    }

    public static OrionGeniePlusV2ReviewDetailModule_ProvideLoginNavigator$orion_ui_releaseFactory create(OrionGeniePlusV2ReviewDetailModule orionGeniePlusV2ReviewDetailModule, j<MALoginNavigatorImpl> jVar) {
        return new OrionGeniePlusV2ReviewDetailModule_ProvideLoginNavigator$orion_ui_releaseFactory(orionGeniePlusV2ReviewDetailModule, jVar);
    }

    public static MALoginNavigator provideLoginNavigator$orion_ui_release(OrionGeniePlusV2ReviewDetailModule orionGeniePlusV2ReviewDetailModule, MALoginNavigatorImpl mALoginNavigatorImpl) {
        return (MALoginNavigator) i.e(orionGeniePlusV2ReviewDetailModule.provideLoginNavigator$orion_ui_release(mALoginNavigatorImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MALoginNavigator m863get() {
        return provideLoginNavigator$orion_ui_release(this.module, (MALoginNavigatorImpl) this.navigatorProvider.get());
    }
}
