package com.disney.wdpro.recommender.domain.lightning_lane_banners;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes25.dex */
public final class RecommenderHideLLBundleBannerUseCase_Factory implements e<RecommenderHideLLBundleBannerUseCase> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<RecommenderLLBundleBannerInteractionRepository> raInteractionsRepositoryProvider;

    private RecommenderHideLLBundleBannerUseCase_Factory(j<RecommenderLLBundleBannerInteractionRepository> jVar, j<AuthenticationManager> jVar2) {
        this.raInteractionsRepositoryProvider = jVar;
        this.authenticationManagerProvider = jVar2;
    }

    public static RecommenderHideLLBundleBannerUseCase_Factory create(j<RecommenderLLBundleBannerInteractionRepository> jVar, j<AuthenticationManager> jVar2) {
        return new RecommenderHideLLBundleBannerUseCase_Factory(jVar, jVar2);
    }

    public static RecommenderHideLLBundleBannerUseCase newInstance(RecommenderLLBundleBannerInteractionRepository recommenderLLBundleBannerInteractionRepository, AuthenticationManager authenticationManager) {
        return new RecommenderHideLLBundleBannerUseCase(recommenderLLBundleBannerInteractionRepository, authenticationManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderHideLLBundleBannerUseCase m293get() {
        return newInstance((RecommenderLLBundleBannerInteractionRepository) this.raInteractionsRepositoryProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
