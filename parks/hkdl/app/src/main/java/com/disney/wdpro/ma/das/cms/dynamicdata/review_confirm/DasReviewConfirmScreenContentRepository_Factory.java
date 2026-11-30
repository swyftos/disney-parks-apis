package com.disney.wdpro.ma.das.cms.dynamicdata.review_confirm;

import com.disney.wdpro.ma.das.cms.dynamicdata.DasCMSDocument;
import com.disney.wdpro.ma.das.cms.dynamicdata.Review;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
public final class DasReviewConfirmScreenContentRepository_Factory implements e<DasReviewConfirmScreenContentRepository> {
    private final j<MagicAccessDynamicData<DasCMSDocument>> dynamicDataDaoProvider;
    private final j<ModelMapper<Review, ReviewConfirmScreenContent>> screenContentMapperProvider;

    private DasReviewConfirmScreenContentRepository_Factory(j<MagicAccessDynamicData<DasCMSDocument>> jVar, j<ModelMapper<Review, ReviewConfirmScreenContent>> jVar2) {
        this.dynamicDataDaoProvider = jVar;
        this.screenContentMapperProvider = jVar2;
    }

    public static DasReviewConfirmScreenContentRepository_Factory create(j<MagicAccessDynamicData<DasCMSDocument>> jVar, j<ModelMapper<Review, ReviewConfirmScreenContent>> jVar2) {
        return new DasReviewConfirmScreenContentRepository_Factory(jVar, jVar2);
    }

    public static DasReviewConfirmScreenContentRepository newInstance(MagicAccessDynamicData<DasCMSDocument> magicAccessDynamicData, ModelMapper<Review, ReviewConfirmScreenContent> modelMapper) {
        return new DasReviewConfirmScreenContentRepository(magicAccessDynamicData, modelMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasReviewConfirmScreenContentRepository m48get() {
        return newInstance((MagicAccessDynamicData) this.dynamicDataDaoProvider.get(), (ModelMapper) this.screenContentMapperProvider.get());
    }
}
