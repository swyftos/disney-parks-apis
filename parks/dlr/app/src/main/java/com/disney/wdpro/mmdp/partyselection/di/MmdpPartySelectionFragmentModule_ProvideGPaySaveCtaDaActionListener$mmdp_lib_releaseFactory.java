package com.disney.wdpro.mmdp.partyselection.di;

import com.disney.wdpro.mmdp.common.adapter.GPaySaveCtaDA;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpPartySelectionFragmentModule_ProvideGPaySaveCtaDaActionListener$mmdp_lib_releaseFactory implements e<GPaySaveCtaDA.ActionListener> {
    private final MmdpPartySelectionFragmentModule module;

    private MmdpPartySelectionFragmentModule_ProvideGPaySaveCtaDaActionListener$mmdp_lib_releaseFactory(MmdpPartySelectionFragmentModule mmdpPartySelectionFragmentModule) {
        this.module = mmdpPartySelectionFragmentModule;
    }

    public static MmdpPartySelectionFragmentModule_ProvideGPaySaveCtaDaActionListener$mmdp_lib_releaseFactory create(MmdpPartySelectionFragmentModule mmdpPartySelectionFragmentModule) {
        return new MmdpPartySelectionFragmentModule_ProvideGPaySaveCtaDaActionListener$mmdp_lib_releaseFactory(mmdpPartySelectionFragmentModule);
    }

    public static GPaySaveCtaDA.ActionListener provideGPaySaveCtaDaActionListener$mmdp_lib_release(MmdpPartySelectionFragmentModule mmdpPartySelectionFragmentModule) {
        return (GPaySaveCtaDA.ActionListener) i.e(mmdpPartySelectionFragmentModule.provideGPaySaveCtaDaActionListener$mmdp_lib_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GPaySaveCtaDA.ActionListener m267get() {
        return provideGPaySaveCtaDaActionListener$mmdp_lib_release(this.module);
    }
}
