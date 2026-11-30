package com.disney.wdpro.mmdp.landing.di;

import com.disney.wdpro.mmdp.landing.LandingNavigator;
import com.disney.wdpro.mmdp.landing.LandingNavigatorImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpLandingFragmentModule_ProvideLandingNavigator$mmdp_lib_releaseFactory implements e<LandingNavigator> {
    private final j<LandingNavigatorImpl> implProvider;
    private final MmdpLandingFragmentModule module;

    private MmdpLandingFragmentModule_ProvideLandingNavigator$mmdp_lib_releaseFactory(MmdpLandingFragmentModule mmdpLandingFragmentModule, j<LandingNavigatorImpl> jVar) {
        this.module = mmdpLandingFragmentModule;
        this.implProvider = jVar;
    }

    public static MmdpLandingFragmentModule_ProvideLandingNavigator$mmdp_lib_releaseFactory create(MmdpLandingFragmentModule mmdpLandingFragmentModule, j<LandingNavigatorImpl> jVar) {
        return new MmdpLandingFragmentModule_ProvideLandingNavigator$mmdp_lib_releaseFactory(mmdpLandingFragmentModule, jVar);
    }

    public static LandingNavigator provideLandingNavigator$mmdp_lib_release(MmdpLandingFragmentModule mmdpLandingFragmentModule, LandingNavigatorImpl landingNavigatorImpl) {
        return (LandingNavigator) i.e(mmdpLandingFragmentModule.provideLandingNavigator$mmdp_lib_release(landingNavigatorImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LandingNavigator m201get() {
        return provideLandingNavigator$mmdp_lib_release(this.module, (LandingNavigatorImpl) this.implProvider.get());
    }
}
