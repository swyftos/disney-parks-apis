package com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.pre_purchase;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.recommender.cms.passes.plan_data.RecommenderPlanDataRepository;
import com.disney.wdpro.recommender.cms.passes.pre_purchase.multipass.RecommenderPrePurchaseMultiPassBannerContentRepository;
import com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.RecommenderPassesFilterProductsByDateUseCase;
import com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.pre_purchase.factory.RecommenderPrePurchasePassBannerFactory;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderPrePurchasePassBannerProviderImpl_Factory implements e<RecommenderPrePurchasePassBannerProviderImpl> {
    private final j<a> appVersionUtilsProvider;
    private final j<o> crashHelperProvider;
    private final j<RecommenderPassesFilterProductsByDateUseCase> passesFilterProductsByDateUseCaseProvider;
    private final j<RecommenderPrePurchaseMultiPassBannerContentRepository> prePurchaseMultiPassBannerContentRepositoryProvider;
    private final j<RecommenderPrePurchasePassBannerFactory> prePurchasePassBannerFactoryProvider;
    private final j<RecommenderPlanDataRepository> recommenderPlanDataRepositoryProvider;

    private RecommenderPrePurchasePassBannerProviderImpl_Factory(j<RecommenderPrePurchaseMultiPassBannerContentRepository> jVar, j<RecommenderPrePurchasePassBannerFactory> jVar2, j<a> jVar3, j<RecommenderPlanDataRepository> jVar4, j<o> jVar5, j<RecommenderPassesFilterProductsByDateUseCase> jVar6) {
        this.prePurchaseMultiPassBannerContentRepositoryProvider = jVar;
        this.prePurchasePassBannerFactoryProvider = jVar2;
        this.appVersionUtilsProvider = jVar3;
        this.recommenderPlanDataRepositoryProvider = jVar4;
        this.crashHelperProvider = jVar5;
        this.passesFilterProductsByDateUseCaseProvider = jVar6;
    }

    public static RecommenderPrePurchasePassBannerProviderImpl_Factory create(j<RecommenderPrePurchaseMultiPassBannerContentRepository> jVar, j<RecommenderPrePurchasePassBannerFactory> jVar2, j<a> jVar3, j<RecommenderPlanDataRepository> jVar4, j<o> jVar5, j<RecommenderPassesFilterProductsByDateUseCase> jVar6) {
        return new RecommenderPrePurchasePassBannerProviderImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static RecommenderPrePurchasePassBannerProviderImpl newInstance(RecommenderPrePurchaseMultiPassBannerContentRepository recommenderPrePurchaseMultiPassBannerContentRepository, RecommenderPrePurchasePassBannerFactory recommenderPrePurchasePassBannerFactory, a aVar, RecommenderPlanDataRepository recommenderPlanDataRepository, o oVar, RecommenderPassesFilterProductsByDateUseCase recommenderPassesFilterProductsByDateUseCase) {
        return new RecommenderPrePurchasePassBannerProviderImpl(recommenderPrePurchaseMultiPassBannerContentRepository, recommenderPrePurchasePassBannerFactory, aVar, recommenderPlanDataRepository, oVar, recommenderPassesFilterProductsByDateUseCase);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderPrePurchasePassBannerProviderImpl m146get() {
        return newInstance((RecommenderPrePurchaseMultiPassBannerContentRepository) this.prePurchaseMultiPassBannerContentRepositoryProvider.get(), (RecommenderPrePurchasePassBannerFactory) this.prePurchasePassBannerFactoryProvider.get(), (a) this.appVersionUtilsProvider.get(), (RecommenderPlanDataRepository) this.recommenderPlanDataRepositoryProvider.get(), (o) this.crashHelperProvider.get(), (RecommenderPassesFilterProductsByDateUseCase) this.passesFilterProductsByDateUseCaseProvider.get());
    }
}
