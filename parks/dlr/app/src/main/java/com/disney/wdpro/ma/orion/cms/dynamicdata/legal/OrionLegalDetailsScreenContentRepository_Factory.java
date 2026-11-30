package com.disney.wdpro.ma.orion.cms.dynamicdata.legal;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.ReviewOrder;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_important_details.LegalDetailsRawData;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_important_details.OrionCMSPreArrivalImportantDetailsDocument;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import java.util.Map;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionLegalDetailsScreenContentRepository_Factory implements e<OrionLegalDetailsScreenContentRepository> {
    private final j<MagicAccessDynamicData<OrionCMSDocument>> dynamicDataDaoProvider;
    private final j<MagicAccessDynamicData<OrionCMSPreArrivalImportantDetailsDocument>> dynamicPreArrivalImportantDetailsDataDaoProvider;
    private final j<ModelMapper<LegalDetailsRawData, OrionLegalDetailsScreenContent>> preArrivalScreenContentMapperProvider;
    private final j<ModelMapper<Map<String, ReviewOrder.LegalDetails>, OrionLegalDetailsScreenContent>> screenContentMapperProvider;

    private OrionLegalDetailsScreenContentRepository_Factory(j<MagicAccessDynamicData<OrionCMSDocument>> jVar, j<MagicAccessDynamicData<OrionCMSPreArrivalImportantDetailsDocument>> jVar2, j<ModelMapper<Map<String, ReviewOrder.LegalDetails>, OrionLegalDetailsScreenContent>> jVar3, j<ModelMapper<LegalDetailsRawData, OrionLegalDetailsScreenContent>> jVar4) {
        this.dynamicDataDaoProvider = jVar;
        this.dynamicPreArrivalImportantDetailsDataDaoProvider = jVar2;
        this.screenContentMapperProvider = jVar3;
        this.preArrivalScreenContentMapperProvider = jVar4;
    }

    public static OrionLegalDetailsScreenContentRepository_Factory create(j<MagicAccessDynamicData<OrionCMSDocument>> jVar, j<MagicAccessDynamicData<OrionCMSPreArrivalImportantDetailsDocument>> jVar2, j<ModelMapper<Map<String, ReviewOrder.LegalDetails>, OrionLegalDetailsScreenContent>> jVar3, j<ModelMapper<LegalDetailsRawData, OrionLegalDetailsScreenContent>> jVar4) {
        return new OrionLegalDetailsScreenContentRepository_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static OrionLegalDetailsScreenContentRepository newInstance(MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData, MagicAccessDynamicData<OrionCMSPreArrivalImportantDetailsDocument> magicAccessDynamicData2, ModelMapper<Map<String, ReviewOrder.LegalDetails>, OrionLegalDetailsScreenContent> modelMapper, ModelMapper<LegalDetailsRawData, OrionLegalDetailsScreenContent> modelMapper2) {
        return new OrionLegalDetailsScreenContentRepository(magicAccessDynamicData, magicAccessDynamicData2, modelMapper, modelMapper2);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionLegalDetailsScreenContentRepository m193get() {
        return newInstance((MagicAccessDynamicData) this.dynamicDataDaoProvider.get(), (MagicAccessDynamicData) this.dynamicPreArrivalImportantDetailsDataDaoProvider.get(), (ModelMapper) this.screenContentMapperProvider.get(), (ModelMapper) this.preArrivalScreenContentMapperProvider.get());
    }
}
