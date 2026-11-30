package com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.di;

import android.content.res.Resources;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class PamPurchasedEntitlementModalFragmentModule_ProvideResourcesFactory implements e<Resources> {
    private final PamPurchasedEntitlementModalFragmentModule module;

    private PamPurchasedEntitlementModalFragmentModule_ProvideResourcesFactory(PamPurchasedEntitlementModalFragmentModule pamPurchasedEntitlementModalFragmentModule) {
        this.module = pamPurchasedEntitlementModalFragmentModule;
    }

    public static PamPurchasedEntitlementModalFragmentModule_ProvideResourcesFactory create(PamPurchasedEntitlementModalFragmentModule pamPurchasedEntitlementModalFragmentModule) {
        return new PamPurchasedEntitlementModalFragmentModule_ProvideResourcesFactory(pamPurchasedEntitlementModalFragmentModule);
    }

    public static Resources provideResources(PamPurchasedEntitlementModalFragmentModule pamPurchasedEntitlementModalFragmentModule) {
        return (Resources) i.e(pamPurchasedEntitlementModalFragmentModule.provideResources());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Resources m804get() {
        return provideResources(this.module);
    }
}
