package com.disney.wdpro.ma.orion.ui.pricing_segments.di;

import androidx.lifecycle.u;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class MAPricingSegmentsFragmentModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory implements e<u> {
    private final MAPricingSegmentsFragmentModule module;

    private MAPricingSegmentsFragmentModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory(MAPricingSegmentsFragmentModule mAPricingSegmentsFragmentModule) {
        this.module = mAPricingSegmentsFragmentModule;
    }

    public static MAPricingSegmentsFragmentModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory create(MAPricingSegmentsFragmentModule mAPricingSegmentsFragmentModule) {
        return new MAPricingSegmentsFragmentModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory(mAPricingSegmentsFragmentModule);
    }

    public static u provideBannerLifecycleOwner$orion_ui_release(MAPricingSegmentsFragmentModule mAPricingSegmentsFragmentModule) {
        return (u) i.e(mAPricingSegmentsFragmentModule.provideBannerLifecycleOwner$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public u m729get() {
        return provideBannerLifecycleOwner$orion_ui_release(this.module);
    }
}
