package com.disney.wdpro.mmdp.partyselection.di;

import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpPartySelectionFragmentModule_ProvidePartySelectionCallingClass$mmdp_lib_releaseFactory implements e<String> {
    private final MmdpPartySelectionFragmentModule module;

    private MmdpPartySelectionFragmentModule_ProvidePartySelectionCallingClass$mmdp_lib_releaseFactory(MmdpPartySelectionFragmentModule mmdpPartySelectionFragmentModule) {
        this.module = mmdpPartySelectionFragmentModule;
    }

    public static MmdpPartySelectionFragmentModule_ProvidePartySelectionCallingClass$mmdp_lib_releaseFactory create(MmdpPartySelectionFragmentModule mmdpPartySelectionFragmentModule) {
        return new MmdpPartySelectionFragmentModule_ProvidePartySelectionCallingClass$mmdp_lib_releaseFactory(mmdpPartySelectionFragmentModule);
    }

    public static String providePartySelectionCallingClass$mmdp_lib_release(MmdpPartySelectionFragmentModule mmdpPartySelectionFragmentModule) {
        return (String) i.e(mmdpPartySelectionFragmentModule.providePartySelectionCallingClass$mmdp_lib_release());
    }

    public String get() {
        return providePartySelectionCallingClass$mmdp_lib_release(this.module);
    }
}
