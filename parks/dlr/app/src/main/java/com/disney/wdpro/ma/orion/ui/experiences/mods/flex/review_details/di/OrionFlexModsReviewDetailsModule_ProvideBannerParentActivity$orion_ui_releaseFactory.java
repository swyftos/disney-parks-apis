package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.di;

import androidx.fragment.app.r;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexModsReviewDetailsModule_ProvideBannerParentActivity$orion_ui_releaseFactory implements e<r> {
    private final OrionFlexModsReviewDetailsModule module;

    private OrionFlexModsReviewDetailsModule_ProvideBannerParentActivity$orion_ui_releaseFactory(OrionFlexModsReviewDetailsModule orionFlexModsReviewDetailsModule) {
        this.module = orionFlexModsReviewDetailsModule;
    }

    public static OrionFlexModsReviewDetailsModule_ProvideBannerParentActivity$orion_ui_releaseFactory create(OrionFlexModsReviewDetailsModule orionFlexModsReviewDetailsModule) {
        return new OrionFlexModsReviewDetailsModule_ProvideBannerParentActivity$orion_ui_releaseFactory(orionFlexModsReviewDetailsModule);
    }

    public static r provideBannerParentActivity$orion_ui_release(OrionFlexModsReviewDetailsModule orionFlexModsReviewDetailsModule) {
        return (r) i.e(orionFlexModsReviewDetailsModule.provideBannerParentActivity$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r m383get() {
        return provideBannerParentActivity$orion_ui_release(this.module);
    }
}
