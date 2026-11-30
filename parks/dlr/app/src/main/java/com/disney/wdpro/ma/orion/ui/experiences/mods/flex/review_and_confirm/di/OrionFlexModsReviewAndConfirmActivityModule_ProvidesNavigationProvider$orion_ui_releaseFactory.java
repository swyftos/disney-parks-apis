package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_and_confirm.di;

import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexModsReviewAndConfirmActivityModule_ProvidesNavigationProvider$orion_ui_releaseFactory implements e<ScreenNavigationHelper> {
    private final OrionFlexModsReviewAndConfirmActivityModule module;

    private OrionFlexModsReviewAndConfirmActivityModule_ProvidesNavigationProvider$orion_ui_releaseFactory(OrionFlexModsReviewAndConfirmActivityModule orionFlexModsReviewAndConfirmActivityModule) {
        this.module = orionFlexModsReviewAndConfirmActivityModule;
    }

    public static OrionFlexModsReviewAndConfirmActivityModule_ProvidesNavigationProvider$orion_ui_releaseFactory create(OrionFlexModsReviewAndConfirmActivityModule orionFlexModsReviewAndConfirmActivityModule) {
        return new OrionFlexModsReviewAndConfirmActivityModule_ProvidesNavigationProvider$orion_ui_releaseFactory(orionFlexModsReviewAndConfirmActivityModule);
    }

    public static ScreenNavigationHelper providesNavigationProvider$orion_ui_release(OrionFlexModsReviewAndConfirmActivityModule orionFlexModsReviewAndConfirmActivityModule) {
        return (ScreenNavigationHelper) i.e(orionFlexModsReviewAndConfirmActivityModule.providesNavigationProvider$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ScreenNavigationHelper m359get() {
        return providesNavigationProvider$orion_ui_release(this.module);
    }
}
