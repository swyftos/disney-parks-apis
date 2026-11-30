package com.disney.wdpro.mmdp.di.header;

import androidx.fragment.app.r;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpActivityModule_ProvideBannerParentActivity$mmdp_lib_releaseFactory implements e<r> {
    private final MmdpActivityModule module;

    private MmdpActivityModule_ProvideBannerParentActivity$mmdp_lib_releaseFactory(MmdpActivityModule mmdpActivityModule) {
        this.module = mmdpActivityModule;
    }

    public static MmdpActivityModule_ProvideBannerParentActivity$mmdp_lib_releaseFactory create(MmdpActivityModule mmdpActivityModule) {
        return new MmdpActivityModule_ProvideBannerParentActivity$mmdp_lib_releaseFactory(mmdpActivityModule);
    }

    public static r provideBannerParentActivity$mmdp_lib_release(MmdpActivityModule mmdpActivityModule) {
        return (r) i.e(mmdpActivityModule.provideBannerParentActivity$mmdp_lib_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r m175get() {
        return provideBannerParentActivity$mmdp_lib_release(this.module);
    }
}
