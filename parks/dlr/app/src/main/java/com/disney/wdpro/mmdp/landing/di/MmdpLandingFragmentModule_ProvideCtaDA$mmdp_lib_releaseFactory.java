package com.disney.wdpro.mmdp.landing.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.mmdp.common.adapter.MmdpCtaDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpLandingFragmentModule_ProvideCtaDA$mmdp_lib_releaseFactory implements e<c<?, ?>> {
    private final j<MmdpCtaDA> ctaDAProvider;
    private final MmdpLandingFragmentModule module;

    private MmdpLandingFragmentModule_ProvideCtaDA$mmdp_lib_releaseFactory(MmdpLandingFragmentModule mmdpLandingFragmentModule, j<MmdpCtaDA> jVar) {
        this.module = mmdpLandingFragmentModule;
        this.ctaDAProvider = jVar;
    }

    public static MmdpLandingFragmentModule_ProvideCtaDA$mmdp_lib_releaseFactory create(MmdpLandingFragmentModule mmdpLandingFragmentModule, j<MmdpCtaDA> jVar) {
        return new MmdpLandingFragmentModule_ProvideCtaDA$mmdp_lib_releaseFactory(mmdpLandingFragmentModule, jVar);
    }

    public static c<?, ?> provideCtaDA$mmdp_lib_release(MmdpLandingFragmentModule mmdpLandingFragmentModule, MmdpCtaDA mmdpCtaDA) {
        return (c) i.e(mmdpLandingFragmentModule.provideCtaDA$mmdp_lib_release(mmdpCtaDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m195get() {
        return provideCtaDA$mmdp_lib_release(this.module, (MmdpCtaDA) this.ctaDAProvider.get());
    }
}
