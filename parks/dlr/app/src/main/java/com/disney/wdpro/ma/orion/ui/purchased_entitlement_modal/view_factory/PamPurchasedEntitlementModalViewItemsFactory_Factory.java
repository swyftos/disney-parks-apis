package com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.view_factory;

import com.disney.wdpro.ma.view_commons.configs.MAContainerConfigFactory;
import com.disney.wdpro.ma.view_commons.dimension.MAPaddingFactory;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class PamPurchasedEntitlementModalViewItemsFactory_Factory implements e<PamPurchasedEntitlementModalViewItemsFactory> {
    private final j<MAContainerConfigFactory> containerConfigFactoryProvider;
    private final j<PamPurchasedEntitlementItemsFactory> itemsFactoryProvider;
    private final j<MAPaddingFactory> paddingFactoryProvider;

    private PamPurchasedEntitlementModalViewItemsFactory_Factory(j<PamPurchasedEntitlementItemsFactory> jVar, j<MAContainerConfigFactory> jVar2, j<MAPaddingFactory> jVar3) {
        this.itemsFactoryProvider = jVar;
        this.containerConfigFactoryProvider = jVar2;
        this.paddingFactoryProvider = jVar3;
    }

    public static PamPurchasedEntitlementModalViewItemsFactory_Factory create(j<PamPurchasedEntitlementItemsFactory> jVar, j<MAContainerConfigFactory> jVar2, j<MAPaddingFactory> jVar3) {
        return new PamPurchasedEntitlementModalViewItemsFactory_Factory(jVar, jVar2, jVar3);
    }

    public static PamPurchasedEntitlementModalViewItemsFactory newInstance(PamPurchasedEntitlementItemsFactory pamPurchasedEntitlementItemsFactory, MAContainerConfigFactory mAContainerConfigFactory, MAPaddingFactory mAPaddingFactory) {
        return new PamPurchasedEntitlementModalViewItemsFactory(pamPurchasedEntitlementItemsFactory, mAContainerConfigFactory, mAPaddingFactory);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PamPurchasedEntitlementModalViewItemsFactory m808get() {
        return newInstance((PamPurchasedEntitlementItemsFactory) this.itemsFactoryProvider.get(), (MAContainerConfigFactory) this.containerConfigFactoryProvider.get(), (MAPaddingFactory) this.paddingFactoryProvider.get());
    }
}
