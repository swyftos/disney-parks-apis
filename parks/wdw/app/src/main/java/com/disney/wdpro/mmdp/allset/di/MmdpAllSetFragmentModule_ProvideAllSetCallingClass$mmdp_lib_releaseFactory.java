package com.disney.wdpro.mmdp.allset.di;

import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes21.dex */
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
