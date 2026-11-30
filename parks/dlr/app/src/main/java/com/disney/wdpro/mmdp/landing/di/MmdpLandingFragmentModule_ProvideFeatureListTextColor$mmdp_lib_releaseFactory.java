package com.disney.wdpro.mmdp.landing.di;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpLandingFragmentModule_ProvideFeatureListTextColor$mmdp_lib_releaseFactory implements e<Integer> {
    private final MmdpLandingFragmentModule module;

    private MmdpLandingFragmentModule_ProvideFeatureListTextColor$mmdp_lib_releaseFactory(MmdpLandingFragmentModule mmdpLandingFragmentModule) {
        this.module = mmdpLandingFragmentModule;
    }

    public static MmdpLandingFragmentModule_ProvideFeatureListTextColor$mmdp_lib_releaseFactory create(MmdpLandingFragmentModule mmdpLandingFragmentModule) {
        return new MmdpLandingFragmentModule_ProvideFeatureListTextColor$mmdp_lib_releaseFactory(mmdpLandingFragmentModule);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Integer m198get() {
        return Integer.valueOf(this.module.provideFeatureListTextColor$mmdp_lib_release());
    }
}
