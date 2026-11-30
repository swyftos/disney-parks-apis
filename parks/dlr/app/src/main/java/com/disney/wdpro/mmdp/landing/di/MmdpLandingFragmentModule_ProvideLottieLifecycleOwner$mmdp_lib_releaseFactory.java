package com.disney.wdpro.mmdp.landing.di;

import androidx.lifecycle.u;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpLandingFragmentModule_ProvideLottieLifecycleOwner$mmdp_lib_releaseFactory implements e<u> {
    private final MmdpLandingFragmentModule module;

    private MmdpLandingFragmentModule_ProvideLottieLifecycleOwner$mmdp_lib_releaseFactory(MmdpLandingFragmentModule mmdpLandingFragmentModule) {
        this.module = mmdpLandingFragmentModule;
    }

    public static MmdpLandingFragmentModule_ProvideLottieLifecycleOwner$mmdp_lib_releaseFactory create(MmdpLandingFragmentModule mmdpLandingFragmentModule) {
        return new MmdpLandingFragmentModule_ProvideLottieLifecycleOwner$mmdp_lib_releaseFactory(mmdpLandingFragmentModule);
    }

    public static u provideLottieLifecycleOwner$mmdp_lib_release(MmdpLandingFragmentModule mmdpLandingFragmentModule) {
        return (u) i.e(mmdpLandingFragmentModule.provideLottieLifecycleOwner$mmdp_lib_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public u m202get() {
        return provideLottieLifecycleOwner$mmdp_lib_release(this.module);
    }
}
