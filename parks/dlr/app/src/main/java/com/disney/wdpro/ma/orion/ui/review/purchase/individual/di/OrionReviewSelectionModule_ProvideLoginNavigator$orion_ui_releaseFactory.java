package com.disney.wdpro.ma.orion.ui.review.purchase.individual.di;

import com.disney.wdpro.ma.support.authentication.MALoginNavigator;
import com.disney.wdpro.ma.support.authentication.MALoginNavigatorImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionReviewSelectionModule_ProvideLoginNavigator$orion_ui_releaseFactory implements e<MALoginNavigator> {
    private final OrionReviewSelectionModule module;
    private final j<MALoginNavigatorImpl> navigatorProvider;

    private OrionReviewSelectionModule_ProvideLoginNavigator$orion_ui_releaseFactory(OrionReviewSelectionModule orionReviewSelectionModule, j<MALoginNavigatorImpl> jVar) {
        this.module = orionReviewSelectionModule;
        this.navigatorProvider = jVar;
    }

    public static OrionReviewSelectionModule_ProvideLoginNavigator$orion_ui_releaseFactory create(OrionReviewSelectionModule orionReviewSelectionModule, j<MALoginNavigatorImpl> jVar) {
        return new OrionReviewSelectionModule_ProvideLoginNavigator$orion_ui_releaseFactory(orionReviewSelectionModule, jVar);
    }

    public static MALoginNavigator provideLoginNavigator$orion_ui_release(OrionReviewSelectionModule orionReviewSelectionModule, MALoginNavigatorImpl mALoginNavigatorImpl) {
        return (MALoginNavigator) i.e(orionReviewSelectionModule.provideLoginNavigator$orion_ui_release(mALoginNavigatorImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MALoginNavigator m909get() {
        return provideLoginNavigator$orion_ui_release(this.module, (MALoginNavigatorImpl) this.navigatorProvider.get());
    }
}
