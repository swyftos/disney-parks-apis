package com.disney.wdpro.mmdp.partyselection.di;

import com.disney.wdpro.commons.adapter.c;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpPartySelectionFragmentModule_ProvideEmptyStateMessageDelegateAdapter$mmdp_lib_releaseFactory implements e<c<?, ?>> {
    private final MmdpPartySelectionFragmentModule module;

    private MmdpPartySelectionFragmentModule_ProvideEmptyStateMessageDelegateAdapter$mmdp_lib_releaseFactory(MmdpPartySelectionFragmentModule mmdpPartySelectionFragmentModule) {
        this.module = mmdpPartySelectionFragmentModule;
    }

    public static MmdpPartySelectionFragmentModule_ProvideEmptyStateMessageDelegateAdapter$mmdp_lib_releaseFactory create(MmdpPartySelectionFragmentModule mmdpPartySelectionFragmentModule) {
        return new MmdpPartySelectionFragmentModule_ProvideEmptyStateMessageDelegateAdapter$mmdp_lib_releaseFactory(mmdpPartySelectionFragmentModule);
    }

    public static c<?, ?> provideEmptyStateMessageDelegateAdapter$mmdp_lib_release(MmdpPartySelectionFragmentModule mmdpPartySelectionFragmentModule) {
        return (c) i.e(mmdpPartySelectionFragmentModule.provideEmptyStateMessageDelegateAdapter$mmdp_lib_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m263get() {
        return provideEmptyStateMessageDelegateAdapter$mmdp_lib_release(this.module);
    }
}
