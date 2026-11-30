package com.disney.wdpro.mmdp.di.header;

import androidx.lifecycle.u;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpActivityModule_ProvideBannerLifecycleOwner$mmdp_lib_releaseFactory implements e<u> {
    private final MmdpActivityModule module;

    private MmdpActivityModule_ProvideBannerLifecycleOwner$mmdp_lib_releaseFactory(MmdpActivityModule mmdpActivityModule) {
        this.module = mmdpActivityModule;
    }

    public static MmdpActivityModule_ProvideBannerLifecycleOwner$mmdp_lib_releaseFactory create(MmdpActivityModule mmdpActivityModule) {
        return new MmdpActivityModule_ProvideBannerLifecycleOwner$mmdp_lib_releaseFactory(mmdpActivityModule);
    }

    public static u provideBannerLifecycleOwner$mmdp_lib_release(MmdpActivityModule mmdpActivityModule) {
        return (u) i.e(mmdpActivityModule.provideBannerLifecycleOwner$mmdp_lib_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public u m174get() {
        return provideBannerLifecycleOwner$mmdp_lib_release(this.module);
    }
}
