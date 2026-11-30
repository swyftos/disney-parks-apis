package com.disney.wdpro.ma.orion.ui.review.flex.booking.di;

import androidx.fragment.app.r;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexReviewBookingModule_ProvideBannerParentActivity$orion_ui_releaseFactory implements e<r> {
    private final OrionFlexReviewBookingModule module;

    private OrionFlexReviewBookingModule_ProvideBannerParentActivity$orion_ui_releaseFactory(OrionFlexReviewBookingModule orionFlexReviewBookingModule) {
        this.module = orionFlexReviewBookingModule;
    }

    public static OrionFlexReviewBookingModule_ProvideBannerParentActivity$orion_ui_releaseFactory create(OrionFlexReviewBookingModule orionFlexReviewBookingModule) {
        return new OrionFlexReviewBookingModule_ProvideBannerParentActivity$orion_ui_releaseFactory(orionFlexReviewBookingModule);
    }

    public static r provideBannerParentActivity$orion_ui_release(OrionFlexReviewBookingModule orionFlexReviewBookingModule) {
        return (r) i.e(orionFlexReviewBookingModule.provideBannerParentActivity$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r m834get() {
        return provideBannerParentActivity$orion_ui_release(this.module);
    }
}
