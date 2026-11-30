package com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.di;

import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class PamPurchasedEntitlementModalFragmentModule_ProvideCallingClassFactory implements e<String> {
    private final PamPurchasedEntitlementModalFragmentModule module;

    private PamPurchasedEntitlementModalFragmentModule_ProvideCallingClassFactory(PamPurchasedEntitlementModalFragmentModule pamPurchasedEntitlementModalFragmentModule) {
        this.module = pamPurchasedEntitlementModalFragmentModule;
    }

    public static PamPurchasedEntitlementModalFragmentModule_ProvideCallingClassFactory create(PamPurchasedEntitlementModalFragmentModule pamPurchasedEntitlementModalFragmentModule) {
        return new PamPurchasedEntitlementModalFragmentModule_ProvideCallingClassFactory(pamPurchasedEntitlementModalFragmentModule);
    }

    public static String provideCallingClass(PamPurchasedEntitlementModalFragmentModule pamPurchasedEntitlementModalFragmentModule) {
        return (String) i.e(pamPurchasedEntitlementModalFragmentModule.provideCallingClass());
    }

    public String get() {
        return provideCallingClass(this.module);
    }
}
