package com.disney.wdpro.mmdp.learnmore.di;

import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpLearnMoreModule_ProvideLearnMoreCallingClass$mmdp_lib_releaseFactory implements e<String> {
    private final MmdpLearnMoreModule module;

    private MmdpLearnMoreModule_ProvideLearnMoreCallingClass$mmdp_lib_releaseFactory(MmdpLearnMoreModule mmdpLearnMoreModule) {
        this.module = mmdpLearnMoreModule;
    }

    public static MmdpLearnMoreModule_ProvideLearnMoreCallingClass$mmdp_lib_releaseFactory create(MmdpLearnMoreModule mmdpLearnMoreModule) {
        return new MmdpLearnMoreModule_ProvideLearnMoreCallingClass$mmdp_lib_releaseFactory(mmdpLearnMoreModule);
    }

    public static String provideLearnMoreCallingClass$mmdp_lib_release(MmdpLearnMoreModule mmdpLearnMoreModule) {
        return (String) i.e(mmdpLearnMoreModule.provideLearnMoreCallingClass$mmdp_lib_release());
    }

    public String get() {
        return provideLearnMoreCallingClass$mmdp_lib_release(this.module);
    }
}
