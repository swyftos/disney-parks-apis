package com.disney.wdpro.mmdp.learnmore.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.mmdp.landing.adapter.FeatureListDA;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpLearnMoreModule_ProvideLandingFeatureInfoDA$mmdp_lib_releaseFactory implements e<c<?, ?>> {
    private final j<FeatureListDA> featureListDAProvider;
    private final MmdpLearnMoreModule module;

    private MmdpLearnMoreModule_ProvideLandingFeatureInfoDA$mmdp_lib_releaseFactory(MmdpLearnMoreModule mmdpLearnMoreModule, j<FeatureListDA> jVar) {
        this.module = mmdpLearnMoreModule;
        this.featureListDAProvider = jVar;
    }

    public static MmdpLearnMoreModule_ProvideLandingFeatureInfoDA$mmdp_lib_releaseFactory create(MmdpLearnMoreModule mmdpLearnMoreModule, j<FeatureListDA> jVar) {
        return new MmdpLearnMoreModule_ProvideLandingFeatureInfoDA$mmdp_lib_releaseFactory(mmdpLearnMoreModule, jVar);
    }

    public static c<?, ?> provideLandingFeatureInfoDA$mmdp_lib_release(MmdpLearnMoreModule mmdpLearnMoreModule, FeatureListDA featureListDA) {
        return (c) i.e(mmdpLearnMoreModule.provideLandingFeatureInfoDA$mmdp_lib_release(featureListDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m215get() {
        return provideLandingFeatureInfoDA$mmdp_lib_release(this.module, (FeatureListDA) this.featureListDAProvider.get());
    }
}
