package com.disney.wdpro.ma.orion.ui.pam_party_model.di;

import androidx.lifecycle.u;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class PamPurchasedPartyModalFragmentModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory implements e<u> {
    private final PamPurchasedPartyModalFragmentModule module;

    private PamPurchasedPartyModalFragmentModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory(PamPurchasedPartyModalFragmentModule pamPurchasedPartyModalFragmentModule) {
        this.module = pamPurchasedPartyModalFragmentModule;
    }

    public static PamPurchasedPartyModalFragmentModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory create(PamPurchasedPartyModalFragmentModule pamPurchasedPartyModalFragmentModule) {
        return new PamPurchasedPartyModalFragmentModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory(pamPurchasedPartyModalFragmentModule);
    }

    public static u provideBannerLifecycleOwner$orion_ui_release(PamPurchasedPartyModalFragmentModule pamPurchasedPartyModalFragmentModule) {
        return (u) i.e(pamPurchasedPartyModalFragmentModule.provideBannerLifecycleOwner$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public u m588get() {
        return provideBannerLifecycleOwner$orion_ui_release(this.module);
    }
}
