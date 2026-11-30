package com.disney.wdpro.ma.orion.cms.dynamicdata.v2.legal;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.legal.helper.PamDocumentLegalDetailsProvider;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionCMSGeniePlusV2Document;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionGenieLegalDetailsScreenContentRepositoryV2_Factory implements e<OrionGenieLegalDetailsScreenContentRepositoryV2> {
    private final j<o> crashHelperProvider;
    private final j<MagicAccessDynamicData<OrionCMSGeniePlusV2Document>> dynamicDataDaoProvider;
    private final j<PamDocumentLegalDetailsProvider> pamDocumentLegalDetailsProvider;
    private final j<ModelMapper<OrionGenieLegalDetailsScreenContentRepositoryV2.LegalDetail, OrionGenieLegalDetailsScreenContentV2>> screenContentMapperProvider;

    private OrionGenieLegalDetailsScreenContentRepositoryV2_Factory(j<MagicAccessDynamicData<OrionCMSGeniePlusV2Document>> jVar, j<PamDocumentLegalDetailsProvider> jVar2, j<ModelMapper<OrionGenieLegalDetailsScreenContentRepositoryV2.LegalDetail, OrionGenieLegalDetailsScreenContentV2>> jVar3, j<o> jVar4) {
        this.dynamicDataDaoProvider = jVar;
        this.pamDocumentLegalDetailsProvider = jVar2;
        this.screenContentMapperProvider = jVar3;
        this.crashHelperProvider = jVar4;
    }

    public static OrionGenieLegalDetailsScreenContentRepositoryV2_Factory create(j<MagicAccessDynamicData<OrionCMSGeniePlusV2Document>> jVar, j<PamDocumentLegalDetailsProvider> jVar2, j<ModelMapper<OrionGenieLegalDetailsScreenContentRepositoryV2.LegalDetail, OrionGenieLegalDetailsScreenContentV2>> jVar3, j<o> jVar4) {
        return new OrionGenieLegalDetailsScreenContentRepositoryV2_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static OrionGenieLegalDetailsScreenContentRepositoryV2 newInstance(MagicAccessDynamicData<OrionCMSGeniePlusV2Document> magicAccessDynamicData, PamDocumentLegalDetailsProvider pamDocumentLegalDetailsProvider, ModelMapper<OrionGenieLegalDetailsScreenContentRepositoryV2.LegalDetail, OrionGenieLegalDetailsScreenContentV2> modelMapper, o oVar) {
        return new OrionGenieLegalDetailsScreenContentRepositoryV2(magicAccessDynamicData, pamDocumentLegalDetailsProvider, modelMapper, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGenieLegalDetailsScreenContentRepositoryV2 m248get() {
        return newInstance((MagicAccessDynamicData) this.dynamicDataDaoProvider.get(), (PamDocumentLegalDetailsProvider) this.pamDocumentLegalDetailsProvider.get(), (ModelMapper) this.screenContentMapperProvider.get(), (o) this.crashHelperProvider.get());
    }
}
