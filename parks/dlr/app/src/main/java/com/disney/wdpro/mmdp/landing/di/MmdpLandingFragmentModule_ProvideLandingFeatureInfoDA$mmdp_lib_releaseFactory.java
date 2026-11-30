package com.disney.wdpro.mmdp.landing.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.mmdp.landing.adapter.FeatureListDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpLandingFragmentModule_ProvideLandingFeatureInfoDA$mmdp_lib_releaseFactory implements e<c<?, ?>> {
    private final j<FeatureListDA> featureListDAProvider;
    private final MmdpLandingFragmentModule module;

    private MmdpLandingFragmentModule_ProvideLandingFeatureInfoDA$mmdp_lib_releaseFactory(MmdpLandingFragmentModule mmdpLandingFragmentModule, j<FeatureListDA> jVar) {
        this.module = mmdpLandingFragmentModule;
        this.featureListDAProvider = jVar;
    }

    public static MmdpLandingFragmentModule_ProvideLandingFeatureInfoDA$mmdp_lib_releaseFactory create(MmdpLandingFragmentModule mmdpLandingFragmentModule, j<FeatureListDA> jVar) {
        return new MmdpLandingFragmentModule_ProvideLandingFeatureInfoDA$mmdp_lib_releaseFactory(mmdpLandingFragmentModule, jVar);
    }

    public static c<?, ?> provideLandingFeatureInfoDA$mmdp_lib_release(MmdpLandingFragmentModule mmdpLandingFragmentModule, FeatureListDA featureListDA) {
        return (c) i.e(mmdpLandingFragmentModule.provideLandingFeatureInfoDA$mmdp_lib_release(featureListDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m200get() {
        return provideLandingFeatureInfoDA$mmdp_lib_release(this.module, (FeatureListDA) this.featureListDAProvider.get());
    }
}
