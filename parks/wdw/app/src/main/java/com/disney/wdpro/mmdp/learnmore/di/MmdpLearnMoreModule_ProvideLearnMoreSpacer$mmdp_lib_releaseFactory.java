package com.disney.wdpro.mmdp.learnmore.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.mmdp.common.adapter.SpacerDA;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes21.dex */
public final class MmdpLearnMoreModule_ProvideLearnMoreSpacer$mmdp_lib_releaseFactory implements e<c<?, ?>> {
    private final MmdpLearnMoreModule module;
    private final j<SpacerDA> spacerDAMmdpProvider;

    private MmdpLearnMoreModule_ProvideLearnMoreSpacer$mmdp_lib_releaseFactory(MmdpLearnMoreModule mmdpLearnMoreModule, j<SpacerDA> jVar) {
        this.module = mmdpLearnMoreModule;
        this.spacerDAMmdpProvider = jVar;
    }

    public static MmdpLearnMoreModule_ProvideLearnMoreSpacer$mmdp_lib_releaseFactory create(MmdpLearnMoreModule mmdpLearnMoreModule, j<SpacerDA> jVar) {
        return new MmdpLearnMoreModule_ProvideLearnMoreSpacer$mmdp_lib_releaseFactory(mmdpLearnMoreModule, jVar);
    }

    public static c<?, ?> provideLearnMoreSpacer$mmdp_lib_release(MmdpLearnMoreModule mmdpLearnMoreModule, SpacerDA spacerDA) {
        return (c) i.e(mmdpLearnMoreModule.provideLearnMoreSpacer$mmdp_lib_release(spacerDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m217get() {
        return provideLearnMoreSpacer$mmdp_lib_release(this.module, (SpacerDA) this.spacerDAMmdpProvider.get());
    }
}
