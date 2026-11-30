package com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.post_purchase;

import com.disney.wdpro.recommender.cms.myday_banners.RecommenderPremierCommonContentRepository;
import com.disney.wdpro.recommender.cms.passes.plan_data.RecommenderPlanDataRepository;
import com.disney.wdpro.recommender.cms.passes.post_purchase.RecommenderPostPurchaseMultiPassBannerContentRepository;
import com.disney.wdpro.recommender.cms.passes.post_purchase.premier.RecommenderPostPurchasePremierBannerContentRepository;
import com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.RecommenderPassesFilterProductsByDateUseCase;
import com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.post_purchase.factory.RecommenderPostPurchaseCardsFactory;
import com.disney.wdpro.recommender.domain.home_banner.RecommenderGetPostPurchaseMultiPassDocIDUseCase;
import com.disney.wdpro.recommender.domain.home_banner.RecommenderGetPostPurchasePremierPassDocIDUseCase;
import com.disney.wdpro.recommender.domain.home_banner.RecommenderMultiPassHomeBannerRepository;
import com.disney.wdpro.recommender.domain.home_banner.premier.RecommenderHomePremierBannerRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderPostPurchaseCardsModuleProviderImpl_Factory implements e<RecommenderPostPurchaseCardsModuleProviderImpl> {
    private final j<RecommenderMultiPassHomeBannerRepository> multiPassHomeBannerRepositoryProvider;
    private final j<RecommenderPassesFilterProductsByDateUseCase> passesFilterProductsByDateUseCaseProvider;
    private final j<RecommenderPostPurchaseMultiPassBannerContentRepository> postPurchaseMultiPassBannerContentRepositoryProvider;
    private final j<RecommenderPostPurchasePremierBannerContentRepository> postPurchasePremierBannerContentRepositoryProvider;
    private final j<RecommenderHomePremierBannerRepository> premierPassHomeBannerRepositoryProvider;
    private final j<RecommenderGetPostPurchaseMultiPassDocIDUseCase> recommenderGetPostPurchaseMultiPassDocIDUseCaseProvider;
    private final j<RecommenderGetPostPurchasePremierPassDocIDUseCase> recommenderGetPostPurchasePremierPassDocIDUseCaseProvider;
    private final j<RecommenderPlanDataRepository> recommenderPlanDataRepositoryProvider;
    private final j<RecommenderPostPurchaseCardsFactory> recommenderPostPurchaseCardsFactoryProvider;
    private final j<RecommenderPremierCommonContentRepository> recommenderPremierCommonContentRepositoryProvider;

    private RecommenderPostPurchaseCardsModuleProviderImpl_Factory(j<RecommenderPostPurchaseMultiPassBannerContentRepository> jVar, j<RecommenderPostPurchasePremierBannerContentRepository> jVar2, j<RecommenderMultiPassHomeBannerRepository> jVar3, j<RecommenderHomePremierBannerRepository> jVar4, j<RecommenderPlanDataRepository> jVar5, j<RecommenderGetPostPurchaseMultiPassDocIDUseCase> jVar6, j<RecommenderGetPostPurchasePremierPassDocIDUseCase> jVar7, j<RecommenderPremierCommonContentRepository> jVar8, j<RecommenderPostPurchaseCardsFactory> jVar9, j<RecommenderPassesFilterProductsByDateUseCase> jVar10) {
        this.postPurchaseMultiPassBannerContentRepositoryProvider = jVar;
        this.postPurchasePremierBannerContentRepositoryProvider = jVar2;
        this.multiPassHomeBannerRepositoryProvider = jVar3;
        this.premierPassHomeBannerRepositoryProvider = jVar4;
        this.recommenderPlanDataRepositoryProvider = jVar5;
        this.recommenderGetPostPurchaseMultiPassDocIDUseCaseProvider = jVar6;
        this.recommenderGetPostPurchasePremierPassDocIDUseCaseProvider = jVar7;
        this.recommenderPremierCommonContentRepositoryProvider = jVar8;
        this.recommenderPostPurchaseCardsFactoryProvider = jVar9;
        this.passesFilterProductsByDateUseCaseProvider = jVar10;
    }

    public static RecommenderPostPurchaseCardsModuleProviderImpl_Factory create(j<RecommenderPostPurchaseMultiPassBannerContentRepository> jVar, j<RecommenderPostPurchasePremierBannerContentRepository> jVar2, j<RecommenderMultiPassHomeBannerRepository> jVar3, j<RecommenderHomePremierBannerRepository> jVar4, j<RecommenderPlanDataRepository> jVar5, j<RecommenderGetPostPurchaseMultiPassDocIDUseCase> jVar6, j<RecommenderGetPostPurchasePremierPassDocIDUseCase> jVar7, j<RecommenderPremierCommonContentRepository> jVar8, j<RecommenderPostPurchaseCardsFactory> jVar9, j<RecommenderPassesFilterProductsByDateUseCase> jVar10) {
        return new RecommenderPostPurchaseCardsModuleProviderImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static RecommenderPostPurchaseCardsModuleProviderImpl newInstance(RecommenderPostPurchaseMultiPassBannerContentRepository recommenderPostPurchaseMultiPassBannerContentRepository, RecommenderPostPurchasePremierBannerContentRepository recommenderPostPurchasePremierBannerContentRepository, RecommenderMultiPassHomeBannerRepository recommenderMultiPassHomeBannerRepository, RecommenderHomePremierBannerRepository recommenderHomePremierBannerRepository, RecommenderPlanDataRepository recommenderPlanDataRepository, RecommenderGetPostPurchaseMultiPassDocIDUseCase recommenderGetPostPurchaseMultiPassDocIDUseCase, RecommenderGetPostPurchasePremierPassDocIDUseCase recommenderGetPostPurchasePremierPassDocIDUseCase, RecommenderPremierCommonContentRepository recommenderPremierCommonContentRepository, RecommenderPostPurchaseCardsFactory recommenderPostPurchaseCardsFactory, RecommenderPassesFilterProductsByDateUseCase recommenderPassesFilterProductsByDateUseCase) {
        return new RecommenderPostPurchaseCardsModuleProviderImpl(recommenderPostPurchaseMultiPassBannerContentRepository, recommenderPostPurchasePremierBannerContentRepository, recommenderMultiPassHomeBannerRepository, recommenderHomePremierBannerRepository, recommenderPlanDataRepository, recommenderGetPostPurchaseMultiPassDocIDUseCase, recommenderGetPostPurchasePremierPassDocIDUseCase, recommenderPremierCommonContentRepository, recommenderPostPurchaseCardsFactory, recommenderPassesFilterProductsByDateUseCase);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderPostPurchaseCardsModuleProviderImpl m144get() {
        return newInstance((RecommenderPostPurchaseMultiPassBannerContentRepository) this.postPurchaseMultiPassBannerContentRepositoryProvider.get(), (RecommenderPostPurchasePremierBannerContentRepository) this.postPurchasePremierBannerContentRepositoryProvider.get(), (RecommenderMultiPassHomeBannerRepository) this.multiPassHomeBannerRepositoryProvider.get(), (RecommenderHomePremierBannerRepository) this.premierPassHomeBannerRepositoryProvider.get(), (RecommenderPlanDataRepository) this.recommenderPlanDataRepositoryProvider.get(), (RecommenderGetPostPurchaseMultiPassDocIDUseCase) this.recommenderGetPostPurchaseMultiPassDocIDUseCaseProvider.get(), (RecommenderGetPostPurchasePremierPassDocIDUseCase) this.recommenderGetPostPurchasePremierPassDocIDUseCaseProvider.get(), (RecommenderPremierCommonContentRepository) this.recommenderPremierCommonContentRepositoryProvider.get(), (RecommenderPostPurchaseCardsFactory) this.recommenderPostPurchaseCardsFactoryProvider.get(), (RecommenderPassesFilterProductsByDateUseCase) this.passesFilterProductsByDateUseCaseProvider.get());
    }
}
