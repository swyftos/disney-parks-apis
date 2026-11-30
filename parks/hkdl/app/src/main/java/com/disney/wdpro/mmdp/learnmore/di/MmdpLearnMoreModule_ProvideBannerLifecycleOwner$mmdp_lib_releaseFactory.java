package com.disney.wdpro.mmdp.learnmore.di;

import androidx.lifecycle.u;
import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpLearnMoreModule_ProvideBannerLifecycleOwner$mmdp_lib_releaseFactory implements e<u> {
    private final MmdpLearnMoreModule module;

    private MmdpLearnMoreModule_ProvideBannerLifecycleOwner$mmdp_lib_releaseFactory(MmdpLearnMoreModule mmdpLearnMoreModule) {
        this.module = mmdpLearnMoreModule;
    }

    public static MmdpLearnMoreModule_ProvideBannerLifecycleOwner$mmdp_lib_releaseFactory create(MmdpLearnMoreModule mmdpLearnMoreModule) {
        return new MmdpLearnMoreModule_ProvideBannerLifecycleOwner$mmdp_lib_releaseFactory(mmdpLearnMoreModule);
    }

    public static u provideBannerLifecycleOwner$mmdp_lib_release(MmdpLearnMoreModule mmdpLearnMoreModule) {
        return (u) i.e(mmdpLearnMoreModule.provideBannerLifecycleOwner$mmdp_lib_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public u m210get() {
        return provideBannerLifecycleOwner$mmdp_lib_release(this.module);
    }
}
