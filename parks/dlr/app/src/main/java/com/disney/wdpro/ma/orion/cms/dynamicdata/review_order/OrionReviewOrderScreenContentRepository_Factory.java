package com.disney.wdpro.ma.orion.cms.dynamicdata.review_order;

import com.disney.wdpro.ma.orion.cms.dynamicdata.CommonContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.ReviewOrder;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionCommonContent;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionReviewOrderScreenContentRepository_Factory implements e<OrionReviewOrderScreenContentRepository> {
    private final j<ModelMapper<CommonContent, OrionCommonContent>> commonContentMapperProvider;
    private final j<MagicAccessDynamicData<OrionCMSDocument>> dynamicDataDaoProvider;
    private final j<ModelMapper<ReviewOrder, OrionReviewOrderContent>> reviewContentMapperProvider;

    private OrionReviewOrderScreenContentRepository_Factory(j<MagicAccessDynamicData<OrionCMSDocument>> jVar, j<ModelMapper<CommonContent, OrionCommonContent>> jVar2, j<ModelMapper<ReviewOrder, OrionReviewOrderContent>> jVar3) {
        this.dynamicDataDaoProvider = jVar;
        this.commonContentMapperProvider = jVar2;
        this.reviewContentMapperProvider = jVar3;
    }

    public static OrionReviewOrderScreenContentRepository_Factory create(j<MagicAccessDynamicData<OrionCMSDocument>> jVar, j<ModelMapper<CommonContent, OrionCommonContent>> jVar2, j<ModelMapper<ReviewOrder, OrionReviewOrderContent>> jVar3) {
        return new OrionReviewOrderScreenContentRepository_Factory(jVar, jVar2, jVar3);
    }

    public static OrionReviewOrderScreenContentRepository newInstance(MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData, ModelMapper<CommonContent, OrionCommonContent> modelMapper, ModelMapper<ReviewOrder, OrionReviewOrderContent> modelMapper2) {
        return new OrionReviewOrderScreenContentRepository(magicAccessDynamicData, modelMapper, modelMapper2);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionReviewOrderScreenContentRepository m240get() {
        return newInstance((MagicAccessDynamicData) this.dynamicDataDaoProvider.get(), (ModelMapper) this.commonContentMapperProvider.get(), (ModelMapper) this.reviewContentMapperProvider.get());
    }
}
