package com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.di;

import androidx.fragment.app.r;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class PamPurchasedEntitlementModalFragmentModule_ProvideBannerParentActivity$orion_ui_releaseFactory implements e<r> {
    private final PamPurchasedEntitlementModalFragmentModule module;

    private PamPurchasedEntitlementModalFragmentModule_ProvideBannerParentActivity$orion_ui_releaseFactory(PamPurchasedEntitlementModalFragmentModule pamPurchasedEntitlementModalFragmentModule) {
        this.module = pamPurchasedEntitlementModalFragmentModule;
    }

    public static PamPurchasedEntitlementModalFragmentModule_ProvideBannerParentActivity$orion_ui_releaseFactory create(PamPurchasedEntitlementModalFragmentModule pamPurchasedEntitlementModalFragmentModule) {
        return new PamPurchasedEntitlementModalFragmentModule_ProvideBannerParentActivity$orion_ui_releaseFactory(pamPurchasedEntitlementModalFragmentModule);
    }

    public static r provideBannerParentActivity$orion_ui_release(PamPurchasedEntitlementModalFragmentModule pamPurchasedEntitlementModalFragmentModule) {
        return (r) i.e(pamPurchasedEntitlementModalFragmentModule.provideBannerParentActivity$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r m798get() {
        return provideBannerParentActivity$orion_ui_release(this.module);
    }
}
