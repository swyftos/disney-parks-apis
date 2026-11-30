package com.disney.wdpro.ma.orion.cms.dynamicdata.review.purchase.genie_plus.v2;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionCMSGeniePlusV2Document;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionGenieReviewDetailsV2RawContent;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class GeniePlusV2ReviewDetailScreenContentRepository_Factory implements e<GeniePlusV2ReviewDetailScreenContentRepository> {
    private final j<MagicAccessDynamicData<OrionCMSGeniePlusV2Document>> dynamicDataDaoProvider;
    private final j<MagicAccessDynamicData<OrionCMSDocument>> mainDynamicDataProvider;
    private final j<ModelMapper<OrionGenieReviewDetailsV2RawContent, OrionGenieReviewDetailsV2ScreenContent>> screenContentMapperProvider;

    private GeniePlusV2ReviewDetailScreenContentRepository_Factory(j<MagicAccessDynamicData<OrionCMSGeniePlusV2Document>> jVar, j<MagicAccessDynamicData<OrionCMSDocument>> jVar2, j<ModelMapper<OrionGenieReviewDetailsV2RawContent, OrionGenieReviewDetailsV2ScreenContent>> jVar3) {
        this.dynamicDataDaoProvider = jVar;
        this.mainDynamicDataProvider = jVar2;
        this.screenContentMapperProvider = jVar3;
    }

    public static GeniePlusV2ReviewDetailScreenContentRepository_Factory create(j<MagicAccessDynamicData<OrionCMSGeniePlusV2Document>> jVar, j<MagicAccessDynamicData<OrionCMSDocument>> jVar2, j<ModelMapper<OrionGenieReviewDetailsV2RawContent, OrionGenieReviewDetailsV2ScreenContent>> jVar3) {
        return new GeniePlusV2ReviewDetailScreenContentRepository_Factory(jVar, jVar2, jVar3);
    }

    public static GeniePlusV2ReviewDetailScreenContentRepository newInstance(MagicAccessDynamicData<OrionCMSGeniePlusV2Document> magicAccessDynamicData, MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData2, ModelMapper<OrionGenieReviewDetailsV2RawContent, OrionGenieReviewDetailsV2ScreenContent> modelMapper) {
        return new GeniePlusV2ReviewDetailScreenContentRepository(magicAccessDynamicData, magicAccessDynamicData2, modelMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GeniePlusV2ReviewDetailScreenContentRepository m236get() {
        return newInstance((MagicAccessDynamicData) this.dynamicDataDaoProvider.get(), (MagicAccessDynamicData) this.mainDynamicDataProvider.get(), (ModelMapper) this.screenContentMapperProvider.get());
    }
}
