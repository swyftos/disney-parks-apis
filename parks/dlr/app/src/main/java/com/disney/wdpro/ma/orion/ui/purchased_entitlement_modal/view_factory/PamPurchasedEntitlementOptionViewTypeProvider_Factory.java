package com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.view_factory;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class PamPurchasedEntitlementOptionViewTypeProvider_Factory implements e<PamPurchasedEntitlementOptionViewTypeProvider> {

    private static final class InstanceHolder {
        static final PamPurchasedEntitlementOptionViewTypeProvider_Factory INSTANCE = new PamPurchasedEntitlementOptionViewTypeProvider_Factory();

        private InstanceHolder() {
        }
    }

    public static PamPurchasedEntitlementOptionViewTypeProvider_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static PamPurchasedEntitlementOptionViewTypeProvider newInstance() {
        return new PamPurchasedEntitlementOptionViewTypeProvider();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PamPurchasedEntitlementOptionViewTypeProvider m809get() {
        return newInstance();
    }
}
