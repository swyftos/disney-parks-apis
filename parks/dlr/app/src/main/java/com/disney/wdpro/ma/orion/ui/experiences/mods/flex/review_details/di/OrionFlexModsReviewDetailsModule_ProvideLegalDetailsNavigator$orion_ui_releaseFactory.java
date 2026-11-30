package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.di;

import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.legal.navigation.OrionLegalDetailsScreenNavigator;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexModsReviewDetailsModule_ProvideLegalDetailsNavigator$orion_ui_releaseFactory implements e<OrionLegalDetailsScreenNavigator> {
    private final j<ScreenNavigationHelper> helperProvider;
    private final OrionFlexModsReviewDetailsModule module;

    private OrionFlexModsReviewDetailsModule_ProvideLegalDetailsNavigator$orion_ui_releaseFactory(OrionFlexModsReviewDetailsModule orionFlexModsReviewDetailsModule, j<ScreenNavigationHelper> jVar) {
        this.module = orionFlexModsReviewDetailsModule;
        this.helperProvider = jVar;
    }

    public static OrionFlexModsReviewDetailsModule_ProvideLegalDetailsNavigator$orion_ui_releaseFactory create(OrionFlexModsReviewDetailsModule orionFlexModsReviewDetailsModule, j<ScreenNavigationHelper> jVar) {
        return new OrionFlexModsReviewDetailsModule_ProvideLegalDetailsNavigator$orion_ui_releaseFactory(orionFlexModsReviewDetailsModule, jVar);
    }

    public static OrionLegalDetailsScreenNavigator provideLegalDetailsNavigator$orion_ui_release(OrionFlexModsReviewDetailsModule orionFlexModsReviewDetailsModule, ScreenNavigationHelper screenNavigationHelper) {
        return (OrionLegalDetailsScreenNavigator) i.e(orionFlexModsReviewDetailsModule.provideLegalDetailsNavigator$orion_ui_release(screenNavigationHelper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionLegalDetailsScreenNavigator m386get() {
        return provideLegalDetailsNavigator$orion_ui_release(this.module, (ScreenNavigationHelper) this.helperProvider.get());
    }
}
