package com.disney.wdpro.mmdp.partyselection.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.mmdp.common.adapter.SpacerDA;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpPartySelectionFragmentModule_ProvideLearnMoreSpacer$mmdp_lib_releaseFactory implements e<c<?, ?>> {
    private final MmdpPartySelectionFragmentModule module;
    private final j<SpacerDA> spacerDAMmdpProvider;

    private MmdpPartySelectionFragmentModule_ProvideLearnMoreSpacer$mmdp_lib_releaseFactory(MmdpPartySelectionFragmentModule mmdpPartySelectionFragmentModule, j<SpacerDA> jVar) {
        this.module = mmdpPartySelectionFragmentModule;
        this.spacerDAMmdpProvider = jVar;
    }

    public static MmdpPartySelectionFragmentModule_ProvideLearnMoreSpacer$mmdp_lib_releaseFactory create(MmdpPartySelectionFragmentModule mmdpPartySelectionFragmentModule, j<SpacerDA> jVar) {
        return new MmdpPartySelectionFragmentModule_ProvideLearnMoreSpacer$mmdp_lib_releaseFactory(mmdpPartySelectionFragmentModule, jVar);
    }

    public static c<?, ?> provideLearnMoreSpacer$mmdp_lib_release(MmdpPartySelectionFragmentModule mmdpPartySelectionFragmentModule, SpacerDA spacerDA) {
        return (c) i.e(mmdpPartySelectionFragmentModule.provideLearnMoreSpacer$mmdp_lib_release(spacerDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m269get() {
        return provideLearnMoreSpacer$mmdp_lib_release(this.module, (SpacerDA) this.spacerDAMmdpProvider.get());
    }
}
