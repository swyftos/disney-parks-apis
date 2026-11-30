package com.disney.wdpro.mmdp.landing.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.mmdp.common.adapter.DisclaimerTextDA;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpLandingFragmentModule_ProvideDisclaimerTextDA$mmdp_lib_releaseFactory implements e<c<?, ?>> {
    private final j<DisclaimerTextDA> disclaimerTextDAProvider;
    private final MmdpLandingFragmentModule module;

    private MmdpLandingFragmentModule_ProvideDisclaimerTextDA$mmdp_lib_releaseFactory(MmdpLandingFragmentModule mmdpLandingFragmentModule, j<DisclaimerTextDA> jVar) {
        this.module = mmdpLandingFragmentModule;
        this.disclaimerTextDAProvider = jVar;
    }

    public static MmdpLandingFragmentModule_ProvideDisclaimerTextDA$mmdp_lib_releaseFactory create(MmdpLandingFragmentModule mmdpLandingFragmentModule, j<DisclaimerTextDA> jVar) {
        return new MmdpLandingFragmentModule_ProvideDisclaimerTextDA$mmdp_lib_releaseFactory(mmdpLandingFragmentModule, jVar);
    }

    public static c<?, ?> provideDisclaimerTextDA$mmdp_lib_release(MmdpLandingFragmentModule mmdpLandingFragmentModule, DisclaimerTextDA disclaimerTextDA) {
        return (c) i.e(mmdpLandingFragmentModule.provideDisclaimerTextDA$mmdp_lib_release(disclaimerTextDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m196get() {
        return provideDisclaimerTextDA$mmdp_lib_release(this.module, (DisclaimerTextDA) this.disclaimerTextDAProvider.get());
    }
}
