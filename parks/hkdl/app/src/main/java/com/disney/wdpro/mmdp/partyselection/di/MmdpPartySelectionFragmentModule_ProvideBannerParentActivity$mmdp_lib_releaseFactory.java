package com.disney.wdpro.mmdp.partyselection.di;

import androidx.fragment.app.r;
import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpPartySelectionFragmentModule_ProvideBannerParentActivity$mmdp_lib_releaseFactory implements e<r> {
    private final MmdpPartySelectionFragmentModule module;

    private MmdpPartySelectionFragmentModule_ProvideBannerParentActivity$mmdp_lib_releaseFactory(MmdpPartySelectionFragmentModule mmdpPartySelectionFragmentModule) {
        this.module = mmdpPartySelectionFragmentModule;
    }

    public static MmdpPartySelectionFragmentModule_ProvideBannerParentActivity$mmdp_lib_releaseFactory create(MmdpPartySelectionFragmentModule mmdpPartySelectionFragmentModule) {
        return new MmdpPartySelectionFragmentModule_ProvideBannerParentActivity$mmdp_lib_releaseFactory(mmdpPartySelectionFragmentModule);
    }

    public static r provideBannerParentActivity$mmdp_lib_release(MmdpPartySelectionFragmentModule mmdpPartySelectionFragmentModule) {
        return (r) i.e(mmdpPartySelectionFragmentModule.provideBannerParentActivity$mmdp_lib_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r m262get() {
        return provideBannerParentActivity$mmdp_lib_release(this.module);
    }
}
