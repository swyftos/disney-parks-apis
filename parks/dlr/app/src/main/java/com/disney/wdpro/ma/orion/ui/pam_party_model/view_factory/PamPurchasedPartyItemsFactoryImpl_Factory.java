package com.disney.wdpro.ma.orion.ui.pam_party_model.view_factory;

import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class PamPurchasedPartyItemsFactoryImpl_Factory implements e<PamPurchasedPartyItemsFactoryImpl> {
    private final j<PamPurchasedPartyBookedStatusViewTypeProvider> bookedStatusViewTypeProvider;

    private PamPurchasedPartyItemsFactoryImpl_Factory(j<PamPurchasedPartyBookedStatusViewTypeProvider> jVar) {
        this.bookedStatusViewTypeProvider = jVar;
    }

    public static PamPurchasedPartyItemsFactoryImpl_Factory create(j<PamPurchasedPartyBookedStatusViewTypeProvider> jVar) {
        return new PamPurchasedPartyItemsFactoryImpl_Factory(jVar);
    }

    public static PamPurchasedPartyItemsFactoryImpl newInstance(PamPurchasedPartyBookedStatusViewTypeProvider pamPurchasedPartyBookedStatusViewTypeProvider) {
        return new PamPurchasedPartyItemsFactoryImpl(pamPurchasedPartyBookedStatusViewTypeProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PamPurchasedPartyItemsFactoryImpl m597get() {
        return newInstance((PamPurchasedPartyBookedStatusViewTypeProvider) this.bookedStatusViewTypeProvider.get());
    }
}
