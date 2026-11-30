package com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.di;

import androidx.lifecycle.u;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class PamPurchasedEntitlementModalFragmentModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory implements e<u> {
    private final PamPurchasedEntitlementModalFragmentModule module;

    private PamPurchasedEntitlementModalFragmentModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory(PamPurchasedEntitlementModalFragmentModule pamPurchasedEntitlementModalFragmentModule) {
        this.module = pamPurchasedEntitlementModalFragmentModule;
    }

    public static PamPurchasedEntitlementModalFragmentModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory create(PamPurchasedEntitlementModalFragmentModule pamPurchasedEntitlementModalFragmentModule) {
        return new PamPurchasedEntitlementModalFragmentModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory(pamPurchasedEntitlementModalFragmentModule);
    }

    public static u provideBannerLifecycleOwner$orion_ui_release(PamPurchasedEntitlementModalFragmentModule pamPurchasedEntitlementModalFragmentModule) {
        return (u) i.e(pamPurchasedEntitlementModalFragmentModule.provideBannerLifecycleOwner$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public u m797get() {
        return provideBannerLifecycleOwner$orion_ui_release(this.module);
    }
}
