package com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.view_factory;

import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes14.dex */
public final class PamPurchasedEntitlementItemsFactoryImpl_Factory implements e<PamPurchasedEntitlementItemsFactoryImpl> {
    private final j<PamPurchasedEntitlementBookedStatusViewTypeProvider> bookedStatusViewTypeProvider;
    private final j<PamPurchasedEntitlementOptionViewTypeProvider> optionViewTypeProvider;

    private PamPurchasedEntitlementItemsFactoryImpl_Factory(j<PamPurchasedEntitlementOptionViewTypeProvider> jVar, j<PamPurchasedEntitlementBookedStatusViewTypeProvider> jVar2) {
        this.optionViewTypeProvider = jVar;
        this.bookedStatusViewTypeProvider = jVar2;
    }

    public static PamPurchasedEntitlementItemsFactoryImpl_Factory create(j<PamPurchasedEntitlementOptionViewTypeProvider> jVar, j<PamPurchasedEntitlementBookedStatusViewTypeProvider> jVar2) {
        return new PamPurchasedEntitlementItemsFactoryImpl_Factory(jVar, jVar2);
    }

    public static PamPurchasedEntitlementItemsFactoryImpl newInstance(PamPurchasedEntitlementOptionViewTypeProvider pamPurchasedEntitlementOptionViewTypeProvider, PamPurchasedEntitlementBookedStatusViewTypeProvider pamPurchasedEntitlementBookedStatusViewTypeProvider) {
        return new PamPurchasedEntitlementItemsFactoryImpl(pamPurchasedEntitlementOptionViewTypeProvider, pamPurchasedEntitlementBookedStatusViewTypeProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PamPurchasedEntitlementItemsFactoryImpl m807get() {
        return newInstance((PamPurchasedEntitlementOptionViewTypeProvider) this.optionViewTypeProvider.get(), (PamPurchasedEntitlementBookedStatusViewTypeProvider) this.bookedStatusViewTypeProvider.get());
    }
}
