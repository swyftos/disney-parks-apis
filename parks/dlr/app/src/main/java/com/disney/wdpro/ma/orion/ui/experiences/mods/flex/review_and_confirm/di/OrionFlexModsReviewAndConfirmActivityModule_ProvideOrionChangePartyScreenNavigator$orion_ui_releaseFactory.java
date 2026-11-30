package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_and_confirm.di;

import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.navigation.OrionFlexModsChangePartyScreenNavigator;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexModsReviewAndConfirmActivityModule_ProvideOrionChangePartyScreenNavigator$orion_ui_releaseFactory implements e<OrionFlexModsChangePartyScreenNavigator> {
    private final j<ScreenNavigationHelper> helperProvider;
    private final OrionFlexModsReviewAndConfirmActivityModule module;

    private OrionFlexModsReviewAndConfirmActivityModule_ProvideOrionChangePartyScreenNavigator$orion_ui_releaseFactory(OrionFlexModsReviewAndConfirmActivityModule orionFlexModsReviewAndConfirmActivityModule, j<ScreenNavigationHelper> jVar) {
        this.module = orionFlexModsReviewAndConfirmActivityModule;
        this.helperProvider = jVar;
    }

    public static OrionFlexModsReviewAndConfirmActivityModule_ProvideOrionChangePartyScreenNavigator$orion_ui_releaseFactory create(OrionFlexModsReviewAndConfirmActivityModule orionFlexModsReviewAndConfirmActivityModule, j<ScreenNavigationHelper> jVar) {
        return new OrionFlexModsReviewAndConfirmActivityModule_ProvideOrionChangePartyScreenNavigator$orion_ui_releaseFactory(orionFlexModsReviewAndConfirmActivityModule, jVar);
    }

    public static OrionFlexModsChangePartyScreenNavigator provideOrionChangePartyScreenNavigator$orion_ui_release(OrionFlexModsReviewAndConfirmActivityModule orionFlexModsReviewAndConfirmActivityModule, ScreenNavigationHelper screenNavigationHelper) {
        return (OrionFlexModsChangePartyScreenNavigator) i.e(orionFlexModsReviewAndConfirmActivityModule.provideOrionChangePartyScreenNavigator$orion_ui_release(screenNavigationHelper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionFlexModsChangePartyScreenNavigator m355get() {
        return provideOrionChangePartyScreenNavigator$orion_ui_release(this.module, (ScreenNavigationHelper) this.helperProvider.get());
    }
}
