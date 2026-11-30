package com.disney.wdpro.ma.orion.ui.pam_party_model.di;

import androidx.fragment.app.r;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class PamPurchasedPartyModalFragmentModule_ProvideBannerParentActivity$orion_ui_releaseFactory implements e<r> {
    private final PamPurchasedPartyModalFragmentModule module;

    private PamPurchasedPartyModalFragmentModule_ProvideBannerParentActivity$orion_ui_releaseFactory(PamPurchasedPartyModalFragmentModule pamPurchasedPartyModalFragmentModule) {
        this.module = pamPurchasedPartyModalFragmentModule;
    }

    public static PamPurchasedPartyModalFragmentModule_ProvideBannerParentActivity$orion_ui_releaseFactory create(PamPurchasedPartyModalFragmentModule pamPurchasedPartyModalFragmentModule) {
        return new PamPurchasedPartyModalFragmentModule_ProvideBannerParentActivity$orion_ui_releaseFactory(pamPurchasedPartyModalFragmentModule);
    }

    public static r provideBannerParentActivity$orion_ui_release(PamPurchasedPartyModalFragmentModule pamPurchasedPartyModalFragmentModule) {
        return (r) i.e(pamPurchasedPartyModalFragmentModule.provideBannerParentActivity$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r m589get() {
        return provideBannerParentActivity$orion_ui_release(this.module);
    }
}
