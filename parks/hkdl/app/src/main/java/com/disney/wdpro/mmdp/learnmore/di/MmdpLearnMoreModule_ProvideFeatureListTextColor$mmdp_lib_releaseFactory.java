package com.disney.wdpro.mmdp.learnmore.di;

import dl0.e;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpLearnMoreModule_ProvideFeatureListTextColor$mmdp_lib_releaseFactory implements e<Integer> {
    private final MmdpLearnMoreModule module;

    private MmdpLearnMoreModule_ProvideFeatureListTextColor$mmdp_lib_releaseFactory(MmdpLearnMoreModule mmdpLearnMoreModule) {
        this.module = mmdpLearnMoreModule;
    }

    public static MmdpLearnMoreModule_ProvideFeatureListTextColor$mmdp_lib_releaseFactory create(MmdpLearnMoreModule mmdpLearnMoreModule) {
        return new MmdpLearnMoreModule_ProvideFeatureListTextColor$mmdp_lib_releaseFactory(mmdpLearnMoreModule);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Integer m214get() {
        return Integer.valueOf(this.module.provideFeatureListTextColor$mmdp_lib_release());
    }
}
