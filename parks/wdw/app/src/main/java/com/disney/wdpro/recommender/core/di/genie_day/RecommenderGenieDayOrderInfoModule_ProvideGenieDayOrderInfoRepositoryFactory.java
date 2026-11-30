package com.disney.wdpro.recommender.core.di.genie_day;

import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes25.dex */
public final class RecommenderGenieDayOrderInfoModule_ProvideGenieDayOrderInfoRepositoryFactory implements e<GenieDayOrderInfoRepository> {
    private final j<GenieDayOrderInfoRepositoryImpl> implProvider;
    private final RecommenderGenieDayOrderInfoModule module;

    private RecommenderGenieDayOrderInfoModule_ProvideGenieDayOrderInfoRepositoryFactory(RecommenderGenieDayOrderInfoModule recommenderGenieDayOrderInfoModule, j<GenieDayOrderInfoRepositoryImpl> jVar) {
        this.module = recommenderGenieDayOrderInfoModule;
        this.implProvider = jVar;
    }

    public static RecommenderGenieDayOrderInfoModule_ProvideGenieDayOrderInfoRepositoryFactory create(RecommenderGenieDayOrderInfoModule recommenderGenieDayOrderInfoModule, j<GenieDayOrderInfoRepositoryImpl> jVar) {
        return new RecommenderGenieDayOrderInfoModule_ProvideGenieDayOrderInfoRepositoryFactory(recommenderGenieDayOrderInfoModule, jVar);
    }

    public static GenieDayOrderInfoRepository provideGenieDayOrderInfoRepository(RecommenderGenieDayOrderInfoModule recommenderGenieDayOrderInfoModule, GenieDayOrderInfoRepositoryImpl genieDayOrderInfoRepositoryImpl) {
        return (GenieDayOrderInfoRepository) i.e(recommenderGenieDayOrderInfoModule.provideGenieDayOrderInfoRepository(genieDayOrderInfoRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GenieDayOrderInfoRepository m120get() {
        return provideGenieDayOrderInfoRepository(this.module, (GenieDayOrderInfoRepositoryImpl) this.implProvider.get());
    }
}
