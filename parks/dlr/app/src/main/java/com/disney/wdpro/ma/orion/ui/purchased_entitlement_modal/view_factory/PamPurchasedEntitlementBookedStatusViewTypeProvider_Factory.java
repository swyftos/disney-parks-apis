package com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.view_factory;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class PamPurchasedEntitlementBookedStatusViewTypeProvider_Factory implements e<PamPurchasedEntitlementBookedStatusViewTypeProvider> {

    private static final class InstanceHolder {
        static final PamPurchasedEntitlementBookedStatusViewTypeProvider_Factory INSTANCE = new PamPurchasedEntitlementBookedStatusViewTypeProvider_Factory();

        private InstanceHolder() {
        }
    }

    public static PamPurchasedEntitlementBookedStatusViewTypeProvider_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static PamPurchasedEntitlementBookedStatusViewTypeProvider newInstance() {
        return new PamPurchasedEntitlementBookedStatusViewTypeProvider();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PamPurchasedEntitlementBookedStatusViewTypeProvider m806get() {
        return newInstance();
    }
}
