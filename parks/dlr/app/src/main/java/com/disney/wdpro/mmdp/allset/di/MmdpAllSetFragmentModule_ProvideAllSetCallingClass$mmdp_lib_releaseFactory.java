package com.disney.wdpro.mmdp.allset.di;

import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpAllSetFragmentModule_ProvideAllSetCallingClass$mmdp_lib_releaseFactory implements e<String> {
    private final MmdpAllSetFragmentModule module;

    private MmdpAllSetFragmentModule_ProvideAllSetCallingClass$mmdp_lib_releaseFactory(MmdpAllSetFragmentModule mmdpAllSetFragmentModule) {
        this.module = mmdpAllSetFragmentModule;
    }

    public static MmdpAllSetFragmentModule_ProvideAllSetCallingClass$mmdp_lib_releaseFactory create(MmdpAllSetFragmentModule mmdpAllSetFragmentModule) {
        return new MmdpAllSetFragmentModule_ProvideAllSetCallingClass$mmdp_lib_releaseFactory(mmdpAllSetFragmentModule);
    }

    public static String provideAllSetCallingClass$mmdp_lib_release(MmdpAllSetFragmentModule mmdpAllSetFragmentModule) {
        return (String) i.e(mmdpAllSetFragmentModule.provideAllSetCallingClass$mmdp_lib_release());
    }

    public String get() {
        return provideAllSetCallingClass$mmdp_lib_release(this.module);
    }
}
