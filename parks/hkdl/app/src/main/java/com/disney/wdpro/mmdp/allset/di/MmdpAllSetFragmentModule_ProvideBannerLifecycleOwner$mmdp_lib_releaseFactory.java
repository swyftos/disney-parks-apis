package com.disney.wdpro.mmdp.allset.di;

import androidx.lifecycle.u;
import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpAllSetFragmentModule_ProvideBannerLifecycleOwner$mmdp_lib_releaseFactory implements e<u> {
    private final MmdpAllSetFragmentModule module;

    private MmdpAllSetFragmentModule_ProvideBannerLifecycleOwner$mmdp_lib_releaseFactory(MmdpAllSetFragmentModule mmdpAllSetFragmentModule) {
        this.module = mmdpAllSetFragmentModule;
    }

    public static MmdpAllSetFragmentModule_ProvideBannerLifecycleOwner$mmdp_lib_releaseFactory create(MmdpAllSetFragmentModule mmdpAllSetFragmentModule) {
        return new MmdpAllSetFragmentModule_ProvideBannerLifecycleOwner$mmdp_lib_releaseFactory(mmdpAllSetFragmentModule);
    }

    public static u provideBannerLifecycleOwner$mmdp_lib_release(MmdpAllSetFragmentModule mmdpAllSetFragmentModule) {
        return (u) i.e(mmdpAllSetFragmentModule.provideBannerLifecycleOwner$mmdp_lib_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public u m6get() {
        return provideBannerLifecycleOwner$mmdp_lib_release(this.module);
    }
}
