package com.disney.wdpro.mmdp.allset.di;

import androidx.fragment.app.r;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpAllSetFragmentModule_ProvideBannerParentActivity$mmdp_lib_releaseFactory implements e<r> {
    private final MmdpAllSetFragmentModule module;

    private MmdpAllSetFragmentModule_ProvideBannerParentActivity$mmdp_lib_releaseFactory(MmdpAllSetFragmentModule mmdpAllSetFragmentModule) {
        this.module = mmdpAllSetFragmentModule;
    }

    public static MmdpAllSetFragmentModule_ProvideBannerParentActivity$mmdp_lib_releaseFactory create(MmdpAllSetFragmentModule mmdpAllSetFragmentModule) {
        return new MmdpAllSetFragmentModule_ProvideBannerParentActivity$mmdp_lib_releaseFactory(mmdpAllSetFragmentModule);
    }

    public static r provideBannerParentActivity$mmdp_lib_release(MmdpAllSetFragmentModule mmdpAllSetFragmentModule) {
        return (r) i.e(mmdpAllSetFragmentModule.provideBannerParentActivity$mmdp_lib_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r m7get() {
        return provideBannerParentActivity$mmdp_lib_release(this.module);
    }
}
