package com.disney.wdpro.ma.orion.cms.dynamicdata.purchased_entitlement_modal;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.purchased_entitlement_modal.helper.PamDocumentProvider;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class PamPurchasedEntitlementModalScreenContentRepositoryImpl_Factory implements e<PamPurchasedEntitlementModalScreenContentRepositoryImpl> {
    private final j<o> crashHelperProvider;
    private final j<PamDocumentProvider> pamDocumentProvider;
    private final j<ModelMapper<PamPurchasedEntitlementModalScreenContentRepositoryImpl.PamPurchasedEntitlementDocument, PamPurchasedEntitlementModalScreenContent>> screenContentMapperProvider;

    private PamPurchasedEntitlementModalScreenContentRepositoryImpl_Factory(j<PamDocumentProvider> jVar, j<ModelMapper<PamPurchasedEntitlementModalScreenContentRepositoryImpl.PamPurchasedEntitlementDocument, PamPurchasedEntitlementModalScreenContent>> jVar2, j<o> jVar3) {
        this.pamDocumentProvider = jVar;
        this.screenContentMapperProvider = jVar2;
        this.crashHelperProvider = jVar3;
    }

    public static PamPurchasedEntitlementModalScreenContentRepositoryImpl_Factory create(j<PamDocumentProvider> jVar, j<ModelMapper<PamPurchasedEntitlementModalScreenContentRepositoryImpl.PamPurchasedEntitlementDocument, PamPurchasedEntitlementModalScreenContent>> jVar2, j<o> jVar3) {
        return new PamPurchasedEntitlementModalScreenContentRepositoryImpl_Factory(jVar, jVar2, jVar3);
    }

    public static PamPurchasedEntitlementModalScreenContentRepositoryImpl newInstance(PamDocumentProvider pamDocumentProvider, ModelMapper<PamPurchasedEntitlementModalScreenContentRepositoryImpl.PamPurchasedEntitlementDocument, PamPurchasedEntitlementModalScreenContent> modelMapper, o oVar) {
        return new PamPurchasedEntitlementModalScreenContentRepositoryImpl(pamDocumentProvider, modelMapper, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PamPurchasedEntitlementModalScreenContentRepositoryImpl m229get() {
        return newInstance((PamDocumentProvider) this.pamDocumentProvider.get(), (ModelMapper) this.screenContentMapperProvider.get(), (o) this.crashHelperProvider.get());
    }
}
