package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.di;

import androidx.lifecycle.u;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexModsReviewDetailsModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory implements e<u> {
    private final OrionFlexModsReviewDetailsModule module;

    private OrionFlexModsReviewDetailsModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory(OrionFlexModsReviewDetailsModule orionFlexModsReviewDetailsModule) {
        this.module = orionFlexModsReviewDetailsModule;
    }

    public static OrionFlexModsReviewDetailsModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory create(OrionFlexModsReviewDetailsModule orionFlexModsReviewDetailsModule) {
        return new OrionFlexModsReviewDetailsModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory(orionFlexModsReviewDetailsModule);
    }

    public static u provideBannerLifecycleOwner$orion_ui_release(OrionFlexModsReviewDetailsModule orionFlexModsReviewDetailsModule) {
        return (u) i.e(orionFlexModsReviewDetailsModule.provideBannerLifecycleOwner$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public u m382get() {
        return provideBannerLifecycleOwner$orion_ui_release(this.module);
    }
}
