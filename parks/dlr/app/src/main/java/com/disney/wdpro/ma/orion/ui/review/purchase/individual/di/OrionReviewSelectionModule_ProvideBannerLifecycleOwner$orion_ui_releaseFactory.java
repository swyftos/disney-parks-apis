package com.disney.wdpro.ma.orion.ui.review.purchase.individual.di;

import androidx.lifecycle.u;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionReviewSelectionModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory implements e<u> {
    private final OrionReviewSelectionModule module;

    private OrionReviewSelectionModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory(OrionReviewSelectionModule orionReviewSelectionModule) {
        this.module = orionReviewSelectionModule;
    }

    public static OrionReviewSelectionModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory create(OrionReviewSelectionModule orionReviewSelectionModule) {
        return new OrionReviewSelectionModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory(orionReviewSelectionModule);
    }

    public static u provideBannerLifecycleOwner$orion_ui_release(OrionReviewSelectionModule orionReviewSelectionModule) {
        return (u) i.e(orionReviewSelectionModule.provideBannerLifecycleOwner$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public u m901get() {
        return provideBannerLifecycleOwner$orion_ui_release(this.module);
    }
}
