package com.disney.wdpro.mmdp.partyselection.di;

import androidx.lifecycle.u;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpPartySelectionFragmentModule_ProvideBannerLifecycleOwner$mmdp_lib_releaseFactory implements e<u> {
    private final MmdpPartySelectionFragmentModule module;

    private MmdpPartySelectionFragmentModule_ProvideBannerLifecycleOwner$mmdp_lib_releaseFactory(MmdpPartySelectionFragmentModule mmdpPartySelectionFragmentModule) {
        this.module = mmdpPartySelectionFragmentModule;
    }

    public static MmdpPartySelectionFragmentModule_ProvideBannerLifecycleOwner$mmdp_lib_releaseFactory create(MmdpPartySelectionFragmentModule mmdpPartySelectionFragmentModule) {
        return new MmdpPartySelectionFragmentModule_ProvideBannerLifecycleOwner$mmdp_lib_releaseFactory(mmdpPartySelectionFragmentModule);
    }

    public static u provideBannerLifecycleOwner$mmdp_lib_release(MmdpPartySelectionFragmentModule mmdpPartySelectionFragmentModule) {
        return (u) i.e(mmdpPartySelectionFragmentModule.provideBannerLifecycleOwner$mmdp_lib_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public u m261get() {
        return provideBannerLifecycleOwner$mmdp_lib_release(this.module);
    }
}
