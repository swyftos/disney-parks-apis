package com.disney.wdpro.mmdp.partyselection.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.mmdp.common.adapter.PartySelectionMessageDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpPartySelectionFragmentModule_ProvidePartySelectionDisclaimerDA$mmdp_lib_releaseFactory implements e<c<?, ?>> {
    private final MmdpPartySelectionFragmentModule module;
    private final j<PartySelectionMessageDA> partySelectionMessageDaProvider;

    private MmdpPartySelectionFragmentModule_ProvidePartySelectionDisclaimerDA$mmdp_lib_releaseFactory(MmdpPartySelectionFragmentModule mmdpPartySelectionFragmentModule, j<PartySelectionMessageDA> jVar) {
        this.module = mmdpPartySelectionFragmentModule;
        this.partySelectionMessageDaProvider = jVar;
    }

    public static MmdpPartySelectionFragmentModule_ProvidePartySelectionDisclaimerDA$mmdp_lib_releaseFactory create(MmdpPartySelectionFragmentModule mmdpPartySelectionFragmentModule, j<PartySelectionMessageDA> jVar) {
        return new MmdpPartySelectionFragmentModule_ProvidePartySelectionDisclaimerDA$mmdp_lib_releaseFactory(mmdpPartySelectionFragmentModule, jVar);
    }

    public static c<?, ?> providePartySelectionDisclaimerDA$mmdp_lib_release(MmdpPartySelectionFragmentModule mmdpPartySelectionFragmentModule, PartySelectionMessageDA partySelectionMessageDA) {
        return (c) i.e(mmdpPartySelectionFragmentModule.providePartySelectionDisclaimerDA$mmdp_lib_release(partySelectionMessageDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m272get() {
        return providePartySelectionDisclaimerDA$mmdp_lib_release(this.module, (PartySelectionMessageDA) this.partySelectionMessageDaProvider.get());
    }
}
