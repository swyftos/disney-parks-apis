package com.disney.wdpro.mmdp.landing.di;

import androidx.fragment.app.r;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpLandingFragmentModule_ProvideBannerParentActivity$mmdp_lib_releaseFactory implements e<r> {
    private final MmdpLandingFragmentModule module;

    private MmdpLandingFragmentModule_ProvideBannerParentActivity$mmdp_lib_releaseFactory(MmdpLandingFragmentModule mmdpLandingFragmentModule) {
        this.module = mmdpLandingFragmentModule;
    }

    public static MmdpLandingFragmentModule_ProvideBannerParentActivity$mmdp_lib_releaseFactory create(MmdpLandingFragmentModule mmdpLandingFragmentModule) {
        return new MmdpLandingFragmentModule_ProvideBannerParentActivity$mmdp_lib_releaseFactory(mmdpLandingFragmentModule);
    }

    public static r provideBannerParentActivity$mmdp_lib_release(MmdpLandingFragmentModule mmdpLandingFragmentModule) {
        return (r) i.e(mmdpLandingFragmentModule.provideBannerParentActivity$mmdp_lib_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r m194get() {
        return provideBannerParentActivity$mmdp_lib_release(this.module);
    }
}
