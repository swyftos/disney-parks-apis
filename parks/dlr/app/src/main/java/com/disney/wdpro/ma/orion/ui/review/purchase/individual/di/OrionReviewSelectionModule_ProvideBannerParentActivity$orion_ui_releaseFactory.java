package com.disney.wdpro.ma.orion.ui.review.purchase.individual.di;

import androidx.fragment.app.r;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionReviewSelectionModule_ProvideBannerParentActivity$orion_ui_releaseFactory implements e<r> {
    private final OrionReviewSelectionModule module;

    private OrionReviewSelectionModule_ProvideBannerParentActivity$orion_ui_releaseFactory(OrionReviewSelectionModule orionReviewSelectionModule) {
        this.module = orionReviewSelectionModule;
    }

    public static OrionReviewSelectionModule_ProvideBannerParentActivity$orion_ui_releaseFactory create(OrionReviewSelectionModule orionReviewSelectionModule) {
        return new OrionReviewSelectionModule_ProvideBannerParentActivity$orion_ui_releaseFactory(orionReviewSelectionModule);
    }

    public static r provideBannerParentActivity$orion_ui_release(OrionReviewSelectionModule orionReviewSelectionModule) {
        return (r) i.e(orionReviewSelectionModule.provideBannerParentActivity$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r m902get() {
        return provideBannerParentActivity$orion_ui_release(this.module);
    }
}
