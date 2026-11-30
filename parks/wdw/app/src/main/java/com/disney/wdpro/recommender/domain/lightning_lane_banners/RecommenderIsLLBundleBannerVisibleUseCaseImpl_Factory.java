package com.disney.wdpro.recommender.domain.lightning_lane_banners;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes25.dex */
public final class RecommenderIsLLBundleBannerVisibleUseCaseImpl_Factory implements e<RecommenderIsLLBundleBannerVisibleUseCaseImpl> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<RecommenderLLBundleBannerInteractionRepository> bannerInteractionRepositoryProvider;
    private final j<o> crashHelperProvider;

    private RecommenderIsLLBundleBannerVisibleUseCaseImpl_Factory(j<RecommenderLLBundleBannerInteractionRepository> jVar, j<AuthenticationManager> jVar2, j<o> jVar3) {
        this.bannerInteractionRepositoryProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.crashHelperProvider = jVar3;
    }

    public static RecommenderIsLLBundleBannerVisibleUseCaseImpl_Factory create(j<RecommenderLLBundleBannerInteractionRepository> jVar, j<AuthenticationManager> jVar2, j<o> jVar3) {
        return new RecommenderIsLLBundleBannerVisibleUseCaseImpl_Factory(jVar, jVar2, jVar3);
    }

    public static RecommenderIsLLBundleBannerVisibleUseCaseImpl newInstance(RecommenderLLBundleBannerInteractionRepository recommenderLLBundleBannerInteractionRepository, AuthenticationManager authenticationManager, o oVar) {
        return new RecommenderIsLLBundleBannerVisibleUseCaseImpl(recommenderLLBundleBannerInteractionRepository, authenticationManager, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderIsLLBundleBannerVisibleUseCaseImpl m294get() {
        return newInstance((RecommenderLLBundleBannerInteractionRepository) this.bannerInteractionRepositoryProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (o) this.crashHelperProvider.get());
    }
}
