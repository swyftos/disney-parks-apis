package com.disney.wdpro.recommender.cms.myday_banners.premier_banner;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.recommender.cms.myday_banners.RecommenderMyDayBannersContentRepository;
import com.disney.wdpro.recommender.cms.myday_banners.RecommenderPremierCommonContentRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderPremierBannerContentDAO_Factory implements e<RecommenderPremierBannerContentDAO> {
    private final j<ModelMapper<RecommenderPremierBannerContentMapper.InputPremierPassBanner, RecommenderPremierBannerSectionContent>> mapperProvider;
    private final j<RecommenderMyDayBannersContentRepository> myDayBannersContentRepositoryProvider;
    private final j<RecommenderPremierCommonContentRepository> premierCommonContentRepositoryProvider;

    private RecommenderPremierBannerContentDAO_Factory(j<RecommenderMyDayBannersContentRepository> jVar, j<ModelMapper<RecommenderPremierBannerContentMapper.InputPremierPassBanner, RecommenderPremierBannerSectionContent>> jVar2, j<RecommenderPremierCommonContentRepository> jVar3) {
        this.myDayBannersContentRepositoryProvider = jVar;
        this.mapperProvider = jVar2;
        this.premierCommonContentRepositoryProvider = jVar3;
    }

    public static RecommenderPremierBannerContentDAO_Factory create(j<RecommenderMyDayBannersContentRepository> jVar, j<ModelMapper<RecommenderPremierBannerContentMapper.InputPremierPassBanner, RecommenderPremierBannerSectionContent>> jVar2, j<RecommenderPremierCommonContentRepository> jVar3) {
        return new RecommenderPremierBannerContentDAO_Factory(jVar, jVar2, jVar3);
    }

    public static RecommenderPremierBannerContentDAO newInstance(RecommenderMyDayBannersContentRepository recommenderMyDayBannersContentRepository, ModelMapper<RecommenderPremierBannerContentMapper.InputPremierPassBanner, RecommenderPremierBannerSectionContent> modelMapper, RecommenderPremierCommonContentRepository recommenderPremierCommonContentRepository) {
        return new RecommenderPremierBannerContentDAO(recommenderMyDayBannersContentRepository, modelMapper, recommenderPremierCommonContentRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderPremierBannerContentDAO m17get() {
        return newInstance((RecommenderMyDayBannersContentRepository) this.myDayBannersContentRepositoryProvider.get(), (ModelMapper) this.mapperProvider.get(), (RecommenderPremierCommonContentRepository) this.premierCommonContentRepositoryProvider.get());
    }
}
