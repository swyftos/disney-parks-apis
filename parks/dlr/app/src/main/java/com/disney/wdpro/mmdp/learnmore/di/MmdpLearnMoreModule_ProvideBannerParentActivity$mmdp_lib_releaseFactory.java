package com.disney.wdpro.mmdp.learnmore.di;

import androidx.fragment.app.r;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpLearnMoreModule_ProvideBannerParentActivity$mmdp_lib_releaseFactory implements e<r> {
    private final MmdpLearnMoreModule module;

    private MmdpLearnMoreModule_ProvideBannerParentActivity$mmdp_lib_releaseFactory(MmdpLearnMoreModule mmdpLearnMoreModule) {
        this.module = mmdpLearnMoreModule;
    }

    public static MmdpLearnMoreModule_ProvideBannerParentActivity$mmdp_lib_releaseFactory create(MmdpLearnMoreModule mmdpLearnMoreModule) {
        return new MmdpLearnMoreModule_ProvideBannerParentActivity$mmdp_lib_releaseFactory(mmdpLearnMoreModule);
    }

    public static r provideBannerParentActivity$mmdp_lib_release(MmdpLearnMoreModule mmdpLearnMoreModule) {
        return (r) i.e(mmdpLearnMoreModule.provideBannerParentActivity$mmdp_lib_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r m211get() {
        return provideBannerParentActivity$mmdp_lib_release(this.module);
    }
}
