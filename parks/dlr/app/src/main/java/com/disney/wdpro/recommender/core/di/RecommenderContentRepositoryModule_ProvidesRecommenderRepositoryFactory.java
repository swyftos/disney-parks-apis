package com.disney.wdpro.recommender.core.di;

import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.recommender.cms.database.RecommenderRepository;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderContentRepositoryModule_ProvidesRecommenderRepositoryFactory implements tk0.e<RecommenderRepository> {
    private final tk0.j<w> databaseProvider;
    private final RecommenderContentRepositoryModule module;

    private RecommenderContentRepositoryModule_ProvidesRecommenderRepositoryFactory(RecommenderContentRepositoryModule recommenderContentRepositoryModule, tk0.j<w> jVar) {
        this.module = recommenderContentRepositoryModule;
        this.databaseProvider = jVar;
    }

    public static RecommenderContentRepositoryModule_ProvidesRecommenderRepositoryFactory create(RecommenderContentRepositoryModule recommenderContentRepositoryModule, tk0.j<w> jVar) {
        return new RecommenderContentRepositoryModule_ProvidesRecommenderRepositoryFactory(recommenderContentRepositoryModule, jVar);
    }

    public static RecommenderRepository providesRecommenderRepository(RecommenderContentRepositoryModule recommenderContentRepositoryModule, w wVar) {
        return (RecommenderRepository) tk0.i.e(recommenderContentRepositoryModule.providesRecommenderRepository(wVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderRepository m74get() {
        return providesRecommenderRepository(this.module, (w) this.databaseProvider.get());
    }
}
