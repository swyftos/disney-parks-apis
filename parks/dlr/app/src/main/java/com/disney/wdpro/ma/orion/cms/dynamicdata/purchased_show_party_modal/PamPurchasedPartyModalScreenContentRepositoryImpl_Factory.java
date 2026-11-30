package com.disney.wdpro.ma.orion.cms.dynamicdata.purchased_show_party_modal;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.purchased_show_party_modal.helper.PamShowPartyDocumentProvider;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class PamPurchasedPartyModalScreenContentRepositoryImpl_Factory implements e<PamPurchasedPartyModalScreenContentRepositoryImpl> {
    private final j<o> crashHelperProvider;
    private final j<PamShowPartyDocumentProvider> pamShowPartyDocumentProvider;
    private final j<ModelMapper<PamPurchasedPartyModalScreenContentRepositoryImpl.PamPurchasedPartyDocument, PamPurchasedPartyModalScreenContent>> screenContentMapperProvider;

    private PamPurchasedPartyModalScreenContentRepositoryImpl_Factory(j<PamShowPartyDocumentProvider> jVar, j<ModelMapper<PamPurchasedPartyModalScreenContentRepositoryImpl.PamPurchasedPartyDocument, PamPurchasedPartyModalScreenContent>> jVar2, j<o> jVar3) {
        this.pamShowPartyDocumentProvider = jVar;
        this.screenContentMapperProvider = jVar2;
        this.crashHelperProvider = jVar3;
    }

    public static PamPurchasedPartyModalScreenContentRepositoryImpl_Factory create(j<PamShowPartyDocumentProvider> jVar, j<ModelMapper<PamPurchasedPartyModalScreenContentRepositoryImpl.PamPurchasedPartyDocument, PamPurchasedPartyModalScreenContent>> jVar2, j<o> jVar3) {
        return new PamPurchasedPartyModalScreenContentRepositoryImpl_Factory(jVar, jVar2, jVar3);
    }

    public static PamPurchasedPartyModalScreenContentRepositoryImpl newInstance(PamShowPartyDocumentProvider pamShowPartyDocumentProvider, ModelMapper<PamPurchasedPartyModalScreenContentRepositoryImpl.PamPurchasedPartyDocument, PamPurchasedPartyModalScreenContent> modelMapper, o oVar) {
        return new PamPurchasedPartyModalScreenContentRepositoryImpl(pamShowPartyDocumentProvider, modelMapper, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PamPurchasedPartyModalScreenContentRepositoryImpl m233get() {
        return newInstance((PamShowPartyDocumentProvider) this.pamShowPartyDocumentProvider.get(), (ModelMapper) this.screenContentMapperProvider.get(), (o) this.crashHelperProvider.get());
    }
}
