package com.disney.wdpro.recommender.core.di;

import com.disney.wdpro.recommender.domain.home_banner.premier.RecommenderHomePremierBannerRepository;
import com.disney.wdpro.recommender.domain.home_banner.premier.RecommenderHomePremierBannerRepositoryImpl;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderModule_ProvideRecommenderHomePremierBannerRepository$recommender_lib_releaseFactory implements tk0.e<RecommenderHomePremierBannerRepository> {
    private final tk0.j<RecommenderHomePremierBannerRepositoryImpl> implProvider;
    private final RecommenderModule module;

    private RecommenderModule_ProvideRecommenderHomePremierBannerRepository$recommender_lib_releaseFactory(RecommenderModule recommenderModule, tk0.j<RecommenderHomePremierBannerRepositoryImpl> jVar) {
        this.module = recommenderModule;
        this.implProvider = jVar;
    }

    public static RecommenderModule_ProvideRecommenderHomePremierBannerRepository$recommender_lib_releaseFactory create(RecommenderModule recommenderModule, tk0.j<RecommenderHomePremierBannerRepositoryImpl> jVar) {
        return new RecommenderModule_ProvideRecommenderHomePremierBannerRepository$recommender_lib_releaseFactory(recommenderModule, jVar);
    }

    public static RecommenderHomePremierBannerRepository provideRecommenderHomePremierBannerRepository$recommender_lib_release(RecommenderModule recommenderModule, RecommenderHomePremierBannerRepositoryImpl recommenderHomePremierBannerRepositoryImpl) {
        return (RecommenderHomePremierBannerRepository) tk0.i.e(recommenderModule.provideRecommenderHomePremierBannerRepository$recommender_lib_release(recommenderHomePremierBannerRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderHomePremierBannerRepository m93get() {
        return provideRecommenderHomePremierBannerRepository$recommender_lib_release(this.module, (RecommenderHomePremierBannerRepositoryImpl) this.implProvider.get());
    }
}
