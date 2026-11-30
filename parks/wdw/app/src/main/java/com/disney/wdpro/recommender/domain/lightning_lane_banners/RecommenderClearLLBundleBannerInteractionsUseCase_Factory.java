package com.disney.wdpro.recommender.domain.lightning_lane_banners;

import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes25.dex */
public final class RecommenderClearLLBundleBannerInteractionsUseCase_Factory implements e<RecommenderClearLLBundleBannerInteractionsUseCase> {
    private final j<RecommenderLLBundleBannerInteractionRepository> interactionsRepositoryProvider;

    private RecommenderClearLLBundleBannerInteractionsUseCase_Factory(j<RecommenderLLBundleBannerInteractionRepository> jVar) {
        this.interactionsRepositoryProvider = jVar;
    }

    public static RecommenderClearLLBundleBannerInteractionsUseCase_Factory create(j<RecommenderLLBundleBannerInteractionRepository> jVar) {
        return new RecommenderClearLLBundleBannerInteractionsUseCase_Factory(jVar);
    }

    public static RecommenderClearLLBundleBannerInteractionsUseCase newInstance(RecommenderLLBundleBannerInteractionRepository recommenderLLBundleBannerInteractionRepository) {
        return new RecommenderClearLLBundleBannerInteractionsUseCase(recommenderLLBundleBannerInteractionRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderClearLLBundleBannerInteractionsUseCase m291get() {
        return newInstance((RecommenderLLBundleBannerInteractionRepository) this.interactionsRepositoryProvider.get());
    }
}
