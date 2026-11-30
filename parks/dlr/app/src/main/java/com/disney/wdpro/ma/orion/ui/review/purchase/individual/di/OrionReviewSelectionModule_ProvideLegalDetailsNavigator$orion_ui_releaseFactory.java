package com.disney.wdpro.ma.orion.ui.review.purchase.individual.di;

import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.legal.navigation.OrionLegalDetailsScreenNavigator;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionReviewSelectionModule_ProvideLegalDetailsNavigator$orion_ui_releaseFactory implements e<OrionLegalDetailsScreenNavigator> {
    private final j<ScreenNavigationHelper> helperProvider;
    private final OrionReviewSelectionModule module;

    private OrionReviewSelectionModule_ProvideLegalDetailsNavigator$orion_ui_releaseFactory(OrionReviewSelectionModule orionReviewSelectionModule, j<ScreenNavigationHelper> jVar) {
        this.module = orionReviewSelectionModule;
        this.helperProvider = jVar;
    }

    public static OrionReviewSelectionModule_ProvideLegalDetailsNavigator$orion_ui_releaseFactory create(OrionReviewSelectionModule orionReviewSelectionModule, j<ScreenNavigationHelper> jVar) {
        return new OrionReviewSelectionModule_ProvideLegalDetailsNavigator$orion_ui_releaseFactory(orionReviewSelectionModule, jVar);
    }

    public static OrionLegalDetailsScreenNavigator provideLegalDetailsNavigator$orion_ui_release(OrionReviewSelectionModule orionReviewSelectionModule, ScreenNavigationHelper screenNavigationHelper) {
        return (OrionLegalDetailsScreenNavigator) i.e(orionReviewSelectionModule.provideLegalDetailsNavigator$orion_ui_release(screenNavigationHelper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionLegalDetailsScreenNavigator m908get() {
        return provideLegalDetailsNavigator$orion_ui_release(this.module, (ScreenNavigationHelper) this.helperProvider.get());
    }
}
