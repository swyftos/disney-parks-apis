package com.disney.wdpro.ma.orion.ui.pricing_segments.di;

import androidx.fragment.app.r;
import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes14.dex */
public final class MAPricingSegmentsFragmentModule_ProvideBannerParentActivity$orion_ui_releaseFactory implements e<r> {
    private final MAPricingSegmentsFragmentModule module;

    private MAPricingSegmentsFragmentModule_ProvideBannerParentActivity$orion_ui_releaseFactory(MAPricingSegmentsFragmentModule mAPricingSegmentsFragmentModule) {
        this.module = mAPricingSegmentsFragmentModule;
    }

    public static MAPricingSegmentsFragmentModule_ProvideBannerParentActivity$orion_ui_releaseFactory create(MAPricingSegmentsFragmentModule mAPricingSegmentsFragmentModule) {
        return new MAPricingSegmentsFragmentModule_ProvideBannerParentActivity$orion_ui_releaseFactory(mAPricingSegmentsFragmentModule);
    }

    public static r provideBannerParentActivity$orion_ui_release(MAPricingSegmentsFragmentModule mAPricingSegmentsFragmentModule) {
        return (r) i.e(mAPricingSegmentsFragmentModule.provideBannerParentActivity$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r m730get() {
        return provideBannerParentActivity$orion_ui_release(this.module);
    }
}
