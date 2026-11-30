package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.ma.orion.domain.repositories.recommender.OrionRecommenderMapProvider;
import com.disney.wdpro.recommender.core.di.RecommenderMapDetailsProvider;
import com.disney.wdpro.recommender.domain.OrionMapDataToMapDataResultMapper;

/* JADX INFO: loaded from: classes32.dex */
public final class sc implements jm0.e<OrionRecommenderMapProvider> {
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<OrionMapDataToMapDataResultMapper> mapDataResultMapperProvider;
    private final nc module;
    private final jm0.j<RecommenderMapDetailsProvider> recommenderMapProvider;

    private sc(nc ncVar, jm0.j<RecommenderMapDetailsProvider> jVar, jm0.j<com.disney.wdpro.analytics.o> jVar2, jm0.j<OrionMapDataToMapDataResultMapper> jVar3) {
        this.module = ncVar;
        this.recommenderMapProvider = jVar;
        this.crashHelperProvider = jVar2;
        this.mapDataResultMapperProvider = jVar3;
    }

    public static sc a(nc ncVar, jm0.j<RecommenderMapDetailsProvider> jVar, jm0.j<com.disney.wdpro.analytics.o> jVar2, jm0.j<OrionMapDataToMapDataResultMapper> jVar3) {
        return new sc(ncVar, jVar, jVar2, jVar3);
    }

    public static OrionRecommenderMapProvider c(nc ncVar, RecommenderMapDetailsProvider recommenderMapDetailsProvider, com.disney.wdpro.analytics.o oVar, OrionMapDataToMapDataResultMapper orionMapDataToMapDataResultMapper) {
        return (OrionRecommenderMapProvider) jm0.i.e(ncVar.g(recommenderMapDetailsProvider, oVar, orionMapDataToMapDataResultMapper));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public OrionRecommenderMapProvider get() {
        return c(this.module, (RecommenderMapDetailsProvider) this.recommenderMapProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (OrionMapDataToMapDataResultMapper) this.mapDataResultMapperProvider.get());
    }
}
