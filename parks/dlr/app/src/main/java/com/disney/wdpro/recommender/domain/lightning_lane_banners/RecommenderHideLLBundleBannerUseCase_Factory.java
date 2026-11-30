package com.disney.wdpro.recommender.domain.lightning_lane_banners;

import com.disney.wdpro.httpclient.authentication.f;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderHideLLBundleBannerUseCase_Factory implements e<RecommenderHideLLBundleBannerUseCase> {
    private final j<f> authenticationManagerProvider;
    private final j<RecommenderLLBundleBannerInteractionRepository> raInteractionsRepositoryProvider;

    private RecommenderHideLLBundleBannerUseCase_Factory(j<RecommenderLLBundleBannerInteractionRepository> jVar, j<f> jVar2) {
        this.raInteractionsRepositoryProvider = jVar;
        this.authenticationManagerProvider = jVar2;
    }

    public static RecommenderHideLLBundleBannerUseCase_Factory create(j<RecommenderLLBundleBannerInteractionRepository> jVar, j<f> jVar2) {
        return new RecommenderHideLLBundleBannerUseCase_Factory(jVar, jVar2);
    }

    public static RecommenderHideLLBundleBannerUseCase newInstance(RecommenderLLBundleBannerInteractionRepository recommenderLLBundleBannerInteractionRepository, f fVar) {
        return new RecommenderHideLLBundleBannerUseCase(recommenderLLBundleBannerInteractionRepository, fVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderHideLLBundleBannerUseCase m293get() {
        return newInstance((RecommenderLLBundleBannerInteractionRepository) this.raInteractionsRepositoryProvider.get(), (f) this.authenticationManagerProvider.get());
    }
}
