package com.disney.wdpro.recommender.cms.myday_banners.ll_bundle_banner;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.facility.MAFacilityRepository;
import com.disney.wdpro.recommender.cms.myday_banners.RecommenderMyDayBannersContentRepository;
import com.disney.wdpro.recommender.cms.myday_banners.RecommenderPreArrivalCommonContentRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderLLBundleBannerContentDAO_Factory implements e<RecommenderLLBundleBannerContentDAO> {
    private final j<MAFacilityRepository> maFacilityRepositoryProvider;
    private final j<ModelMapper<RecommenderLLBundleBannerContentMapper.InputLLBundleBanner, RecommenderLLBundleBannerSectionContent>> mapperProvider;
    private final j<RecommenderMyDayBannersContentRepository> myDayBannersContentRepositoryProvider;
    private final j<RecommenderPreArrivalCommonContentRepository> preArrivalCommonContentRepositoryProvider;

    private RecommenderLLBundleBannerContentDAO_Factory(j<MAFacilityRepository> jVar, j<ModelMapper<RecommenderLLBundleBannerContentMapper.InputLLBundleBanner, RecommenderLLBundleBannerSectionContent>> jVar2, j<RecommenderMyDayBannersContentRepository> jVar3, j<RecommenderPreArrivalCommonContentRepository> jVar4) {
        this.maFacilityRepositoryProvider = jVar;
        this.mapperProvider = jVar2;
        this.myDayBannersContentRepositoryProvider = jVar3;
        this.preArrivalCommonContentRepositoryProvider = jVar4;
    }

    public static RecommenderLLBundleBannerContentDAO_Factory create(j<MAFacilityRepository> jVar, j<ModelMapper<RecommenderLLBundleBannerContentMapper.InputLLBundleBanner, RecommenderLLBundleBannerSectionContent>> jVar2, j<RecommenderMyDayBannersContentRepository> jVar3, j<RecommenderPreArrivalCommonContentRepository> jVar4) {
        return new RecommenderLLBundleBannerContentDAO_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static RecommenderLLBundleBannerContentDAO newInstance(MAFacilityRepository mAFacilityRepository, ModelMapper<RecommenderLLBundleBannerContentMapper.InputLLBundleBanner, RecommenderLLBundleBannerSectionContent> modelMapper, RecommenderMyDayBannersContentRepository recommenderMyDayBannersContentRepository, RecommenderPreArrivalCommonContentRepository recommenderPreArrivalCommonContentRepository) {
        return new RecommenderLLBundleBannerContentDAO(mAFacilityRepository, modelMapper, recommenderMyDayBannersContentRepository, recommenderPreArrivalCommonContentRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderLLBundleBannerContentDAO m14get() {
        return newInstance((MAFacilityRepository) this.maFacilityRepositoryProvider.get(), (ModelMapper) this.mapperProvider.get(), (RecommenderMyDayBannersContentRepository) this.myDayBannersContentRepositoryProvider.get(), (RecommenderPreArrivalCommonContentRepository) this.preArrivalCommonContentRepositoryProvider.get());
    }
}
