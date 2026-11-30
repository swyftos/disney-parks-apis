package com.disney.wdpro.ma.orion.ui.confirmation;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.ui.confirmation.mapper.OrionGuestModelToConfirmationPartyMapper;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPaymentConfirmedViewTypeFactory_Factory implements e<OrionPaymentConfirmedViewTypeFactory> {
    private final j<OrionGuestModelToConfirmationPartyMapper> partyMapperProvider;
    private final j<MAAssetTypeRendererFactory> rendererFactoryProvider;
    private final j<x> timeProvider;

    private OrionPaymentConfirmedViewTypeFactory_Factory(j<MAAssetTypeRendererFactory> jVar, j<OrionGuestModelToConfirmationPartyMapper> jVar2, j<x> jVar3) {
        this.rendererFactoryProvider = jVar;
        this.partyMapperProvider = jVar2;
        this.timeProvider = jVar3;
    }

    public static OrionPaymentConfirmedViewTypeFactory_Factory create(j<MAAssetTypeRendererFactory> jVar, j<OrionGuestModelToConfirmationPartyMapper> jVar2, j<x> jVar3) {
        return new OrionPaymentConfirmedViewTypeFactory_Factory(jVar, jVar2, jVar3);
    }

    public static OrionPaymentConfirmedViewTypeFactory newInstance(MAAssetTypeRendererFactory mAAssetTypeRendererFactory, OrionGuestModelToConfirmationPartyMapper orionGuestModelToConfirmationPartyMapper, x xVar) {
        return new OrionPaymentConfirmedViewTypeFactory(mAAssetTypeRendererFactory, orionGuestModelToConfirmationPartyMapper, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPaymentConfirmedViewTypeFactory m68get() {
        return newInstance((MAAssetTypeRendererFactory) this.rendererFactoryProvider.get(), (OrionGuestModelToConfirmationPartyMapper) this.partyMapperProvider.get(), (x) this.timeProvider.get());
    }
}
