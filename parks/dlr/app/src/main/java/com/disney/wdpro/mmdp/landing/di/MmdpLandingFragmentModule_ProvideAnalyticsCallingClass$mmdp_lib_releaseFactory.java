package com.disney.wdpro.mmdp.landing.di;

import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpLandingFragmentModule_ProvideAnalyticsCallingClass$mmdp_lib_releaseFactory implements e<String> {
    private final MmdpLandingFragmentModule module;

    private MmdpLandingFragmentModule_ProvideAnalyticsCallingClass$mmdp_lib_releaseFactory(MmdpLandingFragmentModule mmdpLandingFragmentModule) {
        this.module = mmdpLandingFragmentModule;
    }

    public static MmdpLandingFragmentModule_ProvideAnalyticsCallingClass$mmdp_lib_releaseFactory create(MmdpLandingFragmentModule mmdpLandingFragmentModule) {
        return new MmdpLandingFragmentModule_ProvideAnalyticsCallingClass$mmdp_lib_releaseFactory(mmdpLandingFragmentModule);
    }

    public static String provideAnalyticsCallingClass$mmdp_lib_release(MmdpLandingFragmentModule mmdpLandingFragmentModule) {
        return (String) i.e(mmdpLandingFragmentModule.provideAnalyticsCallingClass$mmdp_lib_release());
    }

    public String get() {
        return provideAnalyticsCallingClass$mmdp_lib_release(this.module);
    }
}
