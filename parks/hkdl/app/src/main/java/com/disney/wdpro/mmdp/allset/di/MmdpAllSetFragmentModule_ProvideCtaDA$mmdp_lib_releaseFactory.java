package com.disney.wdpro.mmdp.allset.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.mmdp.common.adapter.MmdpCtaDA;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpAllSetFragmentModule_ProvideCtaDA$mmdp_lib_releaseFactory implements e<c<?, ?>> {
    private final j<MmdpCtaDA> ctaDAProvider;
    private final MmdpAllSetFragmentModule module;

    private MmdpAllSetFragmentModule_ProvideCtaDA$mmdp_lib_releaseFactory(MmdpAllSetFragmentModule mmdpAllSetFragmentModule, j<MmdpCtaDA> jVar) {
        this.module = mmdpAllSetFragmentModule;
        this.ctaDAProvider = jVar;
    }

    public static MmdpAllSetFragmentModule_ProvideCtaDA$mmdp_lib_releaseFactory create(MmdpAllSetFragmentModule mmdpAllSetFragmentModule, j<MmdpCtaDA> jVar) {
        return new MmdpAllSetFragmentModule_ProvideCtaDA$mmdp_lib_releaseFactory(mmdpAllSetFragmentModule, jVar);
    }

    public static c<?, ?> provideCtaDA$mmdp_lib_release(MmdpAllSetFragmentModule mmdpAllSetFragmentModule, MmdpCtaDA mmdpCtaDA) {
        return (c) i.e(mmdpAllSetFragmentModule.provideCtaDA$mmdp_lib_release(mmdpCtaDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m9get() {
        return provideCtaDA$mmdp_lib_release(this.module, (MmdpCtaDA) this.ctaDAProvider.get());
    }
}
