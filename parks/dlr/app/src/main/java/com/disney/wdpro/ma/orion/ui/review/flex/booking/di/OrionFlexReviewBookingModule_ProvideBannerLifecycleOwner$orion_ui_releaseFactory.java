package com.disney.wdpro.ma.orion.ui.review.flex.booking.di;

import androidx.lifecycle.u;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexReviewBookingModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory implements e<u> {
    private final OrionFlexReviewBookingModule module;

    private OrionFlexReviewBookingModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory(OrionFlexReviewBookingModule orionFlexReviewBookingModule) {
        this.module = orionFlexReviewBookingModule;
    }

    public static OrionFlexReviewBookingModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory create(OrionFlexReviewBookingModule orionFlexReviewBookingModule) {
        return new OrionFlexReviewBookingModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory(orionFlexReviewBookingModule);
    }

    public static u provideBannerLifecycleOwner$orion_ui_release(OrionFlexReviewBookingModule orionFlexReviewBookingModule) {
        return (u) i.e(orionFlexReviewBookingModule.provideBannerLifecycleOwner$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public u m833get() {
        return provideBannerLifecycleOwner$orion_ui_release(this.module);
    }
}
