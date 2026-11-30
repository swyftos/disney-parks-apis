package com.disney.wdpro.ma.orion.ui.pam_party_model.view_factory;

import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class PamPurchasedPartyModalViewItemsFactory_Factory implements e<PamPurchasedPartyModalViewItemsFactory> {
    private final j<PamPurchasedPartyItemsFactory> itemsFactoryProvider;

    private PamPurchasedPartyModalViewItemsFactory_Factory(j<PamPurchasedPartyItemsFactory> jVar) {
        this.itemsFactoryProvider = jVar;
    }

    public static PamPurchasedPartyModalViewItemsFactory_Factory create(j<PamPurchasedPartyItemsFactory> jVar) {
        return new PamPurchasedPartyModalViewItemsFactory_Factory(jVar);
    }

    public static PamPurchasedPartyModalViewItemsFactory newInstance(PamPurchasedPartyItemsFactory pamPurchasedPartyItemsFactory) {
        return new PamPurchasedPartyModalViewItemsFactory(pamPurchasedPartyItemsFactory);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PamPurchasedPartyModalViewItemsFactory m598get() {
        return newInstance((PamPurchasedPartyItemsFactory) this.itemsFactoryProvider.get());
    }
}
