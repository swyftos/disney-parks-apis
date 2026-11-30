package com.disney.wdpro.recommender.core.di.genie_day;

import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.recommender.cms.myday_banners.RecommenderMyDayBannersContentRepository;
import com.google.gson.Gson;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderGenieDayRepositoryModule_BindRecommenderMyDayBannersContentRepositoryFactory implements e<RecommenderMyDayBannersContentRepository> {
    private final j<w> databaseProvider;
    private final j<Gson> gsonProvider;
    private final j<String> merlinContentIdProvider;
    private final RecommenderGenieDayRepositoryModule module;

    private RecommenderGenieDayRepositoryModule_BindRecommenderMyDayBannersContentRepositoryFactory(RecommenderGenieDayRepositoryModule recommenderGenieDayRepositoryModule, j<w> jVar, j<Gson> jVar2, j<String> jVar3) {
        this.module = recommenderGenieDayRepositoryModule;
        this.databaseProvider = jVar;
        this.gsonProvider = jVar2;
        this.merlinContentIdProvider = jVar3;
    }

    public static RecommenderMyDayBannersContentRepository bindRecommenderMyDayBannersContentRepository(RecommenderGenieDayRepositoryModule recommenderGenieDayRepositoryModule, w wVar, Gson gson, String str) {
        return (RecommenderMyDayBannersContentRepository) i.e(recommenderGenieDayRepositoryModule.bindRecommenderMyDayBannersContentRepository(wVar, gson, str));
    }

    public static RecommenderGenieDayRepositoryModule_BindRecommenderMyDayBannersContentRepositoryFactory create(RecommenderGenieDayRepositoryModule recommenderGenieDayRepositoryModule, j<w> jVar, j<Gson> jVar2, j<String> jVar3) {
        return new RecommenderGenieDayRepositoryModule_BindRecommenderMyDayBannersContentRepositoryFactory(recommenderGenieDayRepositoryModule, jVar, jVar2, jVar3);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderMyDayBannersContentRepository m121get() {
        return bindRecommenderMyDayBannersContentRepository(this.module, (w) this.databaseProvider.get(), (Gson) this.gsonProvider.get(), (String) this.merlinContentIdProvider.get());
    }
}
