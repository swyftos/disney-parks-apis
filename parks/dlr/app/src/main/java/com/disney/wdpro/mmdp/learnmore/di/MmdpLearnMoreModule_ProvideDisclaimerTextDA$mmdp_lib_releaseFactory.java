package com.disney.wdpro.mmdp.learnmore.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.mmdp.common.adapter.DisclaimerTextDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpLearnMoreModule_ProvideDisclaimerTextDA$mmdp_lib_releaseFactory implements e<c<?, ?>> {
    private final j<DisclaimerTextDA> disclaimerTextDAProvider;
    private final MmdpLearnMoreModule module;

    private MmdpLearnMoreModule_ProvideDisclaimerTextDA$mmdp_lib_releaseFactory(MmdpLearnMoreModule mmdpLearnMoreModule, j<DisclaimerTextDA> jVar) {
        this.module = mmdpLearnMoreModule;
        this.disclaimerTextDAProvider = jVar;
    }

    public static MmdpLearnMoreModule_ProvideDisclaimerTextDA$mmdp_lib_releaseFactory create(MmdpLearnMoreModule mmdpLearnMoreModule, j<DisclaimerTextDA> jVar) {
        return new MmdpLearnMoreModule_ProvideDisclaimerTextDA$mmdp_lib_releaseFactory(mmdpLearnMoreModule, jVar);
    }

    public static c<?, ?> provideDisclaimerTextDA$mmdp_lib_release(MmdpLearnMoreModule mmdpLearnMoreModule, DisclaimerTextDA disclaimerTextDA) {
        return (c) i.e(mmdpLearnMoreModule.provideDisclaimerTextDA$mmdp_lib_release(disclaimerTextDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m213get() {
        return provideDisclaimerTextDA$mmdp_lib_release(this.module, (DisclaimerTextDA) this.disclaimerTextDAProvider.get());
    }
}
