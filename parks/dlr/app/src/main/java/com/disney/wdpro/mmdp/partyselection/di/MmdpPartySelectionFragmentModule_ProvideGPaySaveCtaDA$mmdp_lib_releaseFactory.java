package com.disney.wdpro.mmdp.partyselection.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.mmdp.common.adapter.GPaySaveCtaDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpPartySelectionFragmentModule_ProvideGPaySaveCtaDA$mmdp_lib_releaseFactory implements e<c<?, ?>> {
    private final j<GPaySaveCtaDA> gPaySaveCtaDaProvider;
    private final MmdpPartySelectionFragmentModule module;

    private MmdpPartySelectionFragmentModule_ProvideGPaySaveCtaDA$mmdp_lib_releaseFactory(MmdpPartySelectionFragmentModule mmdpPartySelectionFragmentModule, j<GPaySaveCtaDA> jVar) {
        this.module = mmdpPartySelectionFragmentModule;
        this.gPaySaveCtaDaProvider = jVar;
    }

    public static MmdpPartySelectionFragmentModule_ProvideGPaySaveCtaDA$mmdp_lib_releaseFactory create(MmdpPartySelectionFragmentModule mmdpPartySelectionFragmentModule, j<GPaySaveCtaDA> jVar) {
        return new MmdpPartySelectionFragmentModule_ProvideGPaySaveCtaDA$mmdp_lib_releaseFactory(mmdpPartySelectionFragmentModule, jVar);
    }

    public static c<?, ?> provideGPaySaveCtaDA$mmdp_lib_release(MmdpPartySelectionFragmentModule mmdpPartySelectionFragmentModule, GPaySaveCtaDA gPaySaveCtaDA) {
        return (c) i.e(mmdpPartySelectionFragmentModule.provideGPaySaveCtaDA$mmdp_lib_release(gPaySaveCtaDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m266get() {
        return provideGPaySaveCtaDA$mmdp_lib_release(this.module, (GPaySaveCtaDA) this.gPaySaveCtaDaProvider.get());
    }
}
